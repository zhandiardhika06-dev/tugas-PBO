import java.util.ArrayList;

public class Pesanan {
    private ArrayList<MenuItem> daftarPesanan;

    public Pesanan() {
        this.daftarPesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        daftarPesanan.add(item);
    }

    public ArrayList<MenuItem> getDaftarPesanan() {
        return daftarPesanan;
    }

    public double hitungTotal() {
        double total = 0;
        double totalDiskon = 0;

        for (MenuItem item : daftarPesanan) {
            if (item instanceof Diskon) {
                // Asumsikan diskon adalah persentase yang diterapkan pada total sejauh ini atau
                // diakumulasikan
                // Namun, biasanya diskon diterapkan di akhir.
                // Mari asumsikan item Diskon menyimpan nilai persentase (misal: 10 untuk 10%)
                // Dan kita menerapkan diskon maksimal yang ditemukan atau menjumlahkannya?
                // Persyaratan mengatakan "Diskon... digunakan untuk menerapkan diskon khusus
                // pada
                // menu".
                // Mari akumulasikan persentase diskon.
                totalDiskon += ((Diskon) item).getDiskon();
            } else {
                total += item.getHarga();
            }
        }

        if (totalDiskon > 0) {
            double discountAmount = total * (totalDiskon / 100);
            total -= discountAmount;
        }

        return total;
    }

    public void strukPesanan() {
        System.out.println("=== STRUK PESANAN ===");
        for (MenuItem item : daftarPesanan) {
            if (item instanceof Diskon) {
                System.out.println("Diskon: " + item.getNama() + " (" + ((Diskon) item).getDiskon() + "%)");
            } else {
                System.out.println(item.getNama() + " - Rp " + item.getHarga());
            }
        }
        System.out.println("---------------------");
        System.out.println("Total Bayar: Rp " + hitungTotal());
    }
}
