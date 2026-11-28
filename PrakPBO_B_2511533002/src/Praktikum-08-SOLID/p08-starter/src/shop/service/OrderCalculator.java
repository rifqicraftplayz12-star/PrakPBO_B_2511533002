package shop.service;

import shop.discount.DiscountStrategy;
import shop.model.Order;
import shop.model.Shippable;

/** Menghitung rincian tagihan: subtotal, diskon, ongkir, dan total. */
public class OrderCalculator {
    private final long ratePerKg;

    public OrderCalculator(long ratePerKg) {
        this.ratePerKg = ratePerKg;
    }

    public Bill calculate(Order order, DiscountStrategy discountStrategy) {
        // [R1] Hitung subtotal: jumlahkan harga semua baris pesanan (pemilik toko: harga/aturan harga)
        long subtotal = 0;
        for (Order.Line line : order.lines()) {
            subtotal += line.total();
        }

        // [R2] Hitung diskon member: aturan diskon per level member (bagian pemasaran)
        long discount = discountStrategy.discountFor(subtotal);

        // [R3] Hitung ongkir: total berat, dibulatkan ke atas per kg, x tarif (mitra kurir)
        int grams = 0;
        for (Order.Line line : order.lines()) {
            if (line.product() instanceof Shippable item) {
                grams += item.getWeightGram() * line.qty();
            }
        }
        long shipping = grams == 0 ? 0 : ((grams + 999) / 1000) * ratePerKg;

        // [R4] Hitung total akhir: subtotal - diskon + ongkir (bagian keuangan)
        long total = subtotal - discount + shipping;
        return new Bill(subtotal, discount, shipping, total);
    }
}