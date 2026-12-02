You can use a semaphore to limit the number of concurrent tasks to *1*.
In other words `Semaphore` can be used as an exclusive lock.

A [`Semaphore`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/Semaphore.html) holds a number of *permits*: `acquire()` takes one (blocking while none are left), `release()` gives one back, and `tryAcquire()` returns `false` instead of blocking.
With *N* permits, at most *N* tasks run at once - handy for throttling, e.g. at most 10 concurrent calls to a slow service.

* **Pitfall:** unlike a lock, a semaphore has no owner. Any thread may call `release()`, and releasing more often than acquiring silently *adds* permits. Release in `finally`, and only if you actually acquired.
* **Fun fact:** many tests in this workshop use `new Semaphore(1)` with `tryAcquire()` to detect two jobs running at the same time.
