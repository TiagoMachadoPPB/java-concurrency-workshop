# Monitoring queue size

`ExecutorService` has two parts:

* a pool of worker threads
* a queue of tasks in front of the pool

In a healthy system, tasks should not be queued extensively.
A growing queue means tasks arrive faster than workers can finish them: latency grows long before anything fails - and with an unbounded queue, memory usage grows too.

* **How:** the `ExecutorService` interface hides its queue, but [`ThreadPoolExecutor`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/ThreadPoolExecutor.html) exposes `getQueue().size()`, `getActiveCount()`, `getPoolSize()` and `getCompletedTaskCount()`.
  Keep a `ThreadPoolExecutor` reference (e.g. create the pool with its constructor) to read them, typically from a periodic monitoring job.
* **Pitfall:** these numbers are approximate snapshots, outdated as soon as you read them - fine for monitoring and alerting, not for making decisions in your code.
