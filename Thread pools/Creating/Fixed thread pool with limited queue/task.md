Create a thread pool with a fixed number of threads (**4**) and a queue limited to (**2**) tasks.

* **What the tests check:** 4 blocking tasks run at the same time. With 6 tasks, the extra 2 wait in the queue and start once the first ones finish. The 7th submission must be rejected with `RejectedExecutionException`.
* **Pitfall:** a `ThreadPoolExecutor` starts threads beyond its core size only when the queue is full. If the maximum pool size is bigger than the core size, the 7th task gets a new thread instead of being rejected.

<div class="hint">

See the *Core and maximum pool sizes* and *Queuing* sections of [`ThreadPoolExecutor`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/ThreadPoolExecutor.html).

</div>
