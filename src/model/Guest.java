package model;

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
        System.out.println("model.Guest Name: " + name + ", model.Guest ID: " + id + ", model.Guest Contact info: " + contact);
    }

}
