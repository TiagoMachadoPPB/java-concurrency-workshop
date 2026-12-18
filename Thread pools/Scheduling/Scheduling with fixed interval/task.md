Schedule a task to run with 3 seconds delay.
This means that the second execution of the task happens exactly 3 seconds after the **beginning** of the first execution.
If the task takes more than 3 seconds to run, the next execution starts late - executions of the same periodic task never overlap.

The initial delay should be 3 seconds as well.

* **What the tests check:** the task runs within 5 seconds and afterwards is still waiting in the executor's queue (it's recurring).
* **Pitfall:** if one execution throws an exception, the task is never run again - and nothing is logged. Catch exceptions inside periodic tasks.

<div class="hint">

Compare the periodic methods of [`ScheduledExecutorService`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/ScheduledExecutorService.html) - their Javadoc also explains what happens when an execution runs late.

</div>
