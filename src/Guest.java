public class Guest {

    private String name;
    private int id;
    private String contact;

    public Guest(String name, int id, String contact) {
        this.name = name;
        this.id = id;
        this.contact = contact;
    }
    //getters

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getContact() {
        return contact;
    }

    public void printGuestInfo() {
        System.out.println("Guest Name: " + name + ", Guest ID: " + id + ", Guest Contact info: " + contact);
    }

}
