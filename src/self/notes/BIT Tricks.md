# Bit Tricks

## 1\. Multiplication / Division by 2 ↔ Binary Shifts

### Intuition

Multiplying a binary number by 2 shifts all its bits **left by one position**.

```
5  = 101
10 = 1010
```

So:

```
x * 2  →  x << 1
```

The converse is just as important:

> **Dividing by 2 shifts the bits right.**

```
40 = 101000
20 = 010100
10 = 001010
 5 = 000101
```

So:

```
x / 2  →  x >> 1
```

### Deeper intuition

Every number can be written as:

$$
n = 2^k \times m
$$

where `m` is odd.

In binary, multiplying `m` by $2^k$ simply appends `k` zeroes:

```
5 = 101

5 × 2  = 1010
5 × 4  = 10100
5 × 8  = 101000
```

Therefore:

> **Trailing zeroes in binary represent the factors of 2 in the number.**

For example:

```
40 = 101000
          ↑↑↑
       3 trailing zeroes
```

Therefore:

$$
40 = 2^3 \times 5
$$

If I repeatedly divide by 2, I am literally stripping those trailing zeroes and extracting the odd part:

```
40 → 20 → 10 → 5
```

### Problem triggers

If a problem talks about:

- repeatedly dividing by 2
- factors of 2
- the odd part of a number
- removing powers of 2
- divisibility by powers of 2
- trailing zeroes in binary

I should immediately think:

> **Binary shifts / trailing zeroes / $n = 2^k m$**

---

## 2\. `n & (n - 1)` ↔ Removing the Lowest Set Bit

### Intuition

Subtracting 1 from a binary number does something very useful:

> **It turns the rightmost `1` into `0` and turns everything after it into `1`.**

Example:

```
  101000
-      1
---------
  100111
```

So:

```
n     = 101000
n - 1 = 100111
```

Now AND them:

```
  101000
& 100111
---------
  100000
```

The **rightmost `1` of `n` has disappeared**.

Therefore:

```
n & (n - 1)
```

can be thought of as:

> **Remove the lowest set bit (`1`) from `n`.**

### Special case: powers of 2

A power of 2 has exactly one `1` bit:

```
1   = 0001
2   = 0010
4   = 0100
8   = 1000
16  = 10000
```

If there is only one `1`, removing the lowest set bit removes **the only set bit**:

```
  1000
& 0111
------
  0000
```

Therefore:

```
n & (n - 1) == 0
```

means:

> **There was only one set bit.**

And therefore:

> **`n` is a power of 2.**

### Example: not a power of 2

```
12 = 1100

12 - 1 = 1011

  1100
& 1011
------
  1000
```

The result isn't zero because `12` had another `1` bit.

### Problem triggers

If a problem involves:

- checking whether a number is a power of 2
- removing/counting set bits
- repeatedly removing the lowest set bit
- binary numbers where individual `1` bits matter

I should think:

> **What happens with `n & (n - 1)`?**

The mental associations I want to build are:

```
"factor of 2"     → binary shift
"divide by 2"     → right shift
"trailing zeroes" → powers of 2
"power of 2"      → exactly one set bit
"lowest set bit"  → n & (n - 1)
```

The XOR result is even if the number of odd elements is even, and odd if the number of odd elements is odd.
