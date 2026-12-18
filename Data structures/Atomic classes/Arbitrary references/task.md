# `AtomicReference`

**Warning**: this task is tricky.

Using `AtomicReference` try to implement a singleton pattern.
`Singleton` should be created lazily and only once.
Even if multiple threads are calling `getOrCreate` method concurrently.

* **Starting point:** `getOrCreate()` already contains a natural first attempt based on `updateAndGet()`. Run the tests - in some repetitions `create()` is called twice.
  That's because [`updateAndGet()`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/atomic/AtomicReference.html#updateAndGet(java.util.function.UnaryOperator)) re-applies the function when another thread wins the race, so the function must be side-effect-free - and `create()` isn't.
* **What the tests check:** `create()` is invoked exactly once even when `getOrCreate()` is called 100 times in parallel (repeated 10,000 times), every call returns the same instance, and `get()` stays empty until the first `getOrCreate()`.

<div class="hint">
  This is actually impossible with `AtomicReference` alone, without any extra synchronization (!)
</div>
