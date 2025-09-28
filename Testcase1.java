package projectPractise;
class Branch{
	
	//DEPENDANT OBJECT
	String bname;
	String bid;
	
	public String getbname() {
		return bname;
	}
	public void setbname(String branch) {
		this.bname=branch;
	}
	public String getbid() {
		return bid;
	}
	public void setbid(String id) {
		this.bid=id;
	}
}
class Students extends Branch
{
	private  String sname;
	private int sid;
	private String address;
	
	//HAS-A VARIABLE
	Branch branch;

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Branch getBranch() {
		return branch;
	}

	public void setBranch(Branch branch) {
		this.branch = branch;
	}
	
	
	
	
}

public class Testcase1 {
	public static void main(String[] args) {
		
		Branch branch=new Branch();
		branch.setbname("Oxford");
		branch.setbid("London100");
		
		System.out.println("Student Information Are---------------------");
		Students s1=new Students();
		s1.setSname("Kishan");
		s1.setSid(10);
		s1.setAddress("Gurgaon");
		s1.setBranch(branch);
		
		Students s2=new Students();
		s2.setSname("Arya");
		s2.setSid(12);
		s2.setAddress("Delhi");
		s2.setBranch(branch);
		
		Students s3=new Students();
		s3.setSname("Ayush");
		s3.setSid(13);
		s3.setAddress("Bangalore");
		s3.setBranch(branch);
		
		
		
		System.out.println("Studentname :: "+""+ s1.getSname());
		System.out.println("StudentId :: "+""+ s1.getSid());
		System.out.println("StudentAddrs :: "+""+s1.getAddress());
		System.out.println("StudentBranch :: "+""+s1.getBranch().getbid());
		System.out.println("=======================================");
		
		
		System.out.println("Studentname :: "+""+ s2.getSname());
		System.out.println("StudentId :: "+""+ s2.getSid());
		System.out.println("StudentAddrs :: "+""+s2.getAddress());
		System.out.println("StudentBranch :: "+""+s2.getBranch().getbid());
		System.out.println("=======================================");
		
		System.out.println("Studentname :: "+""+ s3.getSname());
		System.out.println("StudentId :: "+""+ s3.getSid());
		System.out.println("StudentAddrs :: "+""+s3.getAddress());
		System.out.println("StudentBranch :: "+""+s3.getBranch().getbid());
		
	}

}
