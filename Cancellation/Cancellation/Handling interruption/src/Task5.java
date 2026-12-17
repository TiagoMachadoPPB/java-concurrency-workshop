import java.util.concurrent.Callable;

public class Task5 {

    Thread create(Callable<Void> task, Runnable onCancel) {
        return new CustomThread(task, onCancel);
    }

    public static class CustomThread extends Thread {
        private final Callable<Void> task;
        private final Runnable onCancel;

        public CustomThread(Callable<Void> task, Runnable onCancel) {
            this.task = task;
            this.onCancel = onCancel;
        }

        @Override
        public void run() {
            try {
                task.call();
            } catch (InterruptedException e) {
                onCancel.run();             // cancelled via interrupt()
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}