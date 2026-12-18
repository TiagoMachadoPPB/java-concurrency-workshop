# `AtomicBoolean`

The biggest benefit of `AtomicBoolean` is changing the value of the variable atomically, based on condition.
I.e. you can flip it from `true` to `false` or vice versa without losing any updates.
Technically, you can implement critical section using `AtomicBoolean` as well.

* **Your task:** build a non-blocking lock on top of the `lock` flag. `tryLock()` returns `true` only if the lock was free and this call took it; `tryUnlock()` returns `true` only if the lock was taken and this call released it. Otherwise both return `false` right away.
* **What the tests check:** three `tryLock()` calls return `true, false, false`, then three `tryUnlock()` calls return `true, false, false`. Then 2 million random calls run on many threads, and the number of successful `tryLock()` calls minus successful `tryUnlock()` calls must end up being 0 or 1 - there is never more than one owner.
* **Pitfall:** `get()` followed by `set()` is a *check-then-act* race - two threads can both see `false` and both "acquire" the lock.

<div class="hint">

[`AtomicBoolean`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/atomic/AtomicBoolean.html) can change its value only if it currently equals an expected value - in one atomic step - and tell you whether it did.

</div>
