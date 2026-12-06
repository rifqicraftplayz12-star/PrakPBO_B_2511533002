package shop.service;

/** Membuat nomor invoice berurutan: INV-1001, INV-1002, ... Singleton. */
public class OrderNumberGenerator {
    private static OrderNumberGenerator instance;                 // bahan 1

    private int counter = 1000;

    private OrderNumberGenerator() { }                            // bahan 2

    public static OrderNumberGenerator getInstance() {            // bahan 3
        if (instance == null) {
            instance = new OrderNumberGenerator();
        }
        return instance;
    }

    public String next() {
        counter++;
        return "INV-" + counter;
    }
}