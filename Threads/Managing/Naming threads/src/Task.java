public abstract class Task {

	Thread createThread() {
		Thread thread  = new Thread(this::runThis);
        thread.setName("Course");
		return thread;
	}

	abstract void runThis();

}