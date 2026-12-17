import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Task {

    ExecutorService create() {
        return new ThreadPoolExecutor(
                1,
                1,
                30, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(5),
                (r, executor) -> {
                    throw new SystemOverflowException();
                });
    }
}