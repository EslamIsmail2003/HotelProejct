import java.util.List;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Hotel hotelControl = new Hotel();
        List<Guest> guestsList = defineGuests();
        List<Room> roomsList = defineRooms();
        List<Booking> bookingsList = defineBookings(guestsList, roomsList);

        for (Room room : roomsList) {
            hotelControl.addRoom(room);
        }

        for (Booking booking : bookingsList) {
            hotelControl.addBooking(booking);
            processGuestReservations(hotelControl);
        }
        printIntro();
    }

    public static void processGuestReservations(Hotel hotel) {
        int choice;
        while (true) {
            printOptions();
            choice = Utils.getNumberInput();
            if (choice == 1) {
                hotel.bookRooms();
            } else if (choice == 2) {
                hotel.displayAllRooms();
            } else if (choice == 3) {
                hotel.displayAvailableRooms();
            } else if (choice == 4) {
                hotel.displayAllBookings();
            } else if (choice == 5) {
                hotel.displayWaitListGuests();
            } else if (choice == 6) {
                hotel.cancelBooking();
            } else if (choice == 7) {
             hotel.checkOut();
            }else if(choice == 8){
                System.out.println("Thanks for using our hotel, Have a great day! ");
                System.exit(0);
            }else if(choice > 8){
                System.out.println("Invalid input! Please enter a number between 1 and 8");

            }
        }
    }

    public static List<Guest> defineGuests() {
        Guest guest1 = new Guest("John", 1001, "987654321");
        Guest guest2 = new Guest("Jeff", 1002, "123456789");
        Guest guest3 = new Guest("Bob", 1003, "987321654");
        return List.of(guest1, guest2, guest3);
    }

    public static List<Room> defineRooms() {
        Room room1 = new Room("Double", 981, 199.99, true);
        Room room2 = new Room("Twin", 762, 99.99, true);
        Room room3 = new Room("Single", 302, 49.99, false);
        return List.of(room1, room2, room3);
    }

    public static List<Booking> defineBookings(List<Guest> guests, List<Room> rooms) {
        Booking booking1 = new Booking("3/23/2026", "3/25/2026", 1324, guests.get(0), rooms.get(0));
        Booking booking2 = new Booking("3/24/2026", "3/26/2026", 1243, guests.get(1), rooms.get(1));
        return List.of(booking1, booking2);
    }

    private static void printIntro() {
        System.out.println("Welcome to our hotel! ");
        System.out.println("Please select from the following: ");
    }

    private static void printOptions() {
        System.out.println("1. Book a room");
        System.out.println("2. View all rooms");
        System.out.println("3. View available rooms");
        System.out.println("4. View all bookings");
        System.out.println("5. View waitlist");
        System.out.println("6. Cancel booking");
        System.out.println("7. Check out");
        System.out.println("8. Exit");
    }

}

