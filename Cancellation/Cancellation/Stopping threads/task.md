Call `interrupt()` on a `Thread` to stop it gracefully.

There used to be a method `Thread.stop()` but it's no longer recommended:
it kills the thread at an arbitrary point, unlocking all its monitors and possibly leaving shared objects half-updated ([why `stop()` is deprecated](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/lang/doc-files/threadPrimitiveDeprecation.html)).

* **Interruption is cooperative:** `interrupt()` doesn't stop anything by itself. It sets the thread's *interrupted* flag and wakes it up from blocking calls such as `sleep()` or `join()` with an `InterruptedException`. A thread that never checks the flag just keeps running - the other tasks in this lesson show how to react.
* **What the tests check:** the test passes a mock `Thread` and only verifies that `interrupt()` was called on it.
