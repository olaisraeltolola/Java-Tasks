import java.util.Scanner;
public class AirlineReservationArray{

	public static void main(String[] args){

		Scanner input = new Scanner(System.in);
		boolean exit = true;
		
		while(exit){
			String menu = """
					Choose an option:
					1. Reserve a seat
					2. Check Seat Availability
					3. Display Available Seats
					4. Check Seat Status
					5. Cancel Reservation
					6. Display Availability By Row
					7. Reserve seat by name
					8. Exit
					""";
			
			System.out.println(menu);
			String choice = input.next();
			
			switch (choice) {
				case "1" -> {
					System.out.println("Welcome to the Airline Reservation System");
					System.out.println("	AIRCRAFT FRONT");
					System.out.println();
					
					AirlineReservationArrayFunctions.displayAirfrontArray();
					
					String response = "yes";
					
					while (response.equalsIgnoreCase("yes")) {
						System.out.println("Enter a row number:");
						int rowNumber = input.nextInt();
						
						System.out.println("Enter a seat letter:");
						char seatLetter = input.next().charAt(0);
						
						while (!AirlineReservationArrayFunctions.validateRow(rowNumber) || !AirlineReservationArrayFunctions.validateColumn(seatLetter)){
							System.out.println("Please enter a valid seat position");
							
							System.out.println("Enter a row number: ");
							rowNumber = input.nextInt();
							
							System.out.println("Enter a seat letter: ");
							seatLetter = input.next().charAt(0);
						}
						
						while (!AirlineReservationArrayFunctions.isSeatRowEmpty(rowNumber - 1 , seatLetter)) {
							System.out.println("Sorry, seat " + rowNumber + seatLetter + " is already reserved");
							
							System.out.println("Enter a row number: ");
							rowNumber = input.nextInt();
							
							System.out.println("Enter a seat number: ");
							seatLetter = input.next().charAt(0);
						}
						
						System.out.println();
						System.out.println("Seat " + rowNumber + seatLetter + " has been reserved");
						System.out.println();
						
						AirlineReservationArrayFunctions.setSeatingPosition(rowNumber, seatLetter);
						AirlineReservationArrayFunctions.displayAirfrontArray();
						
						System.out.println("Would you like to reserve another seat? (yes or no)");
						response = input.next();
					}
				}
				
				case "2" -> {
					String seatAvailability = """
							1. Check a specific row
							2. Check a specific column
							Choose an option:
							""";
					System.out.println(seatAvailability);
					String optionChoice = input.next();
					
					switch (optionChoice) {
						case "1" -> {
							System.out.println("Enter row number:");
							int rowNumber = input.nextInt();
							
							while (!AirlineReservationArrayFunctions.validateRow(rowNumber)) {
								System.out.println("Please enter a valid row");
								
								System.out.println("Enter row number:");
								rowNumber = input.nextInt();
							}
							AirlineReservationArrayFunctions.checkRow(rowNumber);
						}
						
						case "2" -> {
							System.out.println("Enter seat letter:");
							char seatLetter = input.next().charAt(0);
							
							while (!AirlineReservationArrayFunctions.validateColumn(seatLetter)) {
								System.out.println("Please enter a valid column");
								
								System.out.println("Enter seat letter:");
								seatLetter = input.next().charAt(0);
							}
							AirlineReservationArrayFunctions.checkColumn(seatLetter);
						}
						
						default -> {
							System.out.println("Please enter a valid option");
						}
					}
				}
				case "3" -> {
					String availableSeats = AirlineReservationArrayFunctions.checkAvailableSeats();
					System.out.println("Available seats: " + availableSeats);
				}
				
				case "4" -> {
					AirlineReservationArrayFunctions.checkSeatStatus();
				}
				
				case "5" -> {
					System.out.println("Enter a row number: ");
					int rowNumber = input.nextInt();
					
					System.out.println("Enter a seat letter: ");
					char seatLetter = input.next().charAt(0);
					
					AirlineReservationArrayFunctions.cancelReservation(rowNumber, seatLetter);
					
					AirlineReservationArrayFunctions.displayAirfrontArray();
					System.out.println();
					System.out.println("Reservation for seat " + rowNumber + seatLetter + " has been cancelled");
				}
				
				case "6" -> {
					AirlineReservationArrayFunctions.displayRowAvailability();
				}
				
				case "7" -> {
					AirlineReservationArrayFunctions.makeReservationByName();
				}
				
				case "8" -> {
					exit = false;
				}
				
                default -> {
					System.out.println("Please choose a valid option");
				}
			}
		}
	}
}
