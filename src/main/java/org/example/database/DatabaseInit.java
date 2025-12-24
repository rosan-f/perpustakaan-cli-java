package org.example.database;

import org.example.connection.ConnectionManager;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseInit {
    private final ConnectionManager connectionManager;

    public DatabaseInit(ConnectionManager connectionManager) {
        this.connectionManager = connectionManager;
    }

    public void initialize() {
        String createBukuTable = """
            CREATE TABLE IF NOT EXISTS buku (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                judul TEXT NOT NULL,
                penulis TEXT NOT NULL,
                isbn TEXT UNIQUE NOT NULL,
                tersedia BOOLEAN NOT NULL DEFAULT 1
            );
            """;

        String createAnggotaTable = """
            CREATE TABLE IF NOT EXISTS anggota (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT NOT NULL,
                email TEXT UNIQUE NOT NULL,
                no_telepon TEXT NOT NULL
            );
            """;

        String createPeminjamanTable = """
            CREATE TABLE IF NOT EXISTS peminjaman (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                id_buku INTEGER NOT NULL,
                id_anggota INTEGER NOT NULL,
                tanggal_pinjam TEXT NOT NULL,
                tanggal_kembali TEXT,
                status TEXT NOT NULL DEFAULT 'dipinjam',
                FOREIGN KEY (id_buku) REFERENCES buku(id),
                FOREIGN KEY (id_anggota) REFERENCES anggota(id)
            );
            """;

        try (Connection conn = connectionManager.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(createBukuTable);
            stmt.execute(createAnggotaTable);
            stmt.execute(createPeminjamanTable);

            System.out.println("Tabel database berhasil dibuat/diperiksa.");
        } catch (SQLException e) {
            System.err.println("Gagal membuat tabel:");
            e.printStackTrace();
        }
    }
}