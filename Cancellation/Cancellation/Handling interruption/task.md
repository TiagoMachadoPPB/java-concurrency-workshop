Return an un-started `Thread` that runs `task`.
However, when `task.call()` throws `InterruptedException`, catch it and call `onCancel` callback.

* **What the tests check:** the test starts your thread, waits until `task` is running (it then blocks in `Semaphore.acquire()`), interrupts the thread and expects `onCancel` to have run.
* **Key API:** [`Thread.interrupt()`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/lang/Thread.html#interrupt()) makes blocking calls such as `sleep()`, `join()` or `acquire()` throw `InterruptedException`. When that happens, the thread's interrupted flag is cleared.
* **Pitfall:** never swallow `InterruptedException` silently. If you can't handle it, restore the flag with `Thread.currentThread().interrupt()` so code further up can still notice it.
* **Pitfall:** `Callable.call()` declares `throws Exception`, but `Runnable.run()` can't throw checked exceptions - decide what to do with the other ones too.
