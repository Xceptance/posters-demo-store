# Checkout Domain Test Cases

This directory contains manual functional test cases for the Checkout domain, covering guest checkout, registered user checkout, cart modification, and payment validation & error handling.

## Test Case Index

| Test ID | Title | Priority | Suite | Objective |
| :--- | :--- | :--- | :--- | :--- |
| [TC_CHK_001](./TC_CHK_001.md) | Guest Checkout (Happy Path) | 🔴 Critical | 🚀 Smoke, 🔄 Regression, 🧪 Full | Verify an anonymous guest user can successfully place an order from start to finish. |
| [TC_CHK_002](./TC_CHK_002.md) | Registered User Checkout (Happy Path) | 🔴 Critical | 🚀 Smoke, 🔄 Regression, 🧪 Full | Verify an authenticated customer can checkout leveraging pre-filled account details. |
| [TC_CHK_003](./TC_CHK_003.md) | Cart Modification During Checkout | 🟡 Medium | 🔄 Regression, 🧪 Full | Verify total recalculates correctly when item quantity is modified mid-checkout. |
| [TC_CHK_004](./TC_CHK_004.md) | Checkout - Invalid Credit Card Handling & Aborted Checkout | 🟠 High | 🔄 Regression, 🧪 Full, 🔒 Security | Verify payment validation rejects invalid card details and preserves cart contents on checkout abortion. |

## Domain Documentation & Review
* [ISTQB & ISO 25010 Quality Review](./ISTQB_REVIEW.md)
