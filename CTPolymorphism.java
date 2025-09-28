package polymorphismconcept;
class Sample{
	 void add() {
		int a=20,b=30,c;
		c=a+b;
		System.out.println(c);
	}   
	 // COMPILE TIME POLYMORPHISM DONE WITH THE HELP OF METHOD OVERLOADING
	 
	void add(int x,int y) {
		int c;
		c=x+y;
		System.out.println(c);
		
	}
	void add(double a,int d) {
		double f=a+d;
		System.out.println(f);
	}
}

public class CTPolymorphism {
	public static void main(String[] args) {
		Sample s=new Sample();
		s.add();s.add(25, 30);s.add(20.55, 90);
		
		}

}
