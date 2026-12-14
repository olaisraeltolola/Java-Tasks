import java.util.Scanner;

public class LargestAndSecondLargest{
	public static void main(String... args){

		Scanner input = new Scanner(System.in);

		int largest = 0;
		int secondLargest = 0;

		for (int counter = 0; counter < 10; counter++){
			System.out.println("Please enter a number");
			int number = input.nextInt();

			if (largest < number){
				secondLargest = largest;
				largest = number;
			}

			else if (secondLargest < number && secondLargest < largest)
				secondLargest = number;
		}

		System.out.println("Largest = "+ largest);
		System.out.println("Second largest = "+ secondLargest);
	}
}