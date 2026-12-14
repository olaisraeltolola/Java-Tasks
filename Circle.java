import java.util.Scanner;
	public class Circle{
		public static void main(String[] args){
			Scanner input = new Scanner(System.in);
		
			System.out.println("Enter the radius");
			int radius = input.nextInt();

			double PI = Math.PI;
	
			int diameter = 2 * radius;
	
			double circumference = 2 * PI * radius;
			double area = PI * radius * radius;

			System.out.println("The diameter is " + diameter);
			System.out.println("The circumference is " + circumference);
			System.out.println("The area is " + area);
	}
}