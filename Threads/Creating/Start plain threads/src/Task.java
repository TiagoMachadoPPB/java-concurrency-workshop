public abstract class Task {

	void startThread() {
		Thread thread  = new Thread(this::runThis);
		thread.start();
	}

	abstract void runThis();

}