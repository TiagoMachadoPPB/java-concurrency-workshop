Create an `ExecutorService` that uses just one worker thread.
The queue in front of that executor should hold at most 10 tasks.

* **What the tests check:** 11 long-running tasks are accepted (1 running + 10 waiting) and `shutdownNow()` returns exactly the 10 that never started. Submitting one more must throw `RejectedExecutionException`.
* **Pitfall:** `Executors.newSingleThreadExecutor()` and `newFixedThreadPool()` use an *unbounded* queue - under overload, tasks pile up (until you run out of memory) instead of being rejected.

<div class="hint">
  Check out the implementation of `Executors.newSingleThreadExecutor()`, especially how the queue is defined.
</div>

<div class="hint">

Read the *Queuing* and *Rejected tasks* sections of [`ThreadPoolExecutor`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/ThreadPoolExecutor.html).

</div>
