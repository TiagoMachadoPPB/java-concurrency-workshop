public class Task {
    void waitFor(Thread thread) throws InterruptedException {
        thread.join();
    }
}