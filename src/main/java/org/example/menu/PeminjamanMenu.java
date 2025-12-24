package org.example.menu;

import org.example.service.AnggotaService;
import org.example.service.BukuService;
import org.example.service.PeminjamanService;
import org.example.entity.Peminjaman;

import java.util.List;

public class PeminjamanMenu extends BaseMenu {
    private final PeminjamanService peminjamanService;
    private final BukuService bukuService;
    private final AnggotaService anggotaService;

    public PeminjamanMenu(PeminjamanService peminjamanService, BukuService bukuService, AnggotaService anggotaService) {
        this.peminjamanService = peminjamanService;
        this.bukuService = bukuService;
        this.anggotaService = anggotaService;
    }

    @Override
    public void showMenu() {
        System.out.println("\n[ MENU PEMINJAMAN ]");
        System.out.println("1. Pinjam Buku");
        System.out.println("2. Kembalikan Buku");
        System.out.println("3. Lihat Riwayat Peminjaman");
        System.out.println("4. Kembali ke Menu Utama");
        System.out.print("Pilih: ");
    }

    @Override
    public void handleInput(int choice) {
        switch (choice) {
            case 1 -> pinjamBuku();
            case 2 -> kembalikanBuku();
            case 3 -> lihatRiwayat();
            case 4 -> {}
            default -> System.out.println("Peringatan: Pilih 1-4.");
        }
    }

    private void pinjamBuku() {
        System.out.print("ID Buku: ");
        int idBuku = Integer.parseInt(scanner.nextLine());
        System.out.print("ID Anggota: ");
        int idAnggota = Integer.parseInt(scanner.nextLine());

        peminjamanService.pinjamBuku(idBuku, idAnggota);
    }

    private void kembalikanBuku() {
        System.out.print("ID Peminjaman: ");
        int id = Integer.parseInt(scanner.nextLine());
        peminjamanService.kembalikanBuku(id);
    }

    private void lihatRiwayat() {
        List<Peminjaman> daftar = peminjamanService.getAll();
        if (daftar.isEmpty()) {
            System.out.println("\nBelum ada riwayat peminjaman.");
            return;
        }

        System.out.println("\nRiwayat Peminjaman:");
        for (Peminjaman p : daftar) {
            String tglKembali = p.getTanggalKembali() != null ?
                    p.getTanggalKembali().toString() : "Belum dikembalikan";
            System.out.println("ID: " + p.getId() +
                    " | Buku ID: " + p.getIdBuku() +
                    " | Anggota ID: " + p.getIdAnggota() +
                    " | Pinjam: " + p.getTanggalPinjam() +
                    " | Kembali: " + tglKembali +
                    " | Status: " + p.getStatus());
        }
    }
}