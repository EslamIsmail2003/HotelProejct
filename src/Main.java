import model.Booking;
import model.Guest;
import model.Room;
import service.ChoiceHandler;
import service.HotelService;
import utils.Utils;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        HotelService hotelServiceControl = new HotelService();
        ChoiceHandler choiceHandler=new ChoiceHandler();
        List<Guest> guestsList = defineGuests();
        List<Room> roomsList = defineRooms();
        List<Booking> bookingsList = defineBookings(guestsList, roomsList);
        loadHotel(roomsList, hotelServiceControl, bookingsList);
        printIntro();
        processGuestReservations(hotelServiceControl,choiceHandler);
    }

    private static void loadHotel(List<Room> roomsList, HotelService hotelServiceControl, List<Booking> bookingsList) {
        for (Room room : roomsList) {
            hotelServiceControl.addRoom(room);
        }
        for (Booking booking : bookingsList) {
            hotelServiceControl.addBooking(booking);
        }
    }


    public static void processGuestReservations(HotelService hotelService, ChoiceHandler choiceHandler) {
        boolean firstTry=false;
        int choice;
        while (true) {
            if (firstTry){
                System.out.println("do you need to perform another operation ? ");
                String answer=Utils.getStringInput();
                if (answer.equalsIgnoreCase("no")) {
                    System.exit(0);
                }
                printIntro();
            }
            printOptions();
            choice = Utils.getNumberInput();
            firstTry=true;
            choiceHandler.applyChoice(choice,hotelService);
        }
    }

    public static List<Guest> defineGuests() {
        Guest guest1 = new Guest("John", 1001, "987654321");
        Guest guest2 = new Guest("Jeff", 1002, "123456789");
        Guest guest3 = new Guest("Bob", 1003, "987321654");
        return List.of(guest1, guest2, guest3);
    }

    public static List<Room> defineRooms() {
        Room room1 = new Room("Double", Integer.valueOf(981), 199.99, true);
        Room room2 = new Room("Twin", Integer.valueOf(762), 99.99, true);
        Room room3 = new Room("Single", Integer.valueOf(302), 49.99, false);
        return List.of(room1, room2, room3);
    }

    public static List<Booking> defineBookings(List<Guest> guests, List<Room> rooms) {
        Booking booking1 = new Booking("3/23/2026", "3/25/2026", Integer.valueOf(1324), guests.get(0), rooms.get(0));
        Booking booking2 = new Booking("3/24/2026", "3/26/2026", Integer.valueOf(1243), guests.get(1), rooms.get(1));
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

