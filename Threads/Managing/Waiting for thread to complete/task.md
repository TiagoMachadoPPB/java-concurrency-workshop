Wait until given running `thread` instance completes execution.
Use `Thread.join()`.

* **What the tests check:** the test starts a thread that sleeps for 1 second. By the time your `waitFor()` returns, that thread must have finished.
* **Pitfall:** don't swallow `InterruptedException` - `waitFor()` already declares it, so let it propagate to the caller.

Can a running thread return some computed value?

<div class="hint">

Not directly - `run()` returns `void`. The thread can store its result in a shared field that you read after `join()`, which [guarantees](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/package-summary.html#MemoryVisibility) you see everything the thread wrote. `Callable` and `Future` (see *Thread pools*) make this much simpler.

</div>
