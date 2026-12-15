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

Sections are listed in the order given in `course-info.yaml`:

| # | Section | Lessons |
|---|---------|---------|
| 1 | `Introduction` | Welcome, Computer architecture |
| 2 | `Threads` | Creating, Managing |
| 3 | `Thread pools` | Creating, Tuning, Scheduling, Shutdown |
| 4 | `Cancellation` | Cancellation |
| 5 | `CompletableFuture` | Creating, Transforming, Combining futures |
| 6 | `Data structures` | Queues, Maps, Atomic classes |
| 7 | `Monitoring` | Thread pools |
| 8 | `Synchronization` | Exclusive locks, CountDownLatch, Semaphore |
| 9 | `Java Memory Model` | Java Memory Model |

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
