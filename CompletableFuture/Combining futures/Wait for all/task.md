"Wait" for both `date` and `time` futures, without blocking.
Create a `CompletableFuture<LocalDateTime>` that combines the results of both.

It's tempting to do this:

```java
return CompletableFuture.completedFuture
        (date.join().atTime(time.join()));
```
But it's completely broken: `join()` blocks the calling thread until each future completes, so `combine()` returns only after all the work is done - or never, if a future never completes.
Your method should return immediately, with a future that completes once both inputs have completed.

* **What the tests check:** combining two completed futures gives `2022-01-01T15:10`. A second test passes two futures that *never* complete and expects `combine()` to return within 1 second.
  Note that `join()` ignores interrupts, so a blocking solution makes the check hang rather than fail.

<div class="hint">

* Use `CompletableFuture.thenCombine` OR:

* Use `CompletableFuture.allOf()`.
* You will also need `CompletableFuture.join()` but here you are guaranteed it won't block.

</div>