package jsondataparser;

public class ThreadFunctions {

	public static void main(String[] args) {
		Thread currentThread = Thread.currentThread();
		
		System.out.println(currentThread) ;     
        System.out.println("Current Thread Name: " + currentThread.getName());
        System.out.println("Current Thread ID: " + currentThread.getId());
        System.out.println("Current Thread Priority: " + currentThread.getPriority());
        System.out.println("Current Thread State: " + currentThread.getState());
        System.out.println("Current Thread Group: " + currentThread.getThreadGroup().getName());


	}

}
