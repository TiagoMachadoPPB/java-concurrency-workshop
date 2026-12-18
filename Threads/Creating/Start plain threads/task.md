Create a thread that runs `runThis()` method.
Start that thread immediately.

* **What the tests check:** `runThis()` must run on a *new* thread with a default name (`Thread-0`, `Thread-1`, ...), not on the test's own thread.
* **Pitfall:** calling `run()` instead of [`start()`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/lang/Thread.html#start()) executes the code synchronously in the current thread - no new thread is created.
  The test notices this through the thread name.
