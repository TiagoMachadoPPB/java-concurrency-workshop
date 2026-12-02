Use `ReentrantLock` to only allow one thread in *critical section*.

`Task.java` shows the standard idiom: call `lock()`, then run the critical section in `try` and call `unlock()` in `finally`.

* **Reentrant** means the thread holding the lock may `lock()` it again (e.g. in a recursive call) - it must then `unlock()` the same number of times.
* **Beyond `synchronized`:** [`ReentrantLock`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/locks/ReentrantLock.html) offers `tryLock()` (optionally with a timeout), `lockInterruptibly()`, an optional fairness policy and multiple `Condition`s.
* **Pitfall:** a missed `unlock()` - e.g. when an exception is thrown - leaves the lock held forever and blocks every other thread. That's why `unlock()` always goes into `finally`.
* **Pitfall:** acquire the lock *before* `try`, not inside it. Otherwise, if acquiring fails (e.g. `lockInterruptibly()` gets interrupted), `finally` unlocks a lock you don't hold and throws `IllegalMonitorStateException`.
