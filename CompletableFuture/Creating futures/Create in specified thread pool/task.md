Create a new `CompletableFuture` running in a specified thread pool.

* **Why:** by default async tasks run in [`ForkJoinPool.commonPool()`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/ForkJoinPool.html#commonPool()) - a JVM-wide pool shared with e.g. parallel streams and sized for CPU-bound work (about one thread per core). Slow or blocking tasks there starve everyone else, so give them a dedicated pool.
* **What the tests check:** the supplier must run on a thread of the given executor (the test's pool names its threads `CF-Pool-N`).

<div class="hint">

Most methods of [`CompletableFuture`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/CompletableFuture.html) that end with `Async` have an overload accepting an `Executor`.

</div>
