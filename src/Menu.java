// Menu.java

import java.io.*;
import java.util.ArrayList;

public class Menu {
    private ArrayList<MenuItem> daftarMenu;
    private final String namaFile = "menu.txt";

    public Menu() {
        daftarMenu = new ArrayList<>();
        muatMenuDariFile();
    }

    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
        simpanMenuKeFile();
    }

    public void hapusItem(int index) {
        if (index >= 0 && index < daftarMenu.size()) {
            daftarMenu.remove(index);
            simpanMenuKeFile();
        }
    }

    public void hapusItem(String nama) {
        MenuItem itemDihapus = null;

        for (MenuItem item : daftarMenu) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                itemDihapus = item;
                break;
            }
        }

        if (itemDihapus != null) {
            daftarMenu.remove(itemDihapus);
            simpanMenuKeFile();
        }
    }

    public void tampilkanSemuaMenu() {
        System.out.println("\n=== DAFTAR MENU RESTORAN ===");
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu belum tersedia.");
        } else {
            for (int i = 0; i < daftarMenu.size(); i++) {
                System.out.print((i + 1) + ". ");
                daftarMenu.get(i).tampilMenu();
            }
        }
        System.out.println("============================");
    }

    public MenuItem getItem(int index) {
        if (index >= 0 && index < daftarMenu.size()) {
            return daftarMenu.get(index);
        }
        return null;
    }

    public int getJumlahMenu() {
        return daftarMenu.size();
    }

    private void simpanMenuKeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            for (MenuItem item : daftarMenu) {
                String line = "";
                if (item instanceof Makanan) {
                    line = "Makanan;" + item.getNama() + ";" + item.getHarga() + ";"
                            + ((Makanan) item).getJenisMakanan();
                } else if (item instanceof Minuman) {
                    line = "Minuman;" + item.getNama() + ";" + item.getHarga() + ";"
                            + ((Minuman) item).getJenisMinuman();
                } else if (item instanceof Diskon) {
                    line = "Diskon;" + item.getNama() + ";" + ((Diskon) item).getPersenDiskon();
                }
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    private void muatMenuDariFile() {
        File file = new File(namaFile);
        if (!file.exists())
            return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts[0].equals("Makanan")) {
                    daftarMenu.add(new Makanan(parts[1], Double.parseDouble(parts[2]), parts[3]));
                } else if (parts[0].equals("Minuman")) {
                    daftarMenu.add(new Minuman(parts[1], Double.parseDouble(parts[2]), parts[3]));
                } else if (parts[0].equals("Diskon")) {
                    daftarMenu.add(new Diskon(parts[1], Double.parseDouble(parts[2])));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Gagal memuat menu: " + e.getMessage());
        }
    }
}