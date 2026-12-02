# `AtomicInteger.incrementAndGet()`

`counter++` looks like one operation, but it's three: read the value, add one, write it back.
When two threads interleave these steps, both can read the same value and one increment is lost - even if `counter` is `volatile`.

[`AtomicInteger.incrementAndGet()`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/atomic/AtomicInteger.html#incrementAndGet()) performs all three steps as one atomic, lock-free operation and returns the new value
(`getAndIncrement()` returns the old one - like `++i` vs `i++`).

* **Pitfall:** calling `get()` and then `set()` is still two separate operations - another thread can sneak in between (see the next tasks).
* **Tip:** for counters updated by many threads but read rarely (e.g. statistics), [`LongAdder`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/atomic/LongAdder.html) scales better under high contention.
