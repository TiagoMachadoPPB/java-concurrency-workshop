Create a `CompletableFuture` that completes when `onMessage` callback is invoked.
Notice that in this exercise `CompletableFuture` is not tied to any particular thread.

* **About `MessageListener`:** it's a subscription API - `onMessage(...)` registers a `Consumer<String>` that the message source calls later, whenever a message arrives (possibly from another thread).
* **What the tests check:** `create()` must register a callback and return at once, with a future that isn't completed yet. When the test then delivers `"Hello!"` through that callback, the future must hold `"Hello!"` immediately (checked with `getNow()`, no waiting).

<div class="hint">
  Simply create `CompletableFuture` using a default constructor.
</div>

<div class="hint">

A future created this way is completed manually - browse the [`CompletableFuture`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/CompletableFuture.html) Javadoc to see how.

</div>
