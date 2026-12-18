Instrument existing `ExecutorService` using `io.micrometer.core.instrument.binder.jvm.ExecutorServiceMetrics`.

**What the tests check:** after `addMetrics()`, the given `MeterRegistry` (an in-memory `SimpleMeterRegistry` in the test) must contain the meters `executor.queued`, `executor.active` and `executor.pool.size`.

# Testing Graphite with Docker

As a bonus you can try to run this container and configure Graphite integration.
Once done, you should see graph of `ExecutorService` metrics.

```bash
docker run -d \
 --name graphite\
 -p 80:80\
 -p 81:81\
 -p 2003-2004:2003-2004\
 -p 2023-2024:2023-2024\
 -p 8125:8125/udp\
 -p 8126:8126\
 hopsoft/graphite-statsd
 ```

Then remove `@Disabled` from the `graphite()` test in `Tests.java` and run it: it reports to Graphite on `localhost:2004` every 2 seconds while keeping the pool busy (stop it manually).
The Graphite web UI is on port 80 of the container (`http://localhost`).
