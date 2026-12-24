package com.xceptance.posters.controller;
import com.xceptance.posters.entity.Price;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.OptionalInt;

import com.xceptance.posters.dto.CartDto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.xceptance.posters.config.PostersProperties;
import com.xceptance.posters.entity.CartLineItem;
import com.xceptance.posters.entity.CatalogCart;
import com.xceptance.posters.repository.CatalogCartRepository;
import com.xceptance.posters.repository.CatalogProductRepository;
import com.xceptance.posters.service.LocalizedTextService;
import com.xceptance.posters.entity.Product;
import com.xceptance.posters.entity.Variant;
import com.xceptance.posters.service.SessionService;
import com.xceptance.posters.service.CartService;
import com.xceptance.posters.util.PriceFormatter;

/**
 * Handles shopping cart operations: add, update, remove products and view cart.
 * Uses the new entity model (CatalogCart, CartLineItem, Variant, Price).
 *
 * All AJAX-style endpoints return Thymeleaf HTML fragments for use with HTMX.
 */
@Controller
public class CartController
{
    private final CatalogCartRepository cartRepository;
    private final CatalogProductRepository catalogProductRepository;
    private final LocalizedTextService textService;
    private final SessionService sessionService;
    private final PostersProperties props;
    private final CartService cartService;

    @PersistenceContext
    private EntityManager em;

    public CartController(final CatalogCartRepository cartRepository,
                          final CatalogProductRepository catalogProductRepository,
                          final LocalizedTextService textService,
                          final SessionService sessionService,
                          final PostersProperties props,
                          final CartService cartService)
    {
        this.cartRepository = cartRepository;
        this.catalogProductRepository = catalogProductRepository;
        this.textService = textService;
        this.sessionService = sessionService;
        this.props = props;
        this.cartService = cartService;
    }

    // ─── DTOs for JSON Agents ──────────────────────────────────────────

    public record AddToCartRequestDto(int productId, Integer quantity, String size, String finish) {}
    public record AddToCartResponseDto(boolean success, String message, int cartCount) {}

    // ─── View Cart ──────────────────────────────────────────────────────

    @GetMapping("/{locale}/cart")
    public String viewCart(@PathVariable("locale") final String locale, final HttpSession session, final Model model)
    {
        final CatalogCart cart = sessionService.getCart(session);
        final String currency = cartService.getCurrencyForLocale(locale);
        model.addAttribute("cart", cartService.toCartDto(cart, locale, currency));
        return "cart/cart";
    }

    // ─── Add to Cart (WebMCP / JSON API) ───────────────────────────────

    /**
     * Dedicated JSON endpoint for the AI agent (WebMCP) to add items to the cart securely.
     * This endpoint handles finding the requested product variant based on size and finish,
     * enforcing safety limits (e.g. max quantity of 99), and updating the cart totals.
     * 
     * @param payload The AddToCartRequestDto containing productId, quantity, finish, and size.
     * @param session The current HTTP session to look up the active CatalogCart.
     * @param locale  The locale string used to format localized response names and lookup pricing.
     * @return AddToCartResponseDto indicating success state, detailed message, and total cart count.
     */
    @PostMapping(value = "/api/v2/cart/add", consumes = "application/json", produces = "application/json")
    @ResponseBody
    public AddToCartResponseDto addJsonToCart(@RequestBody final AddToCartRequestDto payload,
                                              final HttpSession session,
                                              @RequestParam(value = "locale", required = false, defaultValue = "en-US") final String locale)
    {
        final CatalogCart cart = sessionService.getCart(session);
        final String currency = cartService.getCurrencyForLocale(locale);

        final Product product = catalogProductRepository.findById(payload.productId()).orElse(null);
        if (product == null)
        {
            final int currentQty = cart.getLineItems().stream().mapToInt(CartLineItem::getQuantity).sum();
            return new AddToCartResponseDto(false, "Failed to add to cart: Product not found.", currentQty);
        }

        final int requestedQuantity = payload.quantity() != null && payload.quantity() > 0 ? payload.quantity() : 1;
        final boolean success = cartService.addProductToCart(cart, product, payload.finish(), payload.size(), requestedQuantity, currency);

        if (!success)
        {
            final int currentQty = cart.getLineItems().stream().mapToInt(CartLineItem::getQuantity).sum();
            return new AddToCartResponseDto(false, "Failed to add to cart: Product has no purchasable variations.", currentQty);
        }

        final int newTotal = cart.getLineItems().stream().mapToInt(CartLineItem::getQuantity).sum();
        final String name = textService.getText(product.getNameTextId(), locale);
        return new AddToCartResponseDto(true, "Successfully added " + name + " to the shopping cart.", newTotal);
    }

    // ─── Add to Cart (HTMX) ────────────────────────────────────────────

    @GetMapping("/{locale}/addToCartSlider")
    public String addToCartSlider(@PathVariable("locale") final String locale,
                                  @RequestParam("productId") final int productId,
                                  @RequestParam("finish") final String finish,
                                  @RequestParam("size") final String size,
                                  final HttpSession session,
                                  final Model model)
    {
        final CatalogCart cart = sessionService.getCart(session);
        final String currency = cartService.getCurrencyForLocale(locale);

        final Product product = catalogProductRepository.findById(productId).orElse(null);
        if (product != null)
        {
            cartService.addProductToCart(cart, product, finish, size, 1, currency);
        }

        return populateMiniCartModel(locale, cart, currency, model);
    }

