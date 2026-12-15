public class AirlineReservationArrayFunctions {
    
    private static char[][] airfrontRowArray = {
            {'O','O','O','O'},
            {'O','O','O','O'},
            {'O','O','O','O'},
            {'O','O','O','O'},
            {'O','O','O','O'},
            {'O','O','O','O'},
    };
    
    private static char[][] airfrontColumnArray = {
            {'O','O','O','O','O','O'},
            {'O','O','O','O','O','O'},
            {'O','O','O','O','O','O'},
            {'O','O','O','O','O','O'},
    };
    
    public static void displayAirfrontArray() {
        System.out.println("       A B C D");
        
        for (int arrayRow = 0; arrayRow < 6; arrayRow++){
            System.out.print("Row " + (arrayRow + 1) + ": ");
            
            for (int arrayColumn = 0; arrayColumn < 4; arrayColumn++){
                System.out.print(airfrontRowArray[arrayRow][arrayColumn] + " ");
                
            }
            System.out.println();
        }
    }
    
    public static void setSeatingPosition(int rowNumber, char seatLetter){
        if (seatLetter == 'A' || seatLetter == 'a') {
            airfrontRowArray[rowNumber - 1][0] = 'X';
            airfrontColumnArray[0][rowNumber - 1] = 'X';
        }
        
        if (seatLetter == 'B' || seatLetter == 'b') {
            airfrontRowArray[rowNumber - 1][1] = 'X';
            airfrontColumnArray[1][rowNumber - 1] = 'X';
        }
        
        if (seatLetter == 'C' || seatLetter == 'c') {
            airfrontRowArray[rowNumber - 1][2] = 'X';
            airfrontColumnArray[2][rowNumber - 1] = 'X';
        }
        
        if (seatLetter == 'D' || seatLetter == 'd') {
            airfrontRowArray[rowNumber - 1][3] = 'X';
            airfrontColumnArray[3][rowNumber - 1] = 'X';
        }
    }
    
    private static int getColumnNumber(char seatLetter){
        int columnNumber = 0;
        char[] columnMap = {'A','B','C','D'};
        
        for (int index = 0; index < 4; index++){
            if (seatLetter == columnMap[index]){
                columnNumber = index;
            }
        }
        return columnNumber;
    }
    
    public static boolean isSeatRowEmpty(int rowNumber, char seatLetter){
        return airfrontRowArray[rowNumber][getColumnNumber(seatLetter)] == 'O';
    }
    
    public static boolean isSeatRowEmpty(int rowNumber, int seatNumber){
        return airfrontRowArray[rowNumber][seatNumber] == 'O';
    }
    
    public static boolean isSeatColumnEmpty(int rowNumber, char seatLetter){
        return airfrontRowArray[rowNumber][getColumnNumber(seatLetter)] == 'O';
    }
    
    public static boolean isSeatColumnEmpty(int rowNumber, int seatNumber){
        return airfrontColumnArray[rowNumber][seatNumber] == 'O';
    }
    
    public static int getFreeRowSeats(int rowNumber){
        int freeSeats = 0;
        for (int arrayColumn = 0; arrayColumn < 4; arrayColumn++) {
            if (isSeatRowEmpty(rowNumber, arrayColumn)) {
                freeSeats++;
            }
        }
        return freeSeats;
    }
    
    public static int getFreeColumnSeats(char seatLetter){
        int freeSeats = 0;
        for (int arrayRow = 0; arrayRow < 6; arrayRow++) {
            if (isSeatColumnEmpty(getColumnNumber(seatLetter), arrayRow)) {
                freeSeats++;
            }
        }
        return freeSeats;
    }
    
    public static void checkRow(int rowNumber){
        System.out.print("Seats in row " + rowNumber + ": ");
        
        for (int arrayColumn = 0; arrayColumn < 4; arrayColumn++) {
            System.out.print(airfrontRowArray[rowNumber - 1][arrayColumn] + " ");
        }
        System.out.println();
        
        System.out.println("Available seats: " + getFreeRowSeats(rowNumber - 1));
        System.out.println("Reserved seats: " + (4 - getFreeRowSeats(rowNumber - 1)));
        
    }
    
    public static void checkColumn(char seatLetter){
        System.out.print("Seats in column " + (getColumnNumber(seatLetter) + 1) + ": ");
        
        for (int arrayRow = 0; arrayRow < 6; arrayRow++) {
            System.out.print(airfrontRowArray[arrayRow][getColumnNumber(seatLetter)] + " ");
        }
        System.out.println();
        System.out.println();
        
        System.out.println("Available seats: " + getFreeColumnSeats(seatLetter));
        System.out.println("Reserved seats: " + (6 - getFreeColumnSeats(seatLetter)));
    }
    
    public static boolean validateRow(int rowNumber){
        return rowNumber >= 1 && rowNumber <= 6;
    }
    
    public static boolean validateColumn(char seatLetter){
        return (seatLetter >= 'A' && seatLetter <= 'D') || (seatLetter >= 'a' && seatLetter <= 'd');
    }
}
