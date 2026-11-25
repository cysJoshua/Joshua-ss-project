# Fixing `BrokenBigDecimalInvoice.java`

This guide covers the four common `BigDecimal` bugs in `BrokenBigDecimalInvoice.java` and how to resolve them.

---

## 1. Unquoted `double` in `BigDecimal` Constructor

* **Problem:** Passing a raw `double` like `new BigDecimal(19.99)` introduces binary floating-point inaccuracy (e.g., `19.9899999999999984368...`).
* **Fix:** Pass the number as a quoted `String` instead.

```java
// Correct
BigDecimal price = new BigDecimal("19.99");
```
---

## 2. Ignoring Return Value of `.add()`

* **Bug:** `BigDecimal` objects are immutable. Calling `subtotal.add(shipping);` without saving the result leaves `subtotal` unchanged.
* **Fix:** Reassign the returned `BigDecimal` back to `subtotal`.

```java
// Wrong
subtotal.add(shipping);

// Correct
subtotal = subtotal.add(shipping);
```

---

## 3. Comparing Values with `.equals()` Instead of `.compareTo()`

* **Bug:** `.equals()` checks both numeric value **and** scale (`50.0` is not equal to `50.00`), causing the `$50.00` free-shipping promo check to fail.
* **Fix:** Use `.compareTo(...) == 0` to compare numerical value regardless of all zeros.

```java
// Wrong
if (subtotal.equals(new BigDecimal("50.00"))) {

// Correct
if (subtotal.compareTo(new BigDecimal("50.00")) == 0) {
```

---

## 4. Dividing Without Scale and `RoundingMode`

* **Bug:** Calling `.divide(new BigDecimal("3"))` throws an `ArithmeticException` at runtime whenever the result is a decimal (like `10.00 / 3 = 3.333...`).
* **Fix:** Specify a scale of `2` decimal places and `RoundingMode.HALF_UP` (and make sure `java.math.RoundingMode` is imported).

```java
import java.math.RoundingMode;

// wrong 
BigDecimal installment = total.divide(new BigDecimal("3"));

// Correct
BigDecimal installment = total.divide(new BigDecimal("3"), 2, RoundingMode.HALF_UP);
```
