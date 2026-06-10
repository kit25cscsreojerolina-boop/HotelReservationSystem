import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rooms = 5;
        int choice;

        while(true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Book Room");
            System.out.println("2. Check Available Rooms");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if(choice == 1) {

                if(rooms > 0) {
                    rooms--;
                    System.out.println("Room booked successfully!");
                }
                else {
                    System.out.println("No rooms available.");
                }

            }
            else if(choice == 2) {

                System.out.println("Available Rooms: " + rooms);

            }
            else if(choice == 3) {

                System.out.println("Thank you for using Hotel Reservation System.");
                break;

            }
            else {

                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}