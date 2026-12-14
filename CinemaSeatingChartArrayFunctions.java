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


	public static void displayRowSeatingArrangement(int rowNumber, int seatNumber){
		for (int arrayRow = 0; arrayRow < 4; arrayRow++){
			int freeSeats = 0;

			System.out.print("Row "+ (arrayRow + 1) + ": ");

			for (int arrayColumn = 0; arrayColumn < 5; arrayColumn++){

				if (isSeatRowEmpty(arrayRow, arrayColumn)){
					freeSeats++;
				}

				System.out.print(cinemaRowArray[arrayRow][arrayColumn] + " ");

			}
			System.out.print(" - " + freeSeats + " available");

			System.out.println();
		}
	}


	public static void displayColumnSeatingArrangement(int rowNumber, int seatNumber){
		for (int arrayRow = 0; arrayRow < 5; arrayRow++){
			int freeSeats = 0;

			System.out.print("Column "+ (arrayRow + 1) + ": ");

			for (int arrayColumn = 0; arrayColumn < 4; arrayColumn++){

				if (isSeatColumnEmpty(arrayRow, arrayColumn)){
					freeSeats++;
				}

				System.out.print(cinemaColumnArray[arrayRow][arrayColumn] + " ");

			}
			System.out.print(" - " + freeSeats + " available");

			System.out.println();
		}
	}



	public static void getSeatRowPosition(int rowNumber, int seatNumber){
		cinemaRowArray[rowNumber - 1][seatNumber - 1] = 'X';
	}


	public static void getSeatColumnPosition(int rowNumber, int seatNumber){
		cinemaColumnArray[seatNumber - 1][rowNumber - 1] = 'X';
	}



	public static boolean isSeatRowEmpty(int rowNumber, int seatNumber){

		return cinemaRowArray[rowNumber][seatNumber] == 'O';

	}

	public static boolean isSeatColumnEmpty(int rowNumber, int seatNumber){

		return cinemaColumnArray[seatNumber][rowNumber] == 'O';

	}

}