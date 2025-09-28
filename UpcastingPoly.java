package polymorphismconcept;
class Parents{
	public void cry() {
		System.out.println("parent is crying");
	}
}
class child1 extends Parents
{
	@Override
	public void cry() {
		System.out.println("parent is crying");
	}
	
	public void eat() {     //SPECIALISED METHOD
		System.out.println("child1 eats more");
	}
	
}
class child2 extends Parents
{
	@Override
	public void cry() {
		System.out.println("parent is crying");
	}
	
	public void eat() {    //SPECIALISED METHOD
		System.out.println("child2 eats less");
	}
}

public class UpcastingPoly {
	public static void main(String[] args) {
		Parents ref=new child1();
		ref.cry();
		((child1) ref).eat(); //DOWNCASTING becoz Parents behaviour convert into child types
		
		Parents p2=new child2();
		p2.cry();
		((child2) p2).eat();
		
		
	}

}
