package org.example;

import org.example.connection.ConnectionManager;
import org.example.connection.SQLiteConnectionManager;
import org.example.database.DatabaseInit;
import org.example.menu.*;
import org.example.service.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ConnectionManager db = new SQLiteConnectionManager();
        new DatabaseInit(db).initialize();

        BukuService bukuService = new BukuService(db);
        AnggotaService anggotaService = new AnggotaService(db);
        PeminjamanService peminjamanService = new PeminjamanService(db, bukuService, anggotaService);
        BukuMenu bukuMenu = new BukuMenu(bukuService);

        AnggotaMenu anggotaMenu = new AnggotaMenu(anggotaService);
        PeminjamanMenu peminjamanMenu = new PeminjamanMenu(peminjamanService, bukuService, anggotaService);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MENU UTAMA PERPUSTAKAAN ===");
            System.out.println("1. Kelola Buku");
            System.out.println("2. Kelola Anggota");
            System.out.println("3. Pinjam & Kembali");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> menuLoop(bukuMenu, scanner);
                case 2 -> menuLoop(anggotaMenu, scanner);
                case 3 -> menuLoop(peminjamanMenu, scanner);
                case 0 -> {
                    System.out.println("Terima kasih telah menggunakan Aplikasi Perpustakaan CLI!");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }

    private static void menuLoop(BaseMenu menu, Scanner scanner) {
        while (true) {
            menu.showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (menu instanceof BukuMenu && choice == 4) {
                break;
            }
            if (menu instanceof AnggotaMenu && choice == 4) {
                break;
            }
            if (menu instanceof PeminjamanMenu && choice == 4) {
                break;
            }

            menu.handleInput(choice);
        }
    }
}