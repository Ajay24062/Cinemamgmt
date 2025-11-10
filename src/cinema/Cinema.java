package cinema;

import java.util.Scanner;

public class Cinema {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Read dimensions
        System.out.println("Enter the number of rows:");
        int rows = sc.nextInt();

        System.out.println("Enter the number of seats in each row:");
        int seatsPerRow = sc.nextInt();

        // Step 2: Initialize the seating array
        char[][] seats = new char[rows][seatsPerRow];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < seatsPerRow; j++) {
                seats[i][j] = 'S';
            }
        }

        // Step 3: Menu loop
        while (true) {
            System.out.println();
            System.out.println("1. Show the seats");
            System.out.println("2. Buy a ticket");
            System.out.println("3. Statistics");
            System.out.println("0. Exit");

            int option = sc.nextInt();

            if (option == 1) {
                printSeats(seats);
            } 
            else if (option == 2) {
                buyTicket(sc, seats);
            } 
            else if (option == 3) {
                statistics(seats);
            } 
            else if (option == 0) {
                break;
            } 
            else {
                System.out.println("Invalid option. Try again.");
            }
        }

        sc.close();
    }

    // --- Method to print cinema layout ---
    public static void printSeats(char[][] seats) {
        int rows = seats.length;
        int cols = seats[0].length;

        System.out.println("\nCinema:");
        System.out.print("  ");
        for (int i = 1; i <= cols; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 0; i < rows; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < cols; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }

    // --- Method to handle ticket purchase ---
    public static void buyTicket(Scanner sc, char[][] seats) {
        int rows = seats.length;
        int cols = seats[0].length;
        int totalSeats = rows * cols;
        
        while (true) {
            System.out.println("Enter a row number:");
            int rowNumber = sc.nextInt();

            System.out.println("Enter a seat number in that row:");
            int seatNumber = sc.nextInt();

            // Validate seat input
            if (rowNumber < 1 || rowNumber > rows || seatNumber < 1 || seatNumber > cols) {
                System.out.println("Wrong input!");
                continue;  // Ask again
            }

            // Check if already booked
            if (seats[rowNumber - 1][seatNumber - 1] == 'B') {
                System.out.println("That ticket has already been purchased!");
                continue;  // Ask again
            }

            // Calculate ticket price
            int ticketPrice;
            if (totalSeats <= 60) {
                ticketPrice = 10;
            } else {
                int frontHalf = rows / 2;
                ticketPrice = (rowNumber <= frontHalf) ? 10 : 8;
            }

            // Mark seat as booked
            seats[rowNumber - 1][seatNumber - 1] = 'B';

            System.out.println("Ticket price: $" + ticketPrice);
            break;  // Exit loop after successful purchase
        }
    }
    
    // --- Method to show statistics ---
    public static void statistics(char[][] seats) {
        int rows = seats.length;
        int cols = seats[0].length;
        int totalSeats = rows * cols;

        int purchased = 0;
        int currentIncome = 0;

        // Calculate total income
        int totalIncome;
        if (totalSeats <= 60) {
            totalIncome = totalSeats * 10;
        } else {
            int frontHalfRows = rows / 2;
            int backHalfRows = rows - frontHalfRows;
            totalIncome = frontHalfRows * cols * 10 + backHalfRows * cols * 8;
        }

        // Count purchased tickets and current income
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (seats[i][j] == 'B') {
                    purchased++;
                    if (totalSeats <= 60) {
                        currentIncome += 10;
                    } else {
                        currentIncome += (i < rows / 2) ? 10 : 8;
                    }
                }
            }
        }

        double percentage = (purchased * 100.0) / totalSeats;

        System.out.println("Number of purchased tickets: " + purchased);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Current income: $" + currentIncome);
        System.out.println("Total income: $" + totalIncome);
    }
}
