// Main.java

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Menu menuRestoran = new Menu();
    private static Pesanan pesananPelanggan = new Pesanan();

    public static void main(String[] args) {
        int pilihan = 0;
        boolean running = true;

        while (running) {
            System.out.println("\n=== SISTEM MANAJEMEN RESTORAN MAS AMBA ===");
            System.out.println("1. Buat Pesanan");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Tambah Item Menu");
            System.out.println("4. Hapus Item Menu");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            try {
                String input = scanner.nextLine();
                pilihan = Integer.parseInt(input);

                switch (pilihan) {
                    case 1:
                        prosesPesanan();
                        pesananPelanggan.cetakStruk();
                        pesananPelanggan.simpanStrukKeFile();
                        pesananPelanggan = new Pesanan();
                        break;
                    case 2:
                        menuRestoran.tampilkanSemuaMenu();
                        break;
                    case 3:
                        tambahMenu();
                        menuRestoran.tampilkanSemuaMenu();
                        break;
                    case 4:
                        hapusMenu();
                        menuRestoran.tampilkanSemuaMenu();
                        break;
                    case 5:
                        running = false;
                        System.out.println("Terima kasih telah menggunakan layanan kami.");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Masukkan angka yang valid!");
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            }
        }
    }

    private static void tambahMenu() {
        int jenis;

        while (true) {
            System.out.println("\nPilih Jenis Item:");
            System.out.println("1. Makanan");
            System.out.println("2. Minuman");
            System.out.println("3. Diskon");
            System.out.println("4. Batal");
            System.out.print("Pilihan: ");

            try {
                jenis = Integer.parseInt(scanner.nextLine());

                if (jenis < 1 || jenis > 4) {
                    System.out.println("Pilihan tidak valid. Coba lagi.");
                    continue;
                }

                break;
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka. Coba lagi.");
            }
        }

        if (jenis == 4) {
            System.out.println("Penambahan item dibatalkan.");
            return;
        }

        System.out.print("Nama Item: ");
        String nama = scanner.nextLine();

        if (jenis == 1 || jenis == 2) {
            double harga;

            while (true) {
                System.out.print("Harga: ");
                try {
                    harga = Double.parseDouble(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Harga harus berupa angka! Coba lagi.");
                }
            }

            if (jenis == 1) {
                System.out.print("Jenis Makanan: ");
                String jenisMakanan = scanner.nextLine();
                menuRestoran.tambahItem(new Makanan(nama, harga, jenisMakanan));
            } else {
                System.out.print("Jenis Minuman: ");
                String jenisMinuman = scanner.nextLine();
                menuRestoran.tambahItem(new Minuman(nama, harga, jenisMinuman));
            }
        } else if (jenis == 3) {
            double diskon;

            while (true) {
                System.out.print("Besar Potongan Diskon: ");
                try {
                    diskon = Double.parseDouble(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Diskon harus angka! Coba lagi.");
                }
            }

            menuRestoran.tambahItem(new Diskon(nama, diskon));
        }

        System.out.println("Item berhasil ditambahkan!");
    }

    private static void hapusMenu() {
        menuRestoran.tampilkanSemuaMenu();
        if (menuRestoran.getJumlahMenu() == 0)
            return;

        System.out.println("Masukkan nomor menu untuk dihapus:");
        System.out.print("Pilih No Menu: ");
        try {
            int noMenu = Integer.parseInt(scanner.nextLine());
            if (noMenu > 0 && noMenu <= menuRestoran.getJumlahMenu()) {
                menuRestoran.hapusItem(noMenu - 1);
                System.out.println("Item berhasil dihapus!");
            } else {
                System.out.println("Nomor menu tidak valid.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Masukkan nomor angka.");
        }
    }

    private static void prosesPesanan() {
        menuRestoran.tampilkanSemuaMenu();
        if (menuRestoran.getJumlahMenu() == 0)
            return;

        System.out.println("Masukkan nomor menu untuk dipesan (0 untuk selesai):");
        while (true) {
            System.out.print("Pilih No Menu: ");
            try {
                int noMenu = Integer.parseInt(scanner.nextLine());
                if (noMenu == 0)
                    break;

                MenuItem item = menuRestoran.getItem(noMenu - 1);
                if (item != null) {
                    pesananPelanggan.tambahPesanan(item);
                } else {
                    System.out.println("Menu tidak ditemukan.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Masukkan nomor angka.");
            }
        }
    }
}