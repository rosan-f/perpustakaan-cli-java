package org.example.service;

import org.example.connection.ConnectionManager;
import org.example.entity.Anggota;
import org.example.entity.Buku;
import org.example.entity.Peminjaman;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PeminjamanService implements CrudService<Peminjaman> {
    private final ConnectionManager connectionManager;
    private final BukuService bukuService;
    private final AnggotaService anggotaService;

    public PeminjamanService(ConnectionManager connectionManager, BukuService bukuService, AnggotaService anggotaService) {
        this.connectionManager = connectionManager;
        this.bukuService = bukuService;
        this.anggotaService = anggotaService;
    }

    public void pinjamBuku(int idBuku, int idAnggota) {
        Buku buku = bukuService.getById(idBuku);
        if (buku == null) {
            System.out.println("Buku dengan ID " + idBuku + " tidak ditemukan.");
            return;
        }
        if (!buku.isTersedia()) {
            System.out.println("Buku \"" + buku.getJudul() + "\" sedang dipinjam!");
            return;
        }

        Anggota anggota = anggotaService.getById(idAnggota);
        if (anggota == null) {
            System.out.println("Anggota dengan ID " + idAnggota + " tidak ditemukan.");
            return;
        }

        String sql = "INSERT INTO peminjaman(id_buku, id_anggota, tanggal_pinjam, status) VALUES (?, ?, ?, 'dipinjam')";
        try (Connection conn = connectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, idBuku);
            stmt.setInt(2, idAnggota);
            stmt.setString(3, LocalDate.now().toString());
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int peminjamanId = generatedKeys.getInt(1);
                    System.out.println("Peminjaman berhasil. ID: " + peminjamanId);
                }
            }

            buku.setTersedia(false);
            bukuService.update(buku);

            System.out.println("Buku \"" + buku.getJudul() + "\" berhasil dipinjam oleh anggota \"" + anggota.getNama() + "\".");
        } catch (SQLException e) {
            System.err.println("Gagal meminjam buku: " + e.getMessage());
        }
    }

    public void kembalikanBuku(int idPeminjaman) {
        Peminjaman peminjaman = getById(idPeminjaman);
        if (peminjaman == null) {
            System.out.println("Peminjaman dengan ID " + idPeminjaman + " tidak ditemukan.");
            return;
        }
        if ("dikembalikan".equals(peminjaman.getStatus())) {
            System.out.println("Peminjaman ID " + idPeminjaman + " sudah dikembalikan.");
            return;
        }

        String sql = "UPDATE peminjaman SET tanggal_kembali = ?, status = 'dikembalikan' WHERE id = ?";
        try (Connection conn = connectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, LocalDate.now().toString());
            stmt.setInt(2, idPeminjaman);
            stmt.executeUpdate();

            Buku buku = bukuService.getById(peminjaman.getIdBuku());
            if (buku != null) {
                buku.setTersedia(true);
                bukuService.update(buku);
                System.out.println("Buku \"" + buku.getJudul() + "\" berhasil dikembalikan.");
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengembalikan buku: " + e.getMessage());
        }
    }

    @Override
    public void create(Peminjaman peminjaman) {
        pinjamBuku(peminjaman.getIdBuku(), peminjaman.getIdAnggota());
    }

    @Override
    public Peminjaman getById(int id) {
        String sql = "SELECT * FROM peminjaman WHERE id = ?";
        try (Connection conn = connectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return mapResultSetToPeminjaman(rs);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil peminjaman ID " + id + ": " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Peminjaman> getAll() {
        List<Peminjaman> list = new ArrayList<>();
        String sql = "SELECT * FROM peminjaman ORDER BY id DESC";
        try (Connection conn = connectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToPeminjaman(rs));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil daftar peminjaman: " + e.getMessage());
        }
        return list;
    }

    @Override
    public void update(Peminjaman peminjaman) {

    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM peminjaman WHERE id = ?";
        try (Connection conn = connectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Riwayat peminjaman ID " + id + " dihapus.");
        } catch (SQLException e) {
            System.err.println("Gagal menghapus peminjaman: " + e.getMessage());
        }
    }

    private Peminjaman mapResultSetToPeminjaman(ResultSet rs) throws SQLException {
        Peminjaman p = new Peminjaman();
        p.setId(rs.getInt("id"));
        p.setIdBuku(rs.getInt("id_buku"));
        p.setIdAnggota(rs.getInt("id_anggota"));

        String tglPinjamStr = rs.getString("tanggal_pinjam");
        if (tglPinjamStr != null && !tglPinjamStr.trim().isEmpty()) {
            try {
                p.setTanggalPinjam(LocalDate.parse(tglPinjamStr));
            } catch (Exception e) {
                p.setTanggalPinjam(LocalDate.now());
            }
        } else {
            p.setTanggalPinjam(LocalDate.now());
        }

        String tglKembaliStr = rs.getString("tanggal_kembali");
        if (tglKembaliStr != null && !tglKembaliStr.trim().isEmpty()) {
            try {
                p.setTanggalKembali(LocalDate.parse(tglKembaliStr));
            } catch (Exception e) {
                p.setTanggalKembali(null);
            }
        } else {
            p.setTanggalKembali(null);
        }

        p.setStatus(rs.getString("status"));
        return p;
    }
}