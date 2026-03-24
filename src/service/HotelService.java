package service;

import model.Booking;
import model.Guest;
import model.Room;
import utils.Utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class HotelService {
    private HashMap<Integer, Room> rooms = new HashMap<>();
    private HashMap<Integer, Booking> bookings = new HashMap<>();
    private ArrayList<Guest> potentialGuests = new ArrayList<>();

    public void addRoom(Room room) {
        rooms.put(room.getNumber(), room);
    }

    public void displayAllRooms() {
        for (Map.Entry<Integer, Room> entry : rooms.entrySet()) {
            Room room = entry.getValue();
            room.displayRoom();
        }
    }

    public void displayAvailableRooms() {
        for (Map.Entry<Integer, Room> entry : rooms.entrySet()) {
            Room room = entry.getValue();
            if (room.getAvailability()) {
                room.displayRoom();
            }
        }
    }

    public void addBooking(Booking booking) {
        bookings.put(booking.getBookingID(), booking);
    }

    public void displayAllBookings() {
        for (Map.Entry<Integer, Booking> entry : bookings.entrySet()) {
            Booking booking = entry.getValue();
            booking.displayBooking();
        }
    }

    public void bookRooms() {
        System.out.println("model.Guest name: ");
        String guestName = Utils.getStringInput();
        System.out.println("Phone number: ");
        String phoneNumber = Utils.getStringInput();
        System.out.println("Select a room from the following: ");
        displayAllRooms();
        String input = Utils.getStringInput();
        Room selectedRoom = null;
        for (Map.Entry<Integer, Room> entry : rooms.entrySet()) {
            Room room = entry.getValue();
            if (room.getType().equalsIgnoreCase(input) && room.getAvailability()) {
                selectedRoom = room;
                break;
            }
        }
        System.out.println("CheckIn date: ");
        String checkIn = Utils.getStringInput();
        System.out.println("CheckOut date: ");
        String checkOut = Utils.getStringInput();
        Integer bookingID = bookings.size() + 1;
        if (selectedRoom != null) {
            Guest guest = new Guest(guestName, bookingID, phoneNumber);
            Booking booking = new Booking(checkIn, checkOut, bookingID, guest, selectedRoom);
            selectedRoom.setAvailable(false);
            addBooking(booking);
            System.out.println("model.Booking Confirmed! ");
        } else {
            System.out.println("Sorry, We don't have available rooms for this type");
            System.out.println("Would you like to be added to the waitlist? (Yes/No): ");
            String waitList = Utils.getStringInput();
            if (waitList.equalsIgnoreCase("yes")) {
                Guest potentailGuest = new Guest(guestName, bookingID, phoneNumber);
                potentialGuests.add(potentailGuest);
                System.out.println("You have been added to the waitlist. ");
            } else {
                System.out.println("Thank you, have a great day! ");
            }
        }
    }

    public void displayWaitListGuests() {
        for (Guest guest : potentialGuests) {
            guest.printGuestInfo();
        }
    }

    public void cancelBooking() {
        System.out.println("Please enter booking ID to cancel: ");
        Integer id = Utils.getNumberInput();
        Booking booking = bookings.get(id);
        if (booking == null) {
            System.out.println("Sorry, We couldn't find a booking with this ID");
            return;
        } else {
            booking.displayBooking();
        }
        System.out.println("Are you sure you want to cancel this booking? (Yes/No)");
        String input = Utils.getStringInput();
            if (input.equalsIgnoreCase("yes")) {
                System.out.println("model.Booking ID: " + id + " has been cancelled!");
                bookings.remove(id);
                booking.getRoom().setAvailable(true);
            } else if (input.equalsIgnoreCase("no")) {
                System.out.println("Cancellation aborted!");
            }
        }
        public void checkOut(){
            System.out.println("Please enter booking ID to check out: ");
            Integer id = Utils.getNumberInput();
            Booking booking = bookings.get(id);
            if (booking == null){
                System.out.println("Sorry, We couldn't find a booking with this ID");
                return;
            }else {
                booking.displayBooking();
            }
            System.out.println("Are you sure you want to check out ? (Yes/No): ");
            String input = Utils.getStringInput();
            if (input.equalsIgnoreCase("yes")){
                Guest guest = booking.getGuest();
               String guestName = guest.getName();
                System.out.println("Confirmed! " + guestName + ", you checked out successfully.");
                bookings.remove(id);
                booking.getRoom().setAvailable(true);
            }else if(input.equalsIgnoreCase("no")){
                System.out.println("Check out aborted!");
            }
        }
    }




