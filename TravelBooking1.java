package dec13;

import java.util.Scanner;

public class TravelBooking1 {

    String name, destination;
    int persons, choice;
    double price, total;

    Scanner sc = new Scanner(System.in);

    void viewDestinations() {

        System.out.println("\n--- Available Destinations ---");
        System.out.println("1. Goa - Rs. 5000");
        System.out.println("2. Manali - Rs. 8000");
        System.out.println("3. Kerala - Rs. 6000");
        System.out.println("4. Jaipur - Rs. 4000");
    }

    void bookTrip() {

        System.out.print("\nEnter your name: ");
        name = sc.nextLine();

        viewDestinations();

        System.out.print("\nSelect destination: ");
        choice = sc.nextInt();

        switch (choice) {

            case 1:
                destination = "Goa";
                price = 5000;
                break;

            case 2:
                destination = "Manali";
                price = 8000;
                break;

            case 3:
                destination = "Kerala";
                price = 6000;
                break;

            case 4:
                destination = "Jaipur";
                price = 4000;
                break;

            default:
                System.out.println("Invalid destination!");
                return;
        }

        System.out.print("Enter number of persons: ");
        persons = sc.nextInt();

        if (persons > 0) {

            total = persons * price;

            System.out.println("\nBooking Successful!");
            System.out.println("Total Amount: Rs. " + total);

        } else {
            System.out.println("Invalid number of persons!");
        }
    }

    void viewBooking() {

        if (persons > 0) {

            System.out.println("\n--- Booking Details ---");
            System.out.println("Customer Name: " + name);
            System.out.println("Destination: " + destination);
            System.out.println("Persons: " + persons);
            System.out.println("Total Amount: Rs. " + total);

        } else {
            System.out.println("No booking found!");
        }
    }

    void cancelBooking() {

        if (persons > 0) {

            persons = 0;
            total = 0;

            System.out.println("Booking Cancelled Successfully!");

        } else {
            System.out.println("No booking available!");
        }
    }

    public static void main(String[] args) {

        TravelBooking1 obj = new TravelBooking1();

        int option;

        do {

            System.out.println("\n===== TRAVEL BOOKING SYSTEM =====");
            System.out.println("1. View Destinations");
            System.out.println("2. Book Trip");
            System.out.println("3. View Booking");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");
            option = obj.sc.nextInt();
            obj.sc.nextLine();

            switch (option) {

                case 1:
                    obj.viewDestinations();
                    break;

                case 2:
                    obj.bookTrip();
                    break;

                case 3:
                    obj.viewBooking();
                    break;

                case 4:
                    obj.cancelBooking();
                    break;

                case 5:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (option != 5);

        obj.sc.close();
    }
          }
