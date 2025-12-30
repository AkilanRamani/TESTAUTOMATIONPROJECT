package JDBCAutomation;

public class Programmer  extends Employee {
	int bonus=10000; 

	public void display() {
		
		System.out.println("Test");
	}
	
	public static void main(String[] args) {
		
		 Programmer p=new Programmer();  
		   System.out.println("Programmer salary is:"+p.salary);  
		   System.out.println("Bonus of Programmer is:"+p.bonus); 
		  
		   

	}

}
