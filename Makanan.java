public class Makanan extends MenuItem {
    private String jenisMakanan;

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    public void setJenisMakanan(String jenisMakanan) {
        this.jenisMakanan = jenisMakanan;
    }

    @Override
    public void tampilMenu() {
        System.out.println("Nama: " + getNama());
        System.out.println("Harga: Rp " + getHarga());
        System.out.println("Kategori: " + getKategori());
        System.out.println("Jenis Makanan: " + jenisMakanan);
        System.out.println("-------------------------");
    }
}
