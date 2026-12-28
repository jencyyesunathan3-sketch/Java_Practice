
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warranty, String brand) {
        super(id, name, price);
        warrantyMonths = warranty;
        this.brand = brand;
    }

    double finalPrice() {
        return super.finalPrice() * 1.18;
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount = 3000;

    Smartphone(int id, String name, double price,
               int warranty, String brand,
               int ram, int storage, int battery) {

        super(id, name, price, warranty, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
    }

    double finalPrice() {
        return super.finalPrice() - exchangeDiscount;
    }

    void display() {
        System.out.println("Product: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Final Price: " + finalPrice());
    }
}

public class Q5 {
    public static void main(String[] args) {
        Smartphone s = new Smartphone(
            101, "Smartphone", 30000, 12,
            "Samsung", 8, 128, 5000);

        s.display();
    }
}

/*
Product calculates the original price.
ElectronicProduct adds 18% GST.
Smartphone subtracts the exchange discount.
Each level contributes through super.finalPrice().
*/
