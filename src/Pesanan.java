// Pesanan.java

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

class Pesanan {
    private ArrayList<MenuItem> keranjangPesanan;

    public Pesanan() {
        this.keranjangPesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        keranjangPesanan.add(item);
        System.out.println(item.getNama() + " ditambahkan ke pesanan.");
    }

    public double hitungTotalHarga() {
        double total = 0;
        for (MenuItem item : keranjangPesanan) {
            if (!(item instanceof Diskon)) {
                total += item.getHarga();
            }
        }
        return total;
    }

    public double hitungPotonganPerDiskon(double persenDiskon) {
        double totalHarga = hitungTotalHarga();
        return totalHarga * (persenDiskon / 100);
    }

    public void cetakStruk() {
        System.out.println("\n=== STRUK PESANAN ===");

        double totalHarga = hitungTotalHarga();
        double totalPotongan = 0;

        for (MenuItem item : keranjangPesanan) {
            if (item instanceof Diskon) {
                double persen = ((Diskon) item).getPersenDiskon();
                double potongan = hitungPotonganPerDiskon(persen);
                totalPotongan += potongan;

                System.out.printf("%-20s : -%.0f%%  (Rp %.2f)\n",
                        item.getNama(), persen, potongan);

            } else {
                System.out.printf("%-20s :  Rp %.2f%n", item.getNama(), item.getHarga());
            }
        }

        System.out.println("-----------------------------");
        System.out.printf("TOTAL POTONGAN       :  Rp %.2f%n", totalPotongan);
        System.out.printf("TOTAL BAYAR          :  Rp %.2f%n", totalHarga - totalPotongan);
        System.out.println("=============================");
    }

    public void simpanStrukKeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("struk.txt"))) {

            writer.write("=== STRUK PESANAN ===\n");

            double totalHarga = hitungTotalHarga();
            double totalPotongan = 0;

            for (MenuItem item : keranjangPesanan) {
                if (item instanceof Diskon) {
                    double persen = ((Diskon) item).getPersenDiskon();
                    double potongan = hitungPotonganPerDiskon(persen);
                    totalPotongan += potongan;

                    writer.write(String.format("%-20s : -%.0f%%  (Rp %.2f)\n",
                            item.getNama(), persen, potongan));

                } else {
                    writer.write(String.format("%-20s :  Rp %.2f\n",
                            item.getNama(), item.getHarga()));
                }
            }

            writer.write("-----------------------------\n");
            writer.write(String.format("TOTAL POTONGAN       :  Rp %.2f\n", totalPotongan));
            writer.write(String.format("TOTAL BAYAR          :  Rp %.2f\n", totalHarga - totalPotongan));
            writer.write("=============================\n");

            System.out.println("Struk berhasil disimpan ke 'struk.txt'");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }
    }
}
