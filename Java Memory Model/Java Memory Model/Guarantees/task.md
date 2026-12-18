# `volatile`

* **Visibility:** a write to a `volatile` field [*happens-before*](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/package-summary.html#MemoryVisibility) every subsequent read of that field - readers never see a stale value.
* **Ordering:** everything a thread wrote *before* writing a `volatile` field is visible to a thread that later reads that field - a cheap way to safely publish an object or a "stop" flag.
* **No atomicity:** `volatileCounter++` can still lose updates - use atomic classes or locks for read-modify-write.

# `synchronized`

* **Mutual exclusion:** only one thread at a time holds a given monitor.
* **Visibility:** releasing a monitor *happens-before* every later acquisition of the same monitor, so a thread entering a block synchronized on the same object sees all earlier writes.
* **Pitfall:** without `volatile` or `synchronized`, a thread looping on a plain `boolean` flag may never see another thread's update - the JIT is allowed to read the flag just once, before the loop.
