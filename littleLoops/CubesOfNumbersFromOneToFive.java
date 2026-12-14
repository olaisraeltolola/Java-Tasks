package littleLoops;
public class CubesOfNumbersFromOneToFive{
	public static void main(String[] args){
		int cubeOfNumbers = 1;

		for (int counter = 1; counter <= 5; counter++){
			cubeOfNumbers = counter * counter * counter;
			System.out.println(cubeOfNumbers);
		}
	}
}