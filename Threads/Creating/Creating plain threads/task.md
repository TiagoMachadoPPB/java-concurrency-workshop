Create a thread that runs `runThis()` method.
Do not start this thread.

* **What the tests check:** `runThis()` must not have run yet when your method returns. The test then starts the thread and expects `runThis()` to run on it, with the default thread name (`Thread-0`, `Thread-1`, ...).
* **Pitfall:** don't call `start()` yourself - a thread can be started only once, so the test's own `start()` would throw `IllegalThreadStateException`.

<div class="hint">
You can either extend `Thread` class and override `run()` method, or create a new class that extends `Thread` and implements `runThis()` method. 
Pass `runThis()` method to the thread's constructor.
</div>
