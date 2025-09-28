package projectPractise;

import java.util.Scanner;

abstract class Shapes{
	float area;
	abstract public void input();
	abstract public void implement();
	public void disp() {
		System.out.println("The Area is"+ area);	
	}	 
}
class Rectanglee extends Shapes
{
	float length;
	float breadth;
	public void input() {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Length of Rectangle");
		length=s.nextFloat();
		System.out.println("Enter breadth of Rectangle");
		breadth=s.nextFloat();
		}
	public void implement() {
		area=length*breadth;
	
	}
}
class Circles extends Shapes
{
		float radius;
		final float pi=1.34f;
		public void input() {
			Scanner s=new Scanner(System.in);
			System.out.println("Enter radius of Circles");
			radius=s.nextFloat();
		}
		public void implement() {
			area=pi*radius*radius;
		}
}
class Squaree extends Shapes
{
	float length;
	public void input() {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter length of Square");
		length=s.nextFloat();
		
	}
	public void implement() {
		area=length*length;
	}
}
class Geometry{
	public void permit(Shapes s) {
		s.input();
		s.implement();
		s.disp();
	}
	
}

public class Projectssss2 {
	public static void main(String[] args) {
		Rectanglee r=new Rectanglee();
		Circles c=new Circles();
		Squaree s=new Squaree();
		Geometry gi=new Geometry();
		gi.permit(r);
		gi.permit(c);
		gi.permit(s);
		
		
	}

}




