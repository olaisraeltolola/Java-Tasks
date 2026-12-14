public class Timetable{
	public static void main(String[] args){

		System.out.printf("%-10s %-10s %-10s \n", "Number", "Square", "Cube");	
	
		for (int counter = 0; counter <= 10; counter++){
			System.out.printf("%-10d %-10d %-10d%n", counter, (counter * counter), (counter * counter * counter));
		}
	}
}