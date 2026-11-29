package shop.demo;

import shop.model.Voucher;

public class VoucherDemo {

    public static void main(String[] args) {
        Voucher sah = new Voucher.Builder("HEMAT20", 20)
                .minimumPurchase(100_000)
                .description("Diskon 20% untuk belanja minimal Rp100.000")
                .build();
        System.out.println("Voucher sah: " + sah.getCode() + " (" + sah.getPercent() + "%)");

        try {
            new Voucher.Builder("PROMO99", 99).build();
            System.out.println("Voucher tidak sah: DITERIMA (seharusnya ditolak!)");
        } catch (IllegalStateException e) {
            System.out.println("Voucher tidak sah: ditolak -> " + e.getMessage());
        }
    }
}