Multiple threads are waiting to start at the same time.

[`CountDownLatch`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/CountDownLatch.html) starts with a count: `await()` blocks until the count reaches zero, `countDown()` decrements it.
Once it hits zero, all waiting threads are released at once - and later `await()` calls return immediately.

* **Try it:** run `main()` in `Task.java`. Three tasks log `Starting` one second apart and block on the latch; when `main` calls `countDown()`, all three log `Executing` at the same moment.
* **Pitfall:** a latch is one-shot - its count can't be reset. If you need a reusable barrier, see `CyclicBarrier`.
