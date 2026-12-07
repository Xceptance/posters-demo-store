# Registered User Checkout (Happy Path)

An authenticated, registered customer adds items to their shopping cart, proceeds through the multi-step checkout workflow with pre-filled account details, provides shipping and billing information, submits credit card payment with real-time vendor detection, reviews the order summary, and successfully places the order.

## Metadata

- **Test ID:** TC_CHK_002
- **Version:** 2.0
- **Software Version:** >= 1.0.0
- **Domains:** Checkout, Account, Cart
- **Priority:** 🔴 Critical
- **Status:** 👀 To Be Reviewed
- **Execution Type:** Manual
- **Suite:** 🚀 Smoke, 🔄 Regression, 🧪 Full
- **Requirements:**
  - N/A
- **Tags:** `registered`, `checkout`, `happy-path`, `tobeautomated`
- **Author:** Antigravity (AI) (2026-08-21)
- **Reviewers:**
  - N/A

## Comments

> [!TIP]
> Ensure a valid registered customer account exists before executing this test case. When navigating to the shipping address page while logged in, the application automatically pre-populates the customer's first name and last name from the active session.

## Preconditions

- The Posters Demo Store is running.
- A registered customer account exists in the system (e.g. via prior registration or database seed).
- The customer is authenticated and logged in.
- The browser cart is empty.

## Test Data (Common Constants)

These values are constant across all test profiles. Sensitive fields use explicit suffix notation and inline mock stand-ins.

| Field | Value |
| :--- | :--- |
| Customer Email (sensitive) | `jane.doe@example.com` (mock: `mock_jane@example.com`) |
| Customer Password (private) | `TopSecret123!` (mock: `mockPassword_regUser`) |
| Shipping Company | `Acme Corp` |
| Shipping Address | `456 Commerce Blvd` |
| Shipping City | `Austin` |
| Shipping State | `Texas` |
| Shipping ZIP | `78701` |
| Card Number (sensitive) | `4111111111111111` (mock: `mockCard_visa4111`) |
| Name on Card | `Jane Doe` |
| Expiry MM/YY | `12/30` |
| CVV (private) | `123` (mock: `mockCvv_123`) |

---

## Test Profiles (Logical Scenarios)

> Each checked profile represents a distinct logical dataset to execute across supported regional locales.

| Run | ID | Locale | Country Option | Product SKU | Subtotal | Tax Rate | Expected Total |
| :---: | :--- | :---: | :--- | :--- | :---: | :---: | :---: |
| - [x] | `Reg-US` | `en-US` | `United States` | Standard Poster 1 | `$17.00` | `6.00%` | `$25.44` |
| - [x] | `Reg-DE` | `de-DE` | `Germany` | Standard Poster 1 | `14,96 €` | `19,00 %` | `24,70 €` |
| - [ ] | `Reg-JP` | `ja-JP` | `Japan` | Standard Poster 1 | `¥1,700` | `10.00%` | `¥2,560` |

---

## Steps

### 1. Log In to Account

- **Action:** Open the header login menu, enter `${Customer Email}` and `${Customer Password}`, and click "Sign In".
- **Data:** `Email` = `${Customer Email}`, `Password` = `${Customer Password}`
- **Verify:** The user is logged in. The header displays the customer's greeting name and the cart badge shows 0 items.

### 2. Add Product to Cart

- **Action:** Navigate to the catalog, select `${Product SKU}`, choose default dimensions and matte finish, then click "Add to Cart".
- **Data:** `Product` = `${Product SKU}`
- **Verify:** The mini-cart and cart counter update to show 1 item with subtotal `${Subtotal}`.

### 3. Proceed to Checkout

- **Action:** Open the shopping cart page and click "Checkout" (`/checkout/shippingAddress`).
- **Data:** N/A
- **Verify:** The user is directed to Step 1 (Shipping Address). The checkout progress indicator displays Step 1 as active. The `First Name` and `Last Name` form fields are pre-filled with the authenticated customer's name.

### 4. Enter Shipping Details

- **Action:** Fill in the remaining shipping address fields and click "Continue to Billing".
- **Data:** `Company` = `${Shipping Company}`, `Address` = `${Shipping Address}`, `City` = `${Shipping City}`, `State` = `${Shipping State}`, `ZIP` = `${Shipping ZIP}`, `Country` = `${Country Option}`
- **Verify:** The user is transitioned to Step 2 (Billing Address). The checkout indicator advances to Step 2.

### 5. Confirm Billing Address

- **Action:** On the Billing Address page, verify that the shipping address is displayed. If entering new billing details is not required, proceed by checking "Same as shipping address" or confirming billing fields, then click "Continue to Payment".
- **Data:** Same as Shipping Address
- **Verify:** The user is transitioned to Step 3 (Payment). The checkout progress indicator advances to Step 3.

### 6. Enter Credit Card Payment

- **Action:** Enter the cardholder name, 16-digit card number, expiration date, and CVV.
- **Data:** `Card Number` = `${Card Number}`, `Name on Card` = `${Name on Card}`, `Expiry` = `${Expiry MM/YY}`, `CVV` = `${CVV}`
- **Verify:** 
  - The card vendor badge automatically detects and displays "Visa".
  - The card number input auto-formats with standard 4-digit grouping.
  - The secure payment shield badge is visible.
- **Action:** Click "Continue to Review".
- **Verify:** The user is transitioned to Step 4 (Order Review / Place Order).

### 7. Review and Place Order

- **Action:** Review the Order Summary page for item description, pre-filled customer email, shipping address, masked payment method (`**** **** **** 1111`), subtotal `${Subtotal}`, tax rate `${Tax Rate}`, and expected total `${Expected Total}`.
- **Data:** N/A
- **Verify:** All totals match `${Expected Total}` precisely. Click "Place Order".

### 8. Order Confirmation

- **Action:** Observe the final Order Confirmation page (`/checkout/orderConfirmation`).
- **Data:** N/A
- **Verify:**
  - The confirmation heading ("Thank you for your order!") is displayed.
  - A unique alphanumeric Order Number is generated and displayed.
  - Masked credit card details and the detected vendor badge (Visa) are shown in the summary.
  - The header cart badge resets to 0.

---

## Pass/Fail Criteria

- **Pass:** The registered customer seamlessly completes all 4 checkout steps leveraging pre-filled account information, payment is verified with real-time vendor detection, and the order is placed with exact total calculations matching `${Expected Total}`.
- **Fail:** Customer session details fail to pre-populate, address or payment steps reject valid inputs, tax/total calculations mismatch, or an unhandled exception occurs.

---

## Postconditions

- The active session cart is emptied and reset to 0 items.
- A new order record is persisted in the database associated with the customer's email and unique order ID.

---

## Related Cases

- [TC_CHK_001: Guest Checkout (Happy Path)](./TC_CHK_001.md)
- [TC_CHK_003: Cart Modification During Checkout](./TC_CHK_003.md)
- [TC_CHK_004: Checkout - Invalid Credit Card Handling & Aborted Checkout](./TC_CHK_004.md)

---

## Change History

| Date | Version | Author | Description |
| :--- | :--- | :--- | :--- |
| 2026-04-17 | 1.0 | Antigravity (AI) | Initial creation |
| 2026-08-21 | 2.0 | Antigravity (AI) | Modernized to TEMPLATE.md standard: added multi-locale Test Profiles, dual-context mock stand-ins, pre-fill validations, and tobeautomated tag. |
