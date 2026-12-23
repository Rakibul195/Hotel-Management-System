
package model;

public class Guest extends Person {

    private String bookingId;
    private String roomType;
    private int numberOfDays;

    public Guest(String bookingId, String name,
                 String email, String roomType,
                 int numberOfDays) {

        super(name, email);

        this.bookingId = bookingId;
        this.roomType = roomType;
        this.numberOfDays = numberOfDays;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public void setNumberOfDays(int numberOfDays) {
        this.numberOfDays = numberOfDays;
    }

    @Override
    public void displayDetails() {

        System.out.println("Booking ID: " + bookingId);
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Room Type: " + roomType);
        System.out.println("Number of Days: " + numberOfDays);
    }
}
