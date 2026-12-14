import java.util.Scanner;
public class CinemaSeatingChartArray{

	public static void main(String[] args){

		Scanner input = new Scanner(System.in);

		String response = "yes";

		while(response.equalsIgnoreCase("yes")){


			System.out.println("Enter a row number: ");
			int rowNumber = input.nextInt();

			System.out.println("Enter a seat number: ");
			int seatNumber = input.nextInt();


			String positionsMenu = """


Choose to see the available seats:
1. Row available seats
2. Column available seats
""";

			System.out.println(positionsMenu);
			String positionChoice = input.next();

			switch (positionChoice){
				case "1" -> {
					CinemaSeatingChartArrayFunctions.getSeatRowPosition(rowNumber, seatNumber);

					CinemaSeatingChartArrayFunctions.displayRowSeatingArrangement(rowNumber, seatNumber);
				}

				case "2" -> {
					CinemaSeatingChartArrayFunctions.getSeatColumnPosition(rowNumber, seatNumber);

					CinemaSeatingChartArrayFunctions.displayColumnSeatingArrangement(rowNumber, seatNumber);
				}

			}

			

			System.out.println("Would you like to reserve another seat? (yes or no)");
			response = input.next();

		}
	}
}