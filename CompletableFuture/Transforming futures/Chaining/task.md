When `loadFromDb()` completes, invoke `extract()` on its result.
Notice that the result should be an asynchronous `CompletableFuture` as well.
Keep in mind that when working with `CompletableFuture`, blocking operations should be used as a last resort only.

* **What the tests check:** the futures returned by `loadFromDb()` and `extract()` throw `UnsupportedOperationException` when you call `get()`, `join()` or `getNow()` on them - here blocking is not allowed at all. The future returned by `todo()` must complete with the extracted `BigDecimal`.
* **Pitfall:** `thenApply()` with a function that itself returns a `CompletableFuture` gives you a nested `CompletableFuture<CompletableFuture<BigDecimal>>` - like `map()` vs `flatMap()` on streams.

<div class="hint">

Use `CompletableFuture.thenCompose()`.

</div>