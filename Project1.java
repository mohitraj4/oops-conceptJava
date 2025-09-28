package projectPractise;

import java.util.Scanner;

class Rectangle{
	float length;
	float breadth;
	float  area;
	
	public void input() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Length of Rectangle");
		length=sc.nextFloat();
		System.out.println("Enter Breadth of Rectangle");
		breadth=sc.nextFloat();
	}
	public void compute() {
		area=length*breadth;
		
	}
	public void disp() {
		System.out.println("Area of Rectangle is "+area);
	}
}
class Square
{
	float length;
	float area;
	
	public void input(){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter length of Square");
		length=sc.nextFloat();
		
	}
	public void compute() {
		area=length*length;
	}
	public void disp() {
		System.out.println("Area of Square is "+area);
	}
	
}

class Circle
{
	float radius;
	final float pi=3.14f;
	float area;
	
	public void input() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter radius of Circle");
		radius=sc.nextFloat();
	}
	public void compute() {
		area=pi*radius*radius;
	}
	public void disp() {
		System.out.println("Area of Circle is "+area);
	}
	
	
}



public class Project1 {

	public static void main(String[] args) {
		Rectangle r=new Rectangle();
		r.input();
		r.compute();
		r.disp();
		
		Square s=new Square();
		s.input();
		s.compute();
		s.disp();
		
		Circle c=new Circle();
		c.input();
		c.compute();
		c.disp();

	}

}
