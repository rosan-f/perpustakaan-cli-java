package org.example.menu;

import org.example.entity.Anggota;
import org. example.service.AnggotaService;
import java.util.List;

public class AnggotaMenu extends BaseMenu {
    private final AnggotaService anggotaService;

    public AnggotaMenu(AnggotaService anggotaService) {
        this.anggotaService = anggotaService;
    }

    @Override
    public void showMenu() {
        System.out.println("\n == MENU ANGGOTA == ");
        System.out.println("1. Tambah Anggota");
        System.out.println("2. Lihat Semua Anggota");
        System.out.println("3. Hapus Anggota");
        System.out.println("4. Kembali ke Menu Utama");
        System.out.print("Pilih: ");
    }

    @Override
    public void handleInput(int choice) {
        switch (choice) {
            case 1 -> tambahAnggota();
            case 2 -> lihatSemuaAnggota();
            case 3 -> hapusAnggota();
            case 4 -> {}
            default -> System.out.println("Pilihan tidak valid.");
        }
    }

    private void tambahAnggota() {
        System.out.print("Nama: ");
        String nama = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("No Telepon: ");
        String noTelepon = scanner.nextLine();

        Anggota anggota = new Anggota(nama, email, noTelepon);
        anggotaService.create(anggota);
    }
    private void lihatSemuaAnggota() {
        List<Anggota> daftar = anggotaService.getAll();

        if (daftar.isEmpty()) {
            System.out.println("\nBelum ada anggota terdaftar.");
            return;
        }

        System.out.println("\nDaftar Anggota:");
        for (Anggota a : daftar) {
            System.out.println("ID: " + a.getId() +
                    " | Nama: " + a.getNama() +
                    " | Email: " + a.getEmail() +
                    " | Telepon: " + a.getNoTelepon());
        }
    }

    private void hapusAnggota() {
        System.out.print("Masukkan ID Anggota yang akan dihapus: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Anggota anggota = anggotaService.getById(id);
            if (anggota == null) {
                System.out.println("Anggota dengan ID " + id + " tidak ditemukan.");
                return;
            }

            anggotaService.delete(id);
        } catch (NumberFormatException e) {
            System.out.println("ID harus berupa angka.");
        }
    }
}