public class Booking {
    private Guest guest;
    private Room room;
    private String checkIn;
    private String checkOut;
    private int bookingID;

    public Booking(String checkIn, String checkOut, int bookingID, Guest guest, Room room) {
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.bookingID = bookingID;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    public String getCheckIn() {
        return checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public int getBookingID() {
        return bookingID;
    }

    public void displayBooking() {
        System.out.println("Guest Name: " + guest.getName() + ", Booking Id: " + getBookingID() + ", Room number: " + room.getNumber() + ", CheckIn time: " + getCheckIn() + ", CheckOut time: " + getCheckOut());
    }

}
