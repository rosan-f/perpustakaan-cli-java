package org.example.service;

import org.example.connection.ConnectionManager;
import org.example.entity.Buku;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BukuService implements CrudService<Buku> {
    private final ConnectionManager connectionManager;

    public BukuService(ConnectionManager connectionManager) {
        this.connectionManager = connectionManager;
    }

    @Override
    public void create(Buku buku) {
        String sql = "INSERT INTO buku(judul, penulis, isbn, tersedia) VALUES (?, ?, ?, ?)";
        try (Connection conn = connectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, buku.getJudul());
            stmt.setString(2, buku.getPenulis());
            stmt.setString(3, buku.getIsbn());
            stmt.setBoolean(4, buku.isTersedia());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    buku.setId(rs.getInt(1));
                }
            }
            System.out.println("✅ Buku berhasil ditambahkan: " + buku.getJudul());
        } catch (SQLException e) {
            System.err.println("❌ Gagal menambah buku: " + e.getMessage());
        }
    }

    @Override
    public Buku getById(int id) {
        String sql = "SELECT * FROM buku WHERE id = ?";
        try (Connection conn = connectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToBuku(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Gagal ambil buku: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Buku> getAll() {
        List<Buku> bukuList = new ArrayList<>();
        String sql = "SELECT * FROM buku";
        try (Connection conn = connectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                bukuList.add(mapResultSetToBuku(rs));
            }
        } catch (SQLException e) {
            System.err.println("Gagal ambil daftar buku: " + e.getMessage());
        }
        return bukuList;
    }



    @Override
    public void delete(int id) {
        String sql = "DELETE FROM buku WHERE id = ?";
        try (Connection conn = connectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Buku dengan ID " + id + " berhasil dihapus.");
        } catch (SQLException e) {
            System.err.println("Gagal hapus buku: " + e.getMessage());
        }
    }

    // Helper: konversi ResultSet → Buku
    private Buku mapResultSetToBuku(ResultSet rs) throws SQLException {
        Buku buku = new Buku();
        buku.setId(rs.getInt("id"));
        buku.setJudul(rs.getString("judul"));
        buku.setPenulis(rs.getString("penulis"));
        buku.setIsbn(rs.getString("isbn"));
        buku.setTersedia(rs.getBoolean("tersedia"));
        return buku;
    }
}