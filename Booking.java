
import java.util.Arrays;

class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    Booking(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = Arrays.copyOf(services, services.length);
    }

    Booking(Booking b) {
        this(b.guestName, b.roomNumber, b.services);
    }

    String getGuestName() {
        return guestName;
    }

    int getRoomNumber() {
        return roomNumber;
    }

    String[] getServices() {
        return Arrays.copyOf(services, services.length);
    }

    void display() {
        System.out.println(guestName + " " + roomNumber +
                " " + Arrays.toString(services));
    }

    public static void main(String[] args) {

        String[] arr = {"Spa", "Breakfast"};

        Booking b1 = new Booking("Arun", 101, arr);

        arr[0] = "Changed";

        String[] temp = b1.getServices();
        temp[1] = "Changed Again";

        Booking b2 = new Booking(b1);

        b1.display();
        b2.display();
    }
}
