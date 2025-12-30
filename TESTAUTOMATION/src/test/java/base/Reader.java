package base;

public class Reader {
	
	 protected Object lock;
	 
	 protected Reader(Object lock) {
	        if (lock == null) {
	            throw new NullPointerException();
	        }
	        this.lock = lock; // this.lock = "akilan";
	    }
	

}
