package multiMovieCinema;

import cinemaSeatingChart.CinemaSeatingChartArrayFunctions;

import java.util.Scanner;

public class MultiMovieCinema {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String movieMenu = """
                ================================
                CINEMA MANAGEMENT
                ================================
                Available Movies
                1. The Lion Adventure
                2. Space Explorers
                3. Mystery at Midnight
                4. Display seating options
                5. Exit
                
                Choose an option:
                """;
        boolean isRunning = true;
        
        while (isRunning) {
            System.out.println(movieMenu);
            String menuChoice = input.next();
            
            switch (menuChoice) {
                case "1" -> {
                    String response = "yes";
                    
                    while (response.equalsIgnoreCase("yes")) {
                        System.out.println("Movie: The Lion Adventure");
                        TheLionAdventure.displaySeatingArrangement();
                        System.out.println();
                        System.out.println("Enter the row number:");
                        int rowNumber = input.nextInt();
                        
                        System.out.println("Enter the seat number:");
                        int seatNumber = input.nextInt();
                        
                        while (!TheLionAdventure.validateRow(rowNumber) || !TheLionAdventure.validateColumn(seatNumber)){
                            System.out.println("Please enter a valid number");
                            System.out.println("Enter the row number:");
                            rowNumber = input.nextInt();
                            
                            System.out.println("Enter the seat number:");
                            seatNumber = input.nextInt();
                        }
                        
                        while (!TheLionAdventure.isSeatRowEmpty(rowNumber - 1 , seatNumber - 1)) {
                            System.out.println("Sorry, this seat is taken");
                            
                            System.out.println("Enter a row number: ");
                            rowNumber = input.nextInt();
                            
                            System.out.println("Enter a seat number: ");
                            seatNumber = input.nextInt();
                        }
                        
                        TheLionAdventure.getSeatPosition(rowNumber, seatNumber);
                        TheLionAdventure.displaySeatingArrangement();
                        System.out.println("Seat has been reserved successfully");
                        System.out.println();
                        
                        System.out.println("Would you like to reserve another seat? (yes or no)");
                        response = input.next();
                    }
                    
                }
                
                case "2" -> {
                    String response = "yes";
                    
                    while (response.equalsIgnoreCase("yes")) {
                        System.out.println("Movie: Space Explorers");
                        SpaceExplorers.displaySeatingArrangement();
                        System.out.println();
                        
                        System.out.println("Enter the row number:");
                        int rowNumber = input.nextInt();
                        
                        System.out.println("Enter the seat number:");
                        int seatNumber = input.nextInt();
                        
                        while (!SpaceExplorers.validateRow(rowNumber) || !SpaceExplorers.validateColumn(seatNumber)){
                            System.out.println("Please enter a valid number");
                            System.out.println("Enter the row number:");
                            rowNumber = input.nextInt();
                        
                            System.out.println("Enter the seat number:");
                            seatNumber = input.nextInt();
                        }
                        
                        while (!SpaceExplorers.isSeatRowEmpty(rowNumber - 1 , seatNumber - 1)) {
                            System.out.println("Sorry, this seat is taken");
                            
                            System.out.println("Enter a row number: ");
                            rowNumber = input.nextInt();
                            
                            System.out.println("Enter a seat number: ");
                            seatNumber = input.nextInt();
                        }
                        
                        SpaceExplorers.getSeatPosition(rowNumber, seatNumber);
                        SpaceExplorers.displaySeatingArrangement();
                        System.out.println("Seat has been reserved successfully");
                        System.out.println();
                        
                        System.out.println("Would you like to reserve another seat? (yes or no)");
                        response = input.next();
                    }
                }
                
                case "3" -> {
                    String response = "yes";
                    
                    while (response.equalsIgnoreCase("yes")) {
                        System.out.println("Movie: Mystery at Midnight");
                        
                        MysteryAtMidnight.displaySeatingArrangement();
                        System.out.println();
                        System.out.println("Enter the row number:");
                        int rowNumber = input.nextInt();
                        
                        System.out.println("Enter the seat number:");
                        int seatNumber = input.nextInt();
                        
                        while (!MysteryAtMidnight.validateRow(rowNumber) || !MysteryAtMidnight.validateColumn(seatNumber)){
                            System.out.println("Please enter a valid number");
                            System.out.println("Enter the row number:");
                            rowNumber = input.nextInt();
                            
                            System.out.println("Enter the seat number:");
                            seatNumber = input.nextInt();
                        }
                        
                        while (!MysteryAtMidnight.isSeatRowEmpty(rowNumber - 1 , seatNumber - 1)) {
                            System.out.println("Sorry, this seat is taken");
                            
                            System.out.println("Enter a row number: ");
                            rowNumber = input.nextInt();
                            
                            System.out.println("Enter a seat number: ");
                            seatNumber = input.nextInt();
                        }
                        
                        MysteryAtMidnight.getSeatPosition(rowNumber, seatNumber);
                        MysteryAtMidnight.displaySeatingArrangement();
                        System.out.println("Seat has been reserved successfully");
                        System.out.println();
                        
                        System.out.println("Would you like to reserve another seat? (yes or no)");
                        response = input.next();
                    }
                }
                
                case "4" -> {
                    displayMenu();
                    System.out.println();
                    System.out.println();
                }
                
                case "5" -> {
                    isRunning = false;
                }
                
                default -> {
                    System.out.println("Please enter a valid option");
                }
            }
        }
        
    }
    
    private static void displayMenu(){
        int theLionAdventureRows = TheLionAdventure.getNumberOfRows();
        int theLionAdventureColumns = TheLionAdventure.getNumberOfColumns();
        
        int spaceExplorersRows = SpaceExplorers.getNumberOfRows();
        int spaceExplorersColumns = SpaceExplorers.getNumberOfColumns();
        
        int mysteryAtMidnightRows = MysteryAtMidnight.getNumberOfRows();
        int mysteryAtMidnightColumns = MysteryAtMidnight.getNumberOfColumns();
        
        System.out.println("MOVIES CURRENTLY SHOWING");
        System.out.println("Screen 1: The Lion Adventure");
        System.out.println("Rows: " + theLionAdventureRows);
        System.out.println("Seats per row: " + theLionAdventureColumns);
        System.out.println("Total seats: " + (theLionAdventureRows * theLionAdventureColumns));
        System.out.println();
        System.out.println("Screen 2: Space Explorers");
        System.out.println("Rows: " + spaceExplorersRows);
        System.out.println("Seats per row: " + spaceExplorersColumns);
        System.out.println("Total seats: " + (spaceExplorersRows * spaceExplorersColumns));
        System.out.println();
        System.out.println("Screen 3: Mystery at Midnight");
        System.out.println("Rows: " + mysteryAtMidnightRows);
        System.out.println("Seats per row: " + mysteryAtMidnightColumns);
        System.out.println("Total seats: " + (mysteryAtMidnightRows * mysteryAtMidnightColumns));
        
    }
}
