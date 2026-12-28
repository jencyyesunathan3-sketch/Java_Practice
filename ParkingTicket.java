
class Vehicle {

    String plate;
    String type;
    String ownerName;

    Vehicle(String plate) {
        this(plate, "Car", "Unknown");
    }

    Vehicle(String plate, String type) {
        this(plate, type, "Unknown");
    }

    Vehicle(String plate, String type, String ownerName) {
        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }

    Vehicle(Vehicle v) {
        this(v.plate, v.type, v.ownerName);
    }
}

class ParkingTicket {

    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    static long calculateFee(long minutes, Vehicle v, int extras) {

        long hours = (minutes + 59) / 60;

        long rate = v.type.equalsIgnoreCase("Bike") ? 20 :
                    v.type.equalsIgnoreCase("EV") ? 30 : 50;

        long fee = hours * rate * 100;

        if ((extras & VALET) != 0)
            fee += 1000;

        if ((extras & COVERED) != 0)
            fee += 500;

        if ((extras & EV_CHARGING) != 0)
            fee += 1500;

        return fee;
    }

    static long calculateFee(int hours, Vehicle v) {
        return calculateFee((long) hours * 60, v, 0);
    }

    static long calculateFee(long minutes, Vehicle v) {
        return calculateFee(minutes, v, 0);
    }

    static long calculateFee(long entry, long exit, Vehicle v) {
        return calculateFee(exit - entry, v, 0);
    }

    static long calculateFee(long minutes, Vehicle v,
                             int extras, String code) {

        long fee = calculateFee(minutes, v, extras);

        if ("SAVE10".equals(code))
            fee = (fee * 90 + 50) / 100;

        return fee;
    }

    static String format(long paise) {
        return String.format("Rs. %d.%02d",
                paise / 100, paise % 100);
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01", "Car", "Arun");
        Vehicle v2 = new Vehicle("TN02", "Bike", "Bala");
        Vehicle v3 = new Vehicle("TN03", "EV", "John");
        Vehicle v4 = new Vehicle("TN04");
        Vehicle v5 = new Vehicle(v1);

        Vehicle[] vehicles = {v1, v2, v3, v4, v5};

        for (Vehicle v : vehicles) {
            System.out.println(v.plate + " : " +
                    format(calculateFee(120, v)));
        }

        System.out.println("Extras: " +
                format(calculateFee(90, v3,
                        VALET | COVERED | EV_CHARGING)));

        System.out.println("Discount: " +
                format(calculateFee(120, v1, 0, "SAVE10")));
    }
}
