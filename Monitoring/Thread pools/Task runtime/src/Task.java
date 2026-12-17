import java.util.concurrent.Callable;

public class Task {

	<T> CallableWithTaskRuntime<T> instrument(Callable<T> raw) {

		return new CallableWithTaskRuntime<>(raw);
	}

}