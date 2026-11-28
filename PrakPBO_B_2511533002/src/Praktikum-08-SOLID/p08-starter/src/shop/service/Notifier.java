package shop.service;

import shop.model.Order;
import shop.util.Rupiah;

/** Mengirim pemberitahuan pesanan sudah dibayar. */
public class Notifier {

    public void notifyPaid(Order order, long amount) {
        // [R7] Kirim notifikasi SMS ke penerima bahwa pesanan sudah dibayar (layanan pelanggan)
        System.out.println("[SMS] " + order.getAddress().getRecipient() + ": pesanan "
                + order.getOrderId() + " sudah dibayar (" + Rupiah.format(amount) + ")");
    }
}