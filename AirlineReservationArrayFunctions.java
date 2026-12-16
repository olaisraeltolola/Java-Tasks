import jdk.swing.interop.SwingInterOpUtils;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import java.util.Scanner;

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
        char[] columnSmallMap = {'a','b','c','d'};
        
        for (int index = 0; index < 4; index++){
            if (seatLetter == columnMap[index]){
                columnNumber = index;
            }
        }
        
        for (int index = 0; index < 4; index++){
            if (seatLetter == columnSmallMap[index]){
                columnNumber = index;
            }
        }
        return columnNumber;
    }
    
    private static char getSeatLetter(int seatNumber){
        char[] columnMap = {'A','B','C','D'};
        
        return columnMap[seatNumber];
    }
    
    public static boolean isSeatRowEmpty(int rowNumber, char seatLetter){
        return airfrontRowArray[rowNumber][getColumnNumber(seatLetter)] == 'O';
    }
    
    public static boolean isSeatRowEmpty(int rowNumber, int seatNumber){
        return airfrontRowArray[rowNumber][seatNumber] == 'O';
    }
    
    public static boolean isSeatColumnEmpty(int rowNumber, char seatLetter){
        return airfrontColumnArray[rowNumber][getColumnNumber(seatLetter)] == 'O';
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
    
    public static String checkAvailableSeats(){
        String availableSeats = "";
        
        for (int arrayRow = 0; arrayRow < 6; arrayRow++){
            for (int arrayColumn = 0; arrayColumn < 4; arrayColumn++){
                if (isSeatRowEmpty(arrayRow,arrayColumn)){
                    availableSeats += (arrayRow + 1) + "" + getSeatLetter(arrayColumn) + " ";
                }
            }
        }
        return availableSeats;
    }
    
    public static void checkSeatStatus(){
        int freeRowSeats = 0;
        
        for (int arrayRow = 0; arrayRow < 6; arrayRow++){
            freeRowSeats += getFreeRowSeats(arrayRow);
        }
        
        System.out.println("Total seats = 24");
        System.out.println("Occupied seats = " + (24 - freeRowSeats));
        System.out.println("Available seats = " + freeRowSeats);
    }
    
    public static void cancelReservation(int rowNumber, char seatLetter){
        airfrontRowArray[rowNumber - 1][getColumnNumber(seatLetter)] = 'O';
        airfrontColumnArray[getColumnNumber(seatLetter)][rowNumber -1] = 'O';
    }
    
    public static void displayRowAvailability(){
        for (int arrayRow = 0; arrayRow < 6; arrayRow++) {
            System.out.print("Row " + (arrayRow + 1) + ": ");
            System.out.println(getFreeRowSeats(arrayRow) + " available");
        }
    }
    
    public static void makeReservationByName(){
        SecureRandom random = new SecureRandom();
        Scanner input = new Scanner(System.in);
        
        System.out.println("AIRLINE RESERVATION SYSTEM");
        System.out.println("Enter passenger's full name");
        String fullName = input.nextLine();
        
        System.out.println("Enter a row number: ");
        int rowNumber = input.nextInt();
        
        System.out.println("Enter a seat letter: ");
        char seatLetter = input.next().charAt(0);
        
        while (!AirlineReservationArrayFunctions.isSeatRowEmpty(rowNumber - 1 , seatLetter)) {
            System.out.println("Sorry, seat " + rowNumber + seatLetter + " is already reserved");
            
            System.out.println("Enter a row number: ");
            rowNumber = input.nextInt();
            
            System.out.println("Enter a seat number: ");
            seatLetter = input.next().charAt(0);
        }
        
        AirlineReservationArrayFunctions.setSeatingPosition(rowNumber, seatLetter);
        
        System.out.println();
        System.out.println("Reservation successful!");
        System.out.println();
        
        LocalDate today = LocalDate.now();
        LocalTime time = LocalTime.now();
        Month month = today.getMonth();
        int dayOfTheMonth = today.getDayOfMonth();
        int year = today.getYear();
        int hour = time.getHour();
        int minute = time.getMinute();
        
        String reservationReceipt = """
                ===========================
                AIRLINE RESERVATION
                ===========================
                """;
        
        System.out.println(reservationReceipt);
        System.out.printf("Reservation No: AR-%04d%n",random.nextInt(9999) + 1);
        System.out.println("Passenger name: " + fullName);
        System.out.println("Seat Number: " + rowNumber + seatLetter);
        System.out.println("Class: Economy");
        System.out.printf("Date reserved: %02d %s %d%n",dayOfTheMonth, month, year);
        System.out.printf("Time Reserved: %d:%d%n", hour, minute);
        System.out.println();
    }
    
    public static boolean validateRow(int rowNumber){
        return rowNumber >= 1 && rowNumber <= 6;
    }
    
    public static boolean validateColumn(char seatLetter){
        return (seatLetter >= 'A' && seatLetter <= 'D') || (seatLetter >= 'a' && seatLetter <= 'd');
    }
}
