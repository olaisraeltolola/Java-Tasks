package multiMovieCinema;

public class SpaceExplorers {
    private static char[][] cinemaArray = {
            {'O','O','O','O','O','O'},
            {'O','O','O','O','O','O'},
            {'O','O','O','O','O','O'},
            {'O','O','O','O','O','O'},
            {'O','O','O','O','O','O'},
    };
    
    public static int getNumberOfRows(){
        return cinemaArray.length;
    }
    
    public static int getNumberOfColumns(){
        return cinemaArray[0].length;
    }
    
    public static void displaySeatingArrangement(){
        for (int arrayRow = 0; arrayRow < 5; arrayRow++){
            System.out.print("Row "+ (arrayRow + 1) + ": ");
            
            for (int arrayColumn = 0; arrayColumn < 6; arrayColumn++){
                System.out.print(cinemaArray[arrayRow][arrayColumn] + " ");
            }
            System.out.println();
        }
    }
    
    public static void getSeatPosition(int rowNumber, int seatNumber) {
        cinemaArray[rowNumber - 1][seatNumber - 1] = 'X';
    }
    
    public static boolean validateRow(int rowNumber){
        return rowNumber >= 1 && rowNumber <= 5;
    }
    
    public static boolean validateColumn(int columnNumber){
        return columnNumber >= 1 && columnNumber <= 6;
    }
    
    public static boolean isSeatRowEmpty(int rowNumber, int seatNumber){
        return cinemaArray[rowNumber][seatNumber] == 'O';
    }
}
