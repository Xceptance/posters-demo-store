# Checkout - Invalid Credit Card Handling & Aborted Checkout

A customer with items in their cart navigates through the checkout flow to the Payment step and enters invalid payment credentials (invalid Luhn checksum, expired date, invalid CVV length, or empty name). The system enforces client-side and server-side validation rules, highlights invalid fields with accessible error messages, prevents progression to the Order Review step, and allows the user to safely abandon or navigate away from checkout without losing their cart contents.

## Metadata

- **Test ID:** TC_CHK_004
- **Version:** 1.0
- **Software Version:** >= 1.0.0
- **Domains:** Checkout, Payment, Cart
- **Priority:** 🟠 High
- **Status:** 👀 To Be Reviewed
- **Execution Type:** Manual
- **Suite:** 🔄 Regression, 🧪 Full, 🔒 Security
- **Requirements:**
  - N/A
- **Tags:** `checkout`, `payment`, `credit-card`, `validation`, `negative`, `error-handling`, `tobeautomated`
- **Author:** Antigravity (AI) (2026-08-21)
- **Reviewers:**
  - N/A

## Comments

> [!TIP]
> The Posters store implements dual-layer payment validation:
> 1. Real-time client-side checks (`credit-card.js`) validating Luhn checksum on blur/submit, automatic MM/YY date checks, vendor detection, and dynamic CVV length (3 digits for Visa/MC, 4 digits for Amex).
> 2. Server-side validation (`CheckoutService.java`) with localized error messages if requests bypass client scripts.
>
> When testing abortion, verify that navigating back to `/cart` or the store homepage does not clear or corrupt existing cart line items.

## Preconditions

- The Posters Demo Store is running.
- The user (Guest or Registered) has added at least 1 product to the cart.
- The user has completed Step 1 (Shipping Address) and Step 2 (Billing Address) and is currently on Step 3 (`/checkout/payment`).

## Test Data (Common Constants)

These values are constant across all test profiles. Sensitive fields use explicit suffix notation and inline mock stand-ins.

| Field | Value |
| :--- | :--- |
| Valid Cardholder Name | `John Doe` |
| Valid Expiry MM/YY | `12/30` |
| Valid CVV (private) | `123` (mock: `mockCvv_valid`) |
| Valid Visa Card Number (sensitive) | `4111111111111111` (mock: `mockCard_visa`) |
| Valid Amex Card Number (sensitive) | `378282246310005` (mock: `mockCard_amex`) |

---

## Test Profiles (Logical Scenarios)

> Each checked profile represents a specific invalid payment permutation to execute.

| Run | ID | Invalid Field Under Test | Input Value | Expected Vendor Badge | Expected Error Message |
| :---: | :--- | :--- | :--- | :---: | :--- |
| - [x] | `Inv-Luhn` | Card Number (Luhn failure) | `4111 1111 1111 1112` | Visa | `Please enter a valid credit card number.` |
| - [x] | `Inv-Expired` | Expiry Date (Past date) | `01/20` | Visa | `Card is expired.` |
| - [x] | `Inv-CVV-Visa` | CVV (Insufficient digits) | `12` | Visa | `CVV must be 3 digits.` |
| - [x] | `Inv-CVV-Amex` | CVV (Insufficient digits for Amex) | `123` | American Express | `CVV must be 4 digits.` |
| - [ ] | `Inv-EmptyName`| Cardholder Name (Blank) | *(empty / whitespace)* | Visa | `Please enter the cardholder name.` |

---

## Steps

### 1. Reach the Payment Step with Cart Items

- **Action:** Add a product to the cart, navigate through `/checkout/shippingAddress` and `/checkout/billingAddress`, and land on Step 3 (`/checkout/payment`).
- **Data:** Valid shipping and billing address information.
- **Verify:** The payment page is displayed with Step 3 active in the checkout progress bar. Form inputs for Card Number, Name on Card, Expiry, and CVV are visible.

### 2. Enter Invalid Card Parameter

- **Action:** Enter the test data corresponding to the active `${Invalid Field Under Test}` profile:
  - Enter Cardholder Name: `${Valid Cardholder Name}` (or leave blank if testing `${Inv-EmptyName}`).
  - Enter Card Number: `${Input Value}` (or `${Valid Visa Card Number}` / `${Valid Amex Card Number}`).
  - Enter Expiry Date: `${Input Value}` (or `${Valid Expiry MM/YY}`).
  - Enter CVV: `${Input Value}` (or `${Valid CVV}`).
- **Data:** Input values from `${Test Profiles}`.
- **Verify:**
  - If a valid prefix is entered, the detected vendor badge updates to `${Expected Vendor Badge}` (e.g. Visa or American Express).
  - If an Amex card is entered, the CVV placeholder and `maxlength` automatically update to 4 digits.

### 3. Trigger Validation on Blur or Submission

- **Action:** Tab out of the invalid field or click the "Continue to Review" (`#btn-submit-payment`) button.
- **Data:** N/A
- **Verify:**
  - The invalid input field receives the `.is-invalid` CSS class (red border).
  - An inline `.invalid-feedback` message appears directly below the input matching `${Expected Error Message}`.
  - The browser focus is placed on the first invalid field.
  - The form is **not** submitted, and the page remains on Step 3 (`/checkout/payment`) without advancing to Step 4.

### 4. Verify Server-Side Error Display (Fallback Verification)

- **Action:** Submit the form with invalid data (or via direct POST request without client JavaScript).
- **Data:** Invalid payload from Step 2.
- **Verify:** The page re-renders with a top-level alert box (`.alert-danger`) listing the rejection reason, while preserving non-sensitive input fields (Cardholder Name, Expiry) and masking the card number.

### 5. Abort Checkout Flow

- **Action:** Click the store header logo or the "Cart" navigation link to abandon the checkout process.
- **Data:** N/A
- **Verify:**
  - The user is navigated away from the checkout pages (e.g., to the homepage or `/cart`).
  - No order confirmation is generated.
  - No order record is created in the database.

### 6. Verify Cart State and Content Integrity

- **Action:** Open the shopping cart page (`/cart`).
- **Data:** N/A
- **Verify:**
  - The cart badge counter continues to display the original item quantity.
  - The cart table lists the exact product SKU, selected options (size/finish), unit price, and subtotal that were present prior to initiating checkout.
  - No cart items are removed, duplicated, or corrupted.

---

## Pass/Fail Criteria

- **Pass:** Invalid credit card inputs are immediately caught by validation, clear and accessible error messages are presented, checkout progression is blocked, and abandoning the checkout flow leaves cart contents completely intact.
- **Fail:** Invalid card data is accepted, the user is erroneously allowed to advance to the Review/Confirmation step, validation error messages are missing or misleading, or cart contents are lost/corrupted upon navigating away from payment.

---

## Postconditions

- The cart remains intact with the original product line items and quantities.
- No charge or order record is created in the system.

---

## Related Cases

- [TC_CHK_001: Guest Checkout (Happy Path)](./TC_CHK_001.md)
- [TC_CHK_002: Registered User Checkout (Happy Path)](./TC_CHK_002.md)
- [TC_CHK_003: Cart Modification During Checkout](./TC_CHK_003.md)

---

## Change History

| Date | Version | Author | Description |
| :--- | :--- | :--- | :--- |
| 2026-08-21 | 1.0 | Antigravity (AI) | Initial creation of negative validation and aborted checkout test case covering Luhn check, expired card, CVV length, and cart persistence on abort. |
