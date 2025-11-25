import java.io.*;
import java.util.Scanner;

public class RestoranApp {
    private static Menu menu = new Menu();
    private static Pesanan pesanan = new Pesanan();
    private static Scanner scanner = new Scanner(System.in);
    private static final String MENU_FILE = "menu.txt";
    private static final String STRUK_FILE = "struk.txt";
    private static final String PESANAN_FILE = "pesanan.txt";

    public static void main(String[] args) {
        loadMenu();

        boolean running = true;
        while (running) {
            System.out.println("\n=== MANAJEMEN RESTORAN ===");
            System.out.println("1. Tambah Item Menu");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Buat Pesanan");
            System.out.println("4. Tampilkan Struk & Bayar");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Konsumsi newline

            switch (choice) {
                case 1:
                    tambahItemMenu();
                    break;
                case 2:
                    menu.tampilkanMenu();
                    break;
                case 3:
                    buatPesanan();
                    break;
                case 4:
                    pesanan.strukPesanan();
                    saveStruk();
                    // Reset pesanan setelah pembayaran
                    pesanan = new Pesanan();
                    File pesananFile = new File(PESANAN_FILE);
                    if (pesananFile.exists()) {
                        pesananFile.delete();
                    }
                    break;
                case 5:
                    saveMenu();
                    running = false;
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static void tambahItemMenu() {
        System.out.println("\n--- Tambah Item Menu ---");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("3. Diskon");
        System.out.print("Pilih jenis item: ");
        int jenis = scanner.nextInt();
        scanner.nextLine(); // Konsumsi newline

        System.out.print("Nama Item: ");
        String nama = scanner.nextLine();

        if (jenis == 1) {
            System.out.print("Harga: ");
            double harga = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Jenis Makanan: ");
            String jenisMakanan = scanner.nextLine();
            menu.tambahMenu(new Makanan(nama, harga, jenisMakanan));
        } else if (jenis == 2) {
            System.out.print("Harga: ");
            double harga = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Jenis Minuman: ");
            String jenisMinuman = scanner.nextLine();
            menu.tambahMenu(new Minuman(nama, harga, jenisMinuman));
        } else if (jenis == 3) {
            System.out.print("Besar Diskon (%): ");
            double diskon = scanner.nextDouble();
            scanner.nextLine();
            menu.tambahMenu(new Diskon(nama, diskon));
        } else {
            System.out.println("Jenis item tidak valid.");
        }
        saveMenu();
    }

    private static void buatPesanan() {
        System.out.println("\n--- Buat Pesanan ---");
        menu.tampilkanMenu();
        System.out.print("Masukkan nama item yang ingin dipesan: ");
        String namaItem = scanner.nextLine();

        MenuItem itemDitemukan = null;
        for (MenuItem item : menu.getDaftarMenu()) {
            if (item.getNama().equalsIgnoreCase(namaItem)) {
                itemDitemukan = item;
                break;
            }
        }

        try {
            if (itemDitemukan != null) {
                pesanan.tambahPesanan(itemDitemukan);
                System.out.println("Item berhasil ditambahkan ke pesanan.");
            } else {
                throw new ItemNotFoundException("Item '" + namaItem + "' tidak ditemukan di menu.");
            }
        } catch (ItemNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        savePesananSementara();
    }

    private static void saveMenu() {
        if (menu.getDaftarMenu().isEmpty()) {
            return;
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(MENU_FILE))) {
            for (MenuItem item : menu.getDaftarMenu()) {
                if (item instanceof Makanan) {
                    writer.println("Makanan;" + item.getNama() + ";" + item.getHarga() + ";"
                            + ((Makanan) item).getJenisMakanan());
                } else if (item instanceof Minuman) {
                    writer.println("Minuman;" + item.getNama() + ";" + item.getHarga() + ";"
                            + ((Minuman) item).getJenisMinuman());
                } else if (item instanceof Diskon) {
                    writer.println("Diskon;" + item.getNama() + ";" + ((Diskon) item).getDiskon());
                }
            }
            System.out.println("Menu berhasil disimpan.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    private static void loadMenu() {
        File file = new File(MENU_FILE);
        if (!file.exists())
            return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts[0].equals("Makanan")) {
                    menu.tambahMenu(new Makanan(parts[1], Double.parseDouble(parts[2]), parts[3]));
                } else if (parts[0].equals("Minuman")) {
                    menu.tambahMenu(new Minuman(parts[1], Double.parseDouble(parts[2]), parts[3]));
                } else if (parts[0].equals("Diskon")) {
                    menu.tambahMenu(new Diskon(parts[1], Double.parseDouble(parts[2])));
                }
            }
            System.out.println("Menu berhasil dimuat.");
        } catch (IOException e) {
            System.out.println("Gagal memuat menu: " + e.getMessage());
        }
    }

    private static void saveStruk() {
        if (pesanan.getDaftarPesanan().isEmpty()) {
            return;
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(STRUK_FILE, true))) {
            writer.println("=== STRUK PESANAN ===");
            for (MenuItem item : pesanan.getDaftarPesanan()) {
                if (item instanceof Diskon) {
                    writer.println("Diskon: " + item.getNama() + " (" + ((Diskon) item).getDiskon() + "%)");
                } else {
                    writer.println(item.getNama() + " - Rp " + item.getHarga());
                }
            }
            writer.println("---------------------");
            writer.println("Total Bayar: Rp " + pesanan.hitungTotal());
            writer.println("=====================\n");
            System.out.println("Struk berhasil disimpan ke " + STRUK_FILE);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }
    }

    private static void savePesananSementara() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PESANAN_FILE))) {
            writer.println("=== PESANAN SEMENTARA ===");
            for (MenuItem item : pesanan.getDaftarPesanan()) {
                if (item instanceof Diskon) {
                    writer.println("Diskon: " + item.getNama() + " (" + ((Diskon) item).getDiskon() + "%)");
                } else {
                    writer.println(item.getNama() + " - Rp " + item.getHarga());
                }
            }
            writer.println("-------------------------");
            writer.println("Total Sementara: Rp " + pesanan.hitungTotal());
        } catch (IOException e) {
            System.out.println("Gagal menyimpan pesanan sementara: " + e.getMessage());
        }
    }
}