# Java Concurrency Workshop

A hands-on course on core Java concurrency, built for the
[IntelliJ EduTools plugin](https://plugins.jetbrains.com/plugin/10081-edutools).
Course content by [Tomasz Nurkiewicz](https://nurkiewicz.com). Each lesson is a
short explanation plus a coding task that is checked by tests.

## Where to start

1. **Install** JDK 21 or newer and IntelliJ IDEA (Community or Ultimate) with the
   **EduTools** plugin (called "Edu Tools" or "JetBrains Academy").
2. **Open this folder** as a project in IntelliJ (File → Open). Let Gradle import finish.
3. **Open the first task**: `Introduction/Welcome/Hello World/task.md`.
   It explains how the platform works and has a task you should make pass.
4. **Work through the sections in order** (see below). Read `task.md`, edit
   `src/Task*.java`, then click **Check** in the task panel (or run the tests in `test/`).

You can skip any task. Each task's tests live in its `test/` folder, so read them if
you want to know exactly what is checked.

> Concurrency tests are timing-dependent. A green result is a good sign, not a proof,
> and a correct solution can occasionally fail (just re-run).

## Course outline

Section → lesson → task, in course order. Each name matches a folder
(`<Section>/<Lesson>/<Task>/`). Tick the box (`[ ]` → `[x]`) when you finish a task.

- **1. Introduction**
  - 1.1 Welcome
    - [x] 1.1.1 Hello World
  - 1.2 Computer architecture
    - [x] 1.2.1 CPU basics
    - [x] 1.2.2 Terms and definitions
- **2. Threads**
  - 2.1 Creating
    - [x] 2.1.1 Creating plain threads
    - [x] 2.1.2 Start plain threads
    - [x] 2.1.3 Do not extend Thread
  - 2.2 Managing
    - [x] 2.2.1 Naming threads
    - [x] 2.2.2 Waiting for thread to complete
- **3. Thread pools**
  - 3.1 Creating
    - [ ] 3.1.1 Single thread pool
    - [ ] 3.1.2 Fixed thread pool
    - [ ] 3.1.3 Single thread exeutor with limited queue
    - [ ] 3.1.4 Fixed thread pool with limited queue
    - [ ] 3.1.5 Fixed thread pool with custom thread naming
  - 3.2 Tuning
    - [ ] 3.2.1 Handling rejection
  - 3.3 Scheduling
    - [ ] 3.3.1 Schedule task in the future
    - [ ] 3.3.2 Scheduling with fixed delay
    - [ ] 3.3.3 Scheduling with fixed interval
  - 3.4 Shutdown *(no tasks yet)*
- **4. Cancellation**
  - 4.1 Cancellation
    - [ ] 4.1.1 Handling interruption
    - [ ] 4.1.2 Stopping threads
    - [ ] 4.1.3 Cancelling tasks
- **5. CompletableFuture**
  - 5.1 Creating futures
    - [ ] 5.1.1 Creating in default pool
    - [ ] 5.1.2 Create in specified thread pool
    - [ ] 5.1.3 Complete on callback
  - 5.2 Transforming futures
    - [ ] 5.2.1 Transforming
    - [ ] 5.2.2 Chaining
    - [ ] 5.2.3 Timeouts
  - 5.3 Combining futures
    - [ ] 5.3.1 Wait for all
    - [ ] 5.3.2 Wait for first
- **6. Data structures**
  - 6.1 Queues
    - [ ] 6.1.1 Basic consumer
    - [ ] 6.1.2 Single consumer
    - [ ] 6.1.3 Ordered concurrency
  - 6.2 Maps
    - [ ] 6.2.1 Concurrent maps overview
    - [ ] 6.2.2 Atomic transformation
  - 6.3 Atomic classes
    - [ ] 6.3.1 Boolean flag
    - [ ] 6.3.2 Incrementing counter
    - [ ] 6.3.3 Changing the value
    - [ ] 6.3.4 Arbitrary references
- **7. Monitoring**
  - 7.1 Thread pools
    - [ ] 7.1.1 Queue size
    - [ ] 7.1.2 Task runtime
    - [ ] 7.1.3 Task waiting time
    - [ ] 7.1.4 Micrometer
- **8. Synchronization**
  - 8.1 Exclusive locks
    - [ ] 8.1.1 ReentrantLock
    - [ ] 8.1.2 Synchronized
  - 8.2 CountDownLatch
    - [ ] 8.2.1 Multiple threads waiting
    - [ ] 8.2.2 Wait for multiple threads to finish
  - 8.3 Semaphore
    - [ ] 8.3.1 No concurrent jobs
- **9. Java Memory Model**
  - 9.1 Java Memory Model
    - [ ] 9.1.1 Guarantees

## Project layout

```
<Section>/<Lesson>/<Task>/
    task.md          instructions (read this first)
    src/Task.java    the code you edit
    test/Tests.java  tests that verify your solution
    task-info.yaml   EduTools metadata (don't edit)
util/                shared test helpers (Sleeper, Events, ConcurrentAssertions, ...)
course-info.yaml     course definition and section order
settings.gradle      auto-registers every directory containing `src/` as a Gradle module
build.gradle         shared config: Java 21, JUnit 5, AssertJ, Guava, Mockito, Awaitility, Micrometer
```

Some tasks are overview-only and have a `src/Main.java` you run instead of a test.

## Running without the IDE

Each task is a Gradle module named after its path: `/` becomes `-` and spaces become `_`
(the build uses Gradle 9.4.1 via the wrapper, which needs JDK 17+; the project targets 21). For example:

```bash
export JAVA_HOME=/path/to/jdk-21
./gradlew projects                                   # list all task modules
./gradlew :Threads-Managing-Naming_threads:test      # run one task's tests
```

Use `./gradlew projects` to find the exact module name. Note that the starter
code is intentionally incomplete, so tests fail until you solve the task.

## Tips

- Do the tasks in order; later ones assume earlier concepts.
- Don't edit `test/` or the `*-info.yaml` files, as EduTools relies on them.
- If a task seems stuck, check the hint in `task.md` and read its test.
