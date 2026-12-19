package cinemaSeatingChart;

public class CinemaSeatingChartArrayFunctions{

	private static char[][] cinemaRowArray = {
		{'O','O','O','O','O'},
		{'O','O','O','O','O'},
		{'O','O','O','O','O'},
		{'O','O','O','O','O'},
	};

	private static char[][] cinemaColumnArray = {
		{'O','O','O','O'},
		{'O','O','O','O'},
		{'O','O','O','O'},
		{'O','O','O','O'},
		{'O','O','O','O'},
	};


	public static void displayRowSeatingArrangement(){
		for (int arrayRow = 0; arrayRow < 4; arrayRow++){
			System.out.print("Row "+ (arrayRow + 1) + ": ");

			for (int arrayColumn = 0; arrayColumn < 5; arrayColumn++){
				System.out.print(cinemaRowArray[arrayRow][arrayColumn] + " ");
			}
			System.out.print(" - " + getFreeRowSeats(arrayRow) + " available");

			System.out.println();
		}
	}
	
	public static void displayColumnSeatingArrangement(){
		for (int arrayRow = 0; arrayRow < 5; arrayRow++){
			System.out.print("Column "+ (arrayRow + 1) + ": ");

			for (int arrayColumn = 0; arrayColumn < 4; arrayColumn++){
				System.out.print(cinemaColumnArray[arrayRow][arrayColumn] + " ");

			}
			System.out.print(" - " + getFreeColumnSeats(arrayRow) + " available");

			System.out.println();
		}
	}
	
	public static void getSeatRowPosition(int rowNumber, int seatNumber) {
		cinemaRowArray[rowNumber - 1][seatNumber - 1] = 'X';
	}


	public static void getSeatColumnPosition(int rowNumber, int seatNumber){
		cinemaColumnArray[seatNumber - 1][rowNumber - 1] = 'X';
	}

	public static boolean isSeatRowEmpty(int rowNumber, int seatNumber){
		return cinemaRowArray[rowNumber][seatNumber] == 'O';
	}

	public static boolean isSeatColumnEmpty(int rowNumber, int seatNumber){
		return cinemaColumnArray[rowNumber][seatNumber] == 'O';
	}
	
	public static int getFreeRowSeats(int rowNumber){
		int freeSeats = 0;
		for (int arrayColumn = 0; arrayColumn < 5; arrayColumn++) {
			if (isSeatRowEmpty(rowNumber, arrayColumn)) {
				freeSeats++;
			}
		}
		return freeSeats;
	}
	
	public static int getFreeColumnSeats(int columnNumber){
		int freeSeats = 0;
		for (int arrayRow = 0; arrayRow < 4; arrayRow++) {
			if (isSeatColumnEmpty(columnNumber, arrayRow)) {
				freeSeats++;
			}
		}
		return freeSeats;
	}
	
	public static void checkRow(int rowNumber){
		System.out.print("Seats in row " + rowNumber + ": ");
			
		for (int arrayColumn = 0; arrayColumn < 5; arrayColumn++) {
			System.out.print(cinemaRowArray[rowNumber - 1][arrayColumn] + " ");
		}
		System.out.println();
		
		System.out.println("Available seats: " + getFreeRowSeats(rowNumber - 1));
	}
	
	public static void checkColumn(int columnNumber){
		System.out.print("Seats in column " + columnNumber + ": ");
			
		for (int arrayRow = 0; arrayRow < 4; arrayRow++) {
			System.out.print(cinemaRowArray[arrayRow][columnNumber - 1] + " ");
		}
		System.out.println();
		System.out.println();
		
		System.out.println("Available seats: " + getFreeColumnSeats(columnNumber - 1));
	}
	
	public static boolean validateRow(int rowNumber){
		return rowNumber >= 1 && rowNumber < 5;
	}
	
	public static boolean validateColumn(int columnNumber){
		return columnNumber >= 1 && columnNumber <= 5;
	}
	
	public static void checkSeatStatus(){
		int freeRowSeats = 0;
		for (int arrayRow = 0; arrayRow < 4; arrayRow++){
			freeRowSeats += getFreeRowSeats(arrayRow);
		}
		
		System.out.println("Total seats = 20");
		System.out.println("Occupied seats = " + (20 - freeRowSeats));
		System.out.println("Available seats = " + freeRowSeats);
	}
	
	public static void cancelReservation(int rowNumber, int seatNumber){
		cinemaRowArray[rowNumber - 1][seatNumber - 1] = 'O';
		cinemaColumnArray[seatNumber -1][rowNumber -1] = 'O';
	}
}