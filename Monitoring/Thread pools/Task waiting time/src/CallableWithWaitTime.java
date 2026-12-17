import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.Callable;

public class CallableWithWaitTime<T> implements Callable<T> {

    private final Instant created;
    private Callable<T> target;
    private Instant started;

    public CallableWithWaitTime(Callable<T> target) {
        this.created = Instant.now();
        this.target = target;
    }

    Duration getIdleTime() {
        return Duration.between(created, started);
    }

    @Override
    public T call() throws Exception {
        started = Instant.now();
        return target.call();
    }
}
