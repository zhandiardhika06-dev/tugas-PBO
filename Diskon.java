public class Diskon extends MenuItem {
    private double diskon;

    public Diskon(String nama, double diskon) {
        super(nama, 0, "Diskon"); // Harga 0 karena ini adalah diskon
        this.diskon = diskon;
    }

    public double getDiskon() {
        return diskon;
    }

    public void setDiskon(double diskon) {
        this.diskon = diskon;
    }

    @Override
    public void tampilMenu() {
        System.out.println("Nama Promo: " + getNama());
        System.out.println("Besar Diskon: " + diskon + "%");
        System.out.println("Kategori: " + getKategori());
        System.out.println("-------------------------");
    }
}
