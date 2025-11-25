public class Minuman extends MenuItem {
    private String jenisMinuman;

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() {
        return jenisMinuman;
    }

    public void setJenisMinuman(String jenisMinuman) {
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    public void tampilMenu() {
        System.out.println("Nama: " + getNama());
        System.out.println("Harga: Rp " + getHarga());
        System.out.println("Kategori: " + getKategori());
        System.out.println("Jenis Minuman: " + jenisMinuman);
        System.out.println("-------------------------");
    }
}
