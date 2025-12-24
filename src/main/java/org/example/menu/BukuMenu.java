package org.example.menu;

import org.example.entity.Buku;
import java.util.List;
import org.example.service.BukuService;
import java.util.List;


public class BukuMenu extends BaseMenu {
    private final BukuService bukuService;

    public BukuMenu(BukuService bukuService) {
        this.bukuService = bukuService;
    }

    @Override
    public void showMenu() {
        System.out.println("\n == MENU BUKU ==");
        System.out.println("1. Tambah Buku");
        System.out.println("2. Lihat Semua Buku");
        System.out.println("3. Hapus Buku");
        System.out.println("4. Kembali ke Menu Utama");
        System.out.print("Pilih: ");
    }

    @Override
    public void handleInput(int choice) {
        switch (choice) {
            case 1 -> tambahBuku();
            case 2 -> lihatSemuaBuku();
            case 3 -> hapusBuku();
            case 4 -> {
                return;
            }
            default -> System.out.println(" Pilihan tidak valid.");
        }
    }

    private void tambahBuku() {
        System.out.print("Judul: ");
        String judul = scanner.nextLine();
        System.out.print("Penulis: ");
        String penulis = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        Buku buku = new Buku(judul, penulis, isbn);
        bukuService.create(buku);
    }

    private void lihatSemuaBuku() {
        List<Buku> daftar = bukuService.getAll();


        if (daftar.isEmpty()) {
            System.out.println("\nBelum ada buku terdaftar.");
            return;
        }

        System.out.println("\nDaftar Buku:");
        for (Buku b : daftar) {
            String status = b.isTersedia() ? "Tersedia" : "Dipinjam";
            System.out.println("ID: " + b.getId() +
                    " | Judul: " + b.getJudul() +
                    " | Penulis: " + b.getPenulis() +
                    " | ISBN: " + b.getIsbn() +
                    " | Status: " + status);
        }
    }

    private void hapusBuku() {
        System.out.print("Masukkan ID Buku yang akan dihapus: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Buku buku = bukuService.getById(id);
            if (buku == null) {
                System.out.println("Buku dengan ID " + id + " tidak ditemukan.");
                return;
            }
            if (!buku.isTersedia()) {
                System.out.println("Buku \"" + buku.getJudul() + "\" sedang dipinjam! Tidak bisa dihapus.");
                return;
            }
            bukuService.delete(id);
        } catch (NumberFormatException e) {
            System.out.println("ID harus berupa angka.");
        }
    }
}