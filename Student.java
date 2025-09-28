package projectPractise;

public class Student {
	
	//Instance Variable
	private String sname;
	private Integer sid;
	private double smarks;
	
	//Constructor to set a value
	public Student(String sname, Integer sid, double smarks){
		super();
		this.sname=sname;
		this.sid=sid;
		this.smarks=smarks;
		
	}
	//getter nd Setter to set the values
	public String getsname() {
		return sname;
	}
	public void setsname(String name) {
		this.sname=name;
	}
	public Integer getsid() {
		return sid;
	}
	public void setsid(Integer id) {
		this.sid=id;
	}
	public double getsmarks() {
		return smarks;
	}
	public void setsmarks(double marks) {
		this.smarks=marks;
	}
	@Override
	public String toString() {
		return "Student [sname=" + sname + ", sid=" + sid + ", smarks=" + smarks + "]";
	}
	
	
	
	
    }
public class Student{
	public static void main(String[] args) {
		
	
	Student student=new Student("Raj",12,65.20);
	System.out.println(student);
}
 }

