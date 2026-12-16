package CinemaSeatingChart;

import java.util.Scanner;
public class CinemaSeatingChartArray{

	public static void main(String[] args){

		Scanner input = new Scanner(System.in);
		boolean exit = true;
		
		while (exit) {
			String menu = """
Choose an option:
1. Check seat availability
2. Select a seat
3. Check Seat Status
4. Cancel Reservation
5. Exit

""";
			System.out.println(menu);
			String choice = input.next();
			
			switch (choice) {
				case "2" -> {
					String response = "yes";
					while (response.equalsIgnoreCase("yes")) {
						
						System.out.println("Enter a row number: ");
						int rowNumber = input.nextInt();
						
						System.out.println("Enter a seat number: ");
						int seatNumber = input.nextInt();
						
						while (!CinemaSeatingChartArrayFunctions.validateRow(rowNumber) || !CinemaSeatingChartArrayFunctions.validateColumn(seatNumber)){
							System.out.println("Please enter a valid number");
							
							System.out.println("Enter a row number: ");
							rowNumber = input.nextInt();
							
							System.out.println("Enter a seat number: ");
							seatNumber = input.nextInt();
						}
						
						while (!CinemaSeatingChartArrayFunctions.isSeatRowEmpty(rowNumber -1 , seatNumber - 1)) {
							System.out.println("Sorry, this seat is taken");
							
							System.out.println("Enter a row number: ");
							rowNumber = input.nextInt();
							
							System.out.println("Enter a seat number: ");
							seatNumber = input.nextInt();
						}
						
						CinemaSeatingChartArrayFunctions.getSeatRowPosition(rowNumber, seatNumber);
						CinemaSeatingChartArrayFunctions.getSeatColumnPosition(rowNumber, seatNumber);
						
						String positionsMenu = """
								
								
								Choose to see the available seats:
								1. Row available seats
								2. Column available seats
								""";
						
						System.out.println(positionsMenu);
						String positionChoice = input.next();
						
						switch (positionChoice) {
							case "1" -> {
								CinemaSeatingChartArrayFunctions.displayRowSeatingArrangement();
							}
							
							case "2" -> {
								CinemaSeatingChartArrayFunctions.displayColumnSeatingArrangement();
							}
							
                            default -> {
								System.out.println("Please input a valid option");
							}
							
						}
						
						
						System.out.println("Would you like to reserve another seat? (yes or no)");
						response = input.next();
						
					}
				}
				
				case "1" -> {
					String seatAvailability = """
1. Check a specific row
2. Check a specific column
Choose an option:
""";
					System.out.println(seatAvailability);
					String optionChoice = input.next();
					
					switch (optionChoice){
						case "1" -> {
							System.out.println("Enter row number:");
							int rowNumber = input.nextInt();
							
							while (!CinemaSeatingChartArrayFunctions.validateRow(rowNumber)){
								System.out.println("Please enter a valid row");
								
								System.out.println("Enter row number:");
								rowNumber = input.nextInt();
							}
							CinemaSeatingChartArrayFunctions.checkRow(rowNumber);
						}
						
						case "2" -> {
							System.out.println("Enter column number:");
							int columnNumber = input.nextInt();
							
							while (!CinemaSeatingChartArrayFunctions.validateColumn(columnNumber)) {
								System.out.println("Please enter a valid column");
								
								System.out.println("Enter column number:");
								columnNumber = input.nextInt();
							}
							CinemaSeatingChartArrayFunctions.checkColumn(columnNumber);
						}
						
                        default -> {
							System.out.println("Please enter a valid option");
						}
					}
					
				}
				
				case "3" -> {
					CinemaSeatingChartArrayFunctions.checkSeatStatus();
				}
				
				case "4" ->{
					System.out.println("Enter a row number: ");
					int rowNumber = input.nextInt();
					
					System.out.println("Enter a seat number: ");
					int seatNumber = input.nextInt();
					
					CinemaSeatingChartArrayFunctions.cancelReservation(rowNumber, seatNumber);
					
					CinemaSeatingChartArrayFunctions.displayRowSeatingArrangement();
					
				}
				
				case "5" -> {
					exit = false;
				}
				
				default -> {
					System.out.println("Please input a valid option");
				}
			}
		}
	}
}