`synchronized` keyword can protect critical section.

Every Java object has an intrinsic lock (*monitor*): `synchronized (obj) { ... }` holds `obj`'s monitor for the duration of the block.
A `synchronized` instance method locks `this`, a `static synchronized` method locks the class object - like `Task.class` in `Task.java`.

* The monitor is released automatically, even when an exception is thrown, and it's reentrant.
* Besides mutual exclusion, it guarantees [visibility](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/package-summary.html#MemoryVisibility): whatever a thread wrote before leaving a `synchronized` block is seen by the next thread entering a block on the *same* object.
* **Pitfall:** all code touching the shared state must lock the *same* object - two different locks protect nothing.
* **Pitfall:** avoid locking on objects other code may also lock, such as string literals or boxed numbers (they can be shared across the whole JVM).
* **Pitfall:** a thread waiting for a monitor can't time out or be interrupted - use `ReentrantLock` when you need that.
