# CPU

* Runs code.
* Can have multiple cores.
* CPU has many layers of caches. 

## Why it matters for concurrency

* Threads run truly in parallel only up to the number of cores - see [`Runtime.availableProcessors()`](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/lang/Runtime.html#availableProcessors()).
* Cores keep data in registers, store buffers and caches, and both the compiler and the CPU reorder instructions.
  Without synchronization, a value written by one thread may become visible to another thread late - or never (see the *Java Memory Model* section).
* **Pitfall:** more threads than cores won't speed up CPU-bound work, they only add context switching.
  Threads blocked on I/O are different - a waiting thread doesn't occupy a core.
