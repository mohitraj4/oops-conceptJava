package projectPractise;
class Employee{
	private String name;
	private Integer id;
	private double salary;
	
	public Employee(String name, Integer id, double salary){
		
		this.name=name;
		this.id=id;
		this.salary=salary;
	}
	
	public String getname() {
		return name;
	}
	public void setname(String name) {
		this.name=name;
	}
	public Integer getid() {
		return id;
	}
	public void setid(Integer id) {
		this.id=id;
	}
	public double getsalary() {
		return salary;
	}
	public void setsalary(double salary) {
		this.salary=salary;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + ", salary=" + salary + "]";
	}
	
}

public class NewTest {
	public static void main(String[] args) {
		Employee e=new Employee("rahul",25,50000);
		System.out.println(e);
		
	}

}
