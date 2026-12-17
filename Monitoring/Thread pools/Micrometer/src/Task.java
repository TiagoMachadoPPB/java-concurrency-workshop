import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.binder.jvm.ExecutorServiceMetrics;

import java.util.concurrent.ExecutorService;

public class Task {

    ExecutorService addMetrics(MeterRegistry meterRegistry, ExecutorService executor) {
        ExecutorServiceMetrics.monitor(meterRegistry, executor, "myExecutor");
		return executor;
    }

}