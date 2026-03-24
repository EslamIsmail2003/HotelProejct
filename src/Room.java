
public class Room {
    private int number;
    private String type;
    private double price;
    private boolean availability;


    public Room(String type, int number, double price, boolean availability) {
        this.number = number;
        this.type = type;
        this.price = price;
        this.availability = availability;
    }

    //getters
    public String getType() {
        return type;
    }

    public int getNumber() {
        return number;
    }

    public double getPrice() {
        return price;
    }

    public boolean getAvailability() {
        return availability;
    }

    public void displayRoom() {
        System.out.println("Type: " + type + ", Number: " + number + ", Price: " + price + ", Availability: " + availability);
    }

    public void setAvailable(boolean status) {
        availability = status;
    }
}
