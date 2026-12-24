/*
 * Copyright (c) 2026 Xceptance Software Technologies GmbH
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
// AI-generated: Claude Opus 5.6
package com.xceptance.posters.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import com.xceptance.posters.entity.CartLineItem;
import com.xceptance.posters.entity.CatalogCart;
import com.xceptance.posters.repository.CatalogCartRepository;
import com.xceptance.posters.service.CartService;
import com.xceptance.posters.service.SessionService;

/**
 * Tests the quantity update of the storefront cart page, in particular the handling of empty and invalid quantities.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class CartControllerTest
{
    private static final int INITIAL_QUANTITY = 2;

    private static final BigDecimal UNIT_PRICE = new BigDecimal("10.00");

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private SessionService sessionService;

    @Autowired
    private CartService cartService;

    @Autowired
    private CatalogCartRepository cartRepository;

    private MockHttpSession session;

    private int editedItemId;

    private int otherItemId;

    @BeforeEach
    void createCartWithTwoItems()
    {
        session = new MockHttpSession();

        final CatalogCart cart = sessionService.getCart(session);
        cart.addLineItem(createLineItem("TEST-EDITED-0001"));
        cart.addLineItem(createLineItem("TEST-OTHER-0001"));
        cartService.recalculateTotals(cart, "USD");
        cartRepository.saveAndFlush(cart);

        editedItemId = findItem("TEST-EDITED-0001").getId();
        otherItemId = findItem("TEST-OTHER-0001").getId();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "0", "-1", "abc", "1.5", "1000", "2147483647", "99999999999"})
    void invalidQuantityKeepsCartAndShowsMessage(final String quantity) throws Exception
    {
        updateQuantity("en-US", quantity)
            .andExpect(content().string(containsString("id=\"qty-error-" + editedItemId + "\"")))
            .andExpect(content().string(not(containsString("id=\"qty-error-" + otherItemId + "\""))))
            .andExpect(content().string(containsString("Quantity not changed. Please enter a whole number from 1 to 999.")));

        assertCart(INITIAL_QUANTITY, "40.00");
    }

    @Test
    void missingQuantityKeepsCartAndShowsMessage() throws Exception
    {
        perform(post("/en-US/updateProductCount"))
            .andExpect(content().string(containsString("id=\"qty-error-" + editedItemId + "\"")));

        assertCart(INITIAL_QUANTITY, "40.00");
    }

    @ParameterizedTest
    @CsvSource({"1, 30.00", "5, 70.00", "999, 10010.00"})
    void validQuantityUpdatesCartWithoutMessage(final int quantity, final String expectedSubTotal) throws Exception
    {
        updateQuantity("en-US", String.valueOf(quantity))
            .andExpect(content().string(not(containsString("qty-error-"))));

        assertCart(quantity, expectedSubTotal);
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
        "de-DE | Menge nicht geändert. Bitte geben Sie eine ganze Zahl von 1 bis 999 ein.",
        "sv-SE | Antalet ändrades inte. Ange ett heltal från 1 till 999.",
        "ja-JP | 数量は変更されませんでした。1から999までの整数を入力してください。"
    })
    void messageIsLocalized(final String locale, final String expectedMessage) throws Exception
    {
        updateQuantity(locale, "").andExpect(content().string(containsString(expectedMessage)));
    }

    private ResultActions updateQuantity(final String locale, final String quantity) throws Exception
    {
        return perform(post("/" + locale + "/updateProductCount").param("productCount", quantity));
    }

    private ResultActions perform(final MockHttpServletRequestBuilder request) throws Exception
    {
        return mockMvc.perform(request.session(session)
                                      .with(csrf())
                                      .header("HX-Request", "true")
                                      .param("cartProductId", String.valueOf(editedItemId)))
                      .andExpect(status().isOk())
                      .andExpect(view().name("fragments/cartBodyFragment"));
    }

    private void assertCart(final int expectedQuantity, final String expectedSubTotal)
    {
        assertThat(findItem("TEST-EDITED-0001").getQuantity()).isEqualTo(expectedQuantity);
        assertThat(findItem("TEST-OTHER-0001").getQuantity()).isEqualTo(INITIAL_QUANTITY);
        assertThat(sessionService.getCart(session).getSubTotal()).isEqualByComparingTo(expectedSubTotal);
    }

    private CartLineItem findItem(final String sku)
    {
        return sessionService.getCart(session).getLineItems().stream()
                             .filter(item -> sku.equals(item.getSku()))
                             .findFirst()
                             .orElseThrow();
    }

    private static CartLineItem createLineItem(final String sku)
    {
        final CartLineItem item = new CartLineItem();
        item.setSku(sku);
        item.setProductName(sku);
        item.setQuantity(INITIAL_QUANTITY);
        item.setUnitPrice(UNIT_PRICE);
        return item;
    }
}