    // ─── Mini Cart (HTMX) ───────────────────────────────────────────────

    @GetMapping("/{locale}/miniCart")
    public String miniCart(@PathVariable("locale") final String locale, final HttpSession session, final Model model)
    {
        final CatalogCart cart = sessionService.getCart(session);
        final String currency = cartService.getCurrencyForLocale(locale);
        return populateMiniCartModel(locale, cart, currency, model);
    }

    // ─── Update Quantity (HTMX) ─────────────────────────────────────────

    /**
     * Updates the quantity of a single cart line item and re-renders the cart body.
     * An empty, non-numeric or out-of-range quantity leaves the cart untouched. The response then shows the
     * quantity still stored in the cart, plus a localized message on the affected line. It is deliberately a
     * regular 200 response, because the storefront configures HTMX not to swap in 4xx/5xx responses.
     *
     * @param locale        The storefront locale from the URL.
     * @param cartProductId The ID of the cart line item to update.
     * @param productCount  The raw quantity as entered by the shopper.
     * @param session       The current HTTP session to look up the active CatalogCart.
     * @param model         The model for the rendered fragment.
     * @return the cart body fragment
     */
    @PostMapping("/{locale}/updateProductCount")
    public String updateProductCount(@PathVariable("locale") final String locale,
                                     @RequestParam("cartProductId") final int cartProductId,
                                     @RequestParam(value = "productCount", required = false) final String productCount,
                                     final HttpSession session,
                                     final Model model)
    {
        final CatalogCart cart = sessionService.getCart(session);
        final String currency = cartService.getCurrencyForLocale(locale);

        final OptionalInt quantity = cartService.parseQuantity(productCount);
        if (quantity.isEmpty())
        {
            model.addAttribute("quantityErrorItemId", cartProductId);
            model.addAttribute("minQuantity", CartService.MIN_LINE_ITEM_QUANTITY);
            model.addAttribute("maxQuantity", CartService.MAX_LINE_ITEM_QUANTITY);
            return populateCartBodyModel(locale, cart, currency, model);
        }

        for (final CartLineItem li : cart.getLineItems())
        {
            if (li.getId() != null && li.getId() == cartProductId)
            {
                li.setQuantity(quantity.getAsInt());
                break;
            }
        }
        cartService.recalculateTotals(cart, currency);
        cartRepository.save(cart);

        return populateCartBodyModel(locale, cart, currency, model);
    }

    // ─── Delete from Cart (HTMX) ────────────────────────────────────────

    @PostMapping("/{locale}/deleteFromCart")
    public String deleteFromCart(@PathVariable("locale") final String locale,
                                @RequestParam("cartProductId") final int cartProductId,
                                final HttpSession session,
                                final Model model)
    {
        final CatalogCart cart = sessionService.getCart(session);
        final String currency = cartService.getCurrencyForLocale(locale);

        cart.getLineItems().removeIf(li -> li.getId() != null && li.getId() == cartProductId);
        cartService.recalculateTotals(cart, currency);
        cartRepository.save(cart);

        return populateCartBodyModel(locale, cart, currency, model);
    }

    // ─── Update Price (HTMX - product detail page) ──────────────────────

    @PostMapping("/{locale}/updatePrice")
    public String updatePrice(@PathVariable("locale") final String locale,
                              @RequestParam("productId") final int productId,
                              @RequestParam("size") final String size,
                              @RequestParam(value = "finish", required = false, defaultValue = "matte") final String finish,
                              final Model model)
    {
        final String currency = cartService.getCurrencyForLocale(locale);
        String formattedPrice = "$0.00";

        final Product product = catalogProductRepository.findById(productId).orElse(null);
        if (product != null)
        {
            final Variant variant = cartService.findVariant(product, finish, size);
            if (variant != null)
            {
                final BigDecimal price = cartService.lookupPrice(variant.getFullSku(), currency);
                formattedPrice = PriceFormatter.format(price, locale);
            }
        }

        model.addAttribute("formattedPrice", formattedPrice);
        return "fragments/priceFragment :: price";
    }

    // ─── Helpers ────────────────────────────────────────────────────────

    private String populateMiniCartModel(final String locale, final CatalogCart cart, final String currency, final Model model)
    {
        final CartDto cartDto = cartService.toCartDto(cart, locale, currency);
        model.addAttribute("cartProducts", cartDto.products());
        model.addAttribute("cartProductCount", cartDto.productCount());
        model.addAttribute("subTotalPrice", cartDto.subTotalPrice());
        model.addAttribute("unitLength", unitLengthForLocale(locale));
        return "fragments/miniCartFragment";
    }

    private String populateCartBodyModel(final String locale, final CatalogCart cart, final String currency, final Model model)
    {
        final CartDto cartDto = cartService.toCartDto(cart, locale, currency);
        model.addAttribute("cart", cartDto);
        return "fragments/cartBodyFragment";
    }

    private String unitLengthForLocale(final String locale)
    {
        if (locale.startsWith("de") || locale.equals("en-GB") || locale.equals("sv-SE")) return "cm";
        return props.getUnitOfLength();
    }
}
