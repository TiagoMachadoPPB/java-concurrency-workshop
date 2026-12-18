Schedule given task to run 3 seconds in the future.
The task is not recurring, i.e. should run only once.

* **What the tests check:** right after your method returns, the executor's queue holds exactly one waiting task. The task must run within 5 seconds, after which the queue is empty (it won't run again).
* **Pitfall:** don't `sleep()` in your method - it would block the caller. Scheduling returns immediately and the executor's thread runs the task later.

<div class="hint">

Browse the methods of [`ScheduledExecutorService`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/ScheduledExecutorService.html) - some run a task once, others periodically.

</div>
