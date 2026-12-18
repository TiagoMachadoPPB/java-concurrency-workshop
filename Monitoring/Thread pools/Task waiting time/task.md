Instrumenting a `Callable` to figure out how much time it spent in the queue is quite common.
Ideally, the task shouldn't spend much time there and be executed immediately.
If you consistently see tasks queueing up, consider tuning your system.

# Task

Implement a `Callable` that wraps the original `Callable` and returns the time spent in the queue.
Most of the work is already done in `CallableWithWaitTime` class.
We use [Decorator pattern](https://en.wikipedia.org/wiki/Decorator_pattern) here.

* **What the tests check:** the test wraps a no-op `Callable`, waits 500 ms, then invokes `call()` and expects `getIdleTime()` to be at least 500 ms.
* **Pitfall:** in a real pool `call()` runs on a worker thread, while `getIdleTime()` is usually read from another one. Read it only after something that [guarantees visibility](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/package-summary.html#MemoryVisibility), such as `Future.get()`.

<div class="hint">

If `call()` fails with a `NullPointerException`, check what the constructor of `CallableWithWaitTime` actually stores.

</div>
