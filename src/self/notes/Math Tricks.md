Yes — **this is absolutely worth writing down**, but I'd put it under **Math Tricks / Number Theory**, because the reusable intuition is much bigger than this one problem.

I'd write it in the same trigger-oriented style you liked:

Math Tricks — Track Prime Factors

# Math Tricks

## Composite multiplication/division → Track prime factors

### Trigger

If a problem gives operations like:

```
×2
÷6
×12
÷15
...
```

and asks me to reach some target number, **factor the operation into primes**.

### Intuition

Instead of thinking about the whole number, track its prime factors independently.

For example:

$$
n=2^x3^y
$$

and the operations are:

```
×2  → adds one factor of 2
÷6  → removes one factor of 2 AND one factor of 3
```

So I can track the exponents separately.

### Example: ×2 and ÷6

Suppose:

$$
n=2^x3^y
$$

To reach `1`:

- Every factor of 3 must disappear because `1` has no factor of 3.
- Only `/6` removes a factor of 3.
- Therefore I must perform exactly `y` divisions by 6.

But those `y` divisions require `y` factors of 2.

I initially have only `x` factors of 2.

So I am missing:

$$
y-x
$$

factors of 2.

Each `×2` creates one, so:

\\text{# of ×2 operations}=y-x

Total operations:

$$
y+(y-x)=2y-x
$$

### Important mental model

Think of prime factors as **resources**.

```
n = 2^x × 3^y

×2 → +1 two
÷6 → -1 two, -1 three
```

The target determines how many of each resource must remain.

### General trigger

> **Multiplication/division by composite numbers → factor them into primes and track the exponents.**
