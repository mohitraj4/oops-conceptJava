package projectPractise;
class Employee1{
	
	private String Empname;
	private int Id;
	private String Address;
	public String getEmpname() {
		return Empname;
	}
	public void setEmpname(String empname) {
		Empname = empname;
	}
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	
	
}
class Account extends Employee1
{
	private int AccNo;
	private String AccName;
	private String AccType;
	public int getAccNo() {
		return AccNo;
	}
	public void setAccNo(int accNo) {
		AccNo = accNo;
	}
	public String getAccName() {
		return AccName;
	}
	public void setAccName(String accName) {
		AccName = accName;
	}
	public String getAccType() {
		return AccType;
	}
	public void setAccType(String accType) {
		AccType = accType;
	}
	
	
	
}

public class NewCase {
	public static void main(String[] args) {
		Account a=new Account();
		a.setEmpname("rakesh");
		a.setId(25);
		a.setAddress("Mumbai");
		System.out.println("EmpName::"+" "+a.getEmpname());
		System.out.println("Empid:: "+a.getId());
		System.out.println(a.getAddress());
		System.out.println("===============================");
		a.setAccName("SBI");
		a.setAccNo(55555555);
		a.setAccType("Saving");
		System.out.println("AccName::"+" "+a.getAccName());
		System.out.println(a.getAccNo());
		System.out.println(a.getAccType());
	}
	

}
