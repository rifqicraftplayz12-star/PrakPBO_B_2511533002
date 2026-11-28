package shop.discount;

/** Diskon member PLATINUM: potongan tetap 20% dari subtotal. */
public class PlatinumMemberDiscount implements DiscountStrategy {
    @Override
    public long discountFor(long subtotal) {
        return subtotal * 20 / 100;
    }
}