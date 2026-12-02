You can use `CountDownLatch` to wait for multiple tasks to finish.
This way you can be sure all jobs completed before you begin.

* **Try it:** run `main()` in `Task.java`. `waitForAll` starts at 3 and each task counts it down when done, so `main` logs `All done` only after all three `I'm done` lines.
* **Pitfall:** call `countDown()` in a `finally` block. If a task fails before counting down (like the `InterruptedException` branch in the demo), the count never reaches zero and `await()` blocks forever.
* **Pitfall:** in real code prefer [`await(timeout, unit)`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/CountDownLatch.html#await(long,java.util.concurrent.TimeUnit)) - it returns `false` instead of hanging when something goes wrong.
* Alternatives: `Thread.join()` for plain threads, `ExecutorService.invokeAll()` or `CompletableFuture.allOf()` for tasks.
