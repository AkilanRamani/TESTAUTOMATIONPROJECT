package javascriptexecutordemo;

public class Employee {
	
	 private String id;
	    private String name;
	    private String deptName;
	    private double salary;
	 
	    // Member functions
	    public String getId() { return id; }
	    public void setId(String id) { this.id = id; }
	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }
	    public String getDeptName() { return deptName; }
	    public void setDeptName(String deptName)
	    {
	        this.deptName = deptName;
	    }
	    public double getSalary() { return salary; }
	    public void setSalary(double salary)
	    {
	        this.salary = salary;
	    }
		@Override
		public String toString() {
			return "Employee [id=" + id + ", name=" + name + ", deptName=" + deptName + ", salary=" + salary + "]";
		}

}
