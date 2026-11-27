import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char[][] seats = new char[5][6];
        String[] movieNames = {"Superman","Avatar","Minecraft","Inside Out","F1"};

        // bnmla el krasy kolha O fl awl
        fillSeats(seats);

        int choice = -1;
        while(choice != 0) {
            System.out.println("\n1. Display Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show all movies.");
            System.out.println("5. Show number of available and booked seats");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();

            switch(choice) {
                case 1:
                    displaySeats(seats);
                    break;
                case 2:
                    bookSeat(seats, input);
                    break;
                case 3:
                    cancelBooking(seats, input);
                    break;
                case 4:
                    showMovies(movieNames);
                    break;
                case 5:
                    showSeatsCount(seats);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public static void fillSeats(char[][] seats) {
        for(int i = 0; i < 5; i++) {
            for(int j = 0; j < 6; j++) {
                seats[i][j] = 'O';
            }
        }
    }

    // bntba3 el krasy kolha
    public static void displaySeats(char[][] seats) {
        for (int i = 0; i < 5; i++) {
            System.out.print("Row " + (i + 1) + ": ");
            for (int j = 0; j < 6; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }

    // hena bn7gz el korsi
    public static void bookSeat(char[][] seats, Scanner input) {
        System.out.print("Enter seat number (ex: 12): ");
        int seatNum = input.nextInt();

        int row = seatNum / 10;
        int col = seatNum % 10;

        // bn-check lw el raqam sa7 mn 1 l 5 w mn 1 l 6
        if(row < 1 || row > 5 || col < 1 || col > 6) {
            System.out.println("Invalid Seat.");
            return;
        }

        if(seats[row - 1][col - 1] == 'X') {
            System.out.println("Seat already booked.");
        } else {
            seats[row - 1][col - 1] = 'X';
            System.out.println("Seat booked.");
            checkAlmostFull(seats);
        }
    }

    // hena bn3ml cancel ll 7agz
    public static void cancelBooking(char[][] seats, Scanner input) {
        System.out.print("Enter seat number to cancel: ");
        int seatNum = input.nextInt();

        int row = seatNum / 10;
        int col = seatNum % 10;

        if (row < 1 || row > 5 || col < 1 || col > 6) {
            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[row - 1][col - 1] == 'O') {
            System.out.println("Seat is not booked.");
        } else {
            seats[row - 1][col - 1] = 'O';
            System.out.println("Booking cancelled.");
        }
    }

    public static void showMovies(String[] movies) {
        for(int i = 0; i < movies.length; i++) {
            System.out.println((i + 1) + ". " + movies[i]);
        }
    }

    // bn3ed el fady w el ma7goz w bnshof el bonus
    public static void showSeatsCount(char[][] seats) {
        int available = 0;
        int booked = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                if(seats[i][j] == 'O') available++;
                else booked++;
            }
        }

        System.out.println("Available seats: " + available);
        System.out.println("Booked seats: " + booked);
        checkAlmostFull(seats);
    }

    // el bonus: lw el ma7goz 3ada 80% ytb3 Almost Full
    public static void checkAlmostFull(char[][] seats) {
        int booked = 0;
        for(int i = 0; i < 5; i++) {
            for(int j = 0; j < 6; j++) {
                if(seats[i][j] == 'X') booked++;
            }
        }
        if ((booked * 100.0 / 30) > 80) {
            System.out.println("Almost Full");
        }
    }
}
