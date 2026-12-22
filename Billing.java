
class Billing {

    static long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");
        long whole = Long.parseLong(parts[0]);
        long decimal = parts.length > 1 ?
                Long.parseLong((parts[1] + "00").substring(0, 2)) : 0;

        return whole * 100 + decimal;
    }

    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    static String format(long paise) {
        return String.format("Rs. %d.%02d",
                paise / 100, paise % 100);
    }

    public static void main(String[] args) {

        long a = toPaise("0.10");
        long b = toPaise("0.20");

        System.out.println("0.1 + 0.2 = " + format(a + b));

        long item1 = toPaise("100.00");
        long item2 = toPaise("200.00");
        long item3 = toPaise("300.00");

        long total = item1 + item2 + item3;

        System.out.println("Original: " + format(total));

        long discount = applyDiscount(total, 12);
        System.out.println("After 12% discount: " + format(discount));

        long finalBill = addGst(discount, 18);
        System.out.println("Final Bill: " + format(finalBill));
    }
}

