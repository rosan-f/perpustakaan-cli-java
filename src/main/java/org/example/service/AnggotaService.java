package org.example.service;

import org.example.connection.ConnectionManager;
import org.example.entity.Anggota;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnggotaService implements CrudService<Anggota> {
    private final ConnectionManager connectionManager;

    public AnggotaService(ConnectionManager connectionManager) {
        this.connectionManager = connectionManager;
    }

    @Override
    public void create(Anggota anggota) {
        String sql = "INSERT INTO anggota(nama, email, no_telepon) VALUES (?, ?, ?)";
        try (Connection conn = connectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, anggota.getNama());
            stmt.setString(2, anggota.getEmail());
            stmt.setString(3, anggota.getNoTelepon());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    anggota.setId(rs.getInt(1));
                }
            }
            System.out.println("Anggota berhasil ditambahkan: " + anggota.getNama());
        } catch (SQLException e) {
            System.err.println("Gagal menambah anggota: " + e.getMessage());
        }
    }

    @Override
    public Anggota getById(int id) {
        String sql = "SELECT * FROM anggota WHERE id = ?";
        try (Connection conn = connectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToAnggota(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal ambil anggota: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Anggota> getAll() {
        List<Anggota> list = new ArrayList<>();
        String sql = "SELECT * FROM anggota";
        try (Connection conn = connectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToAnggota(rs));
            }
        } catch (SQLException e) {
            System.err.println("Gagal ambil daftar anggota: " + e.getMessage());
        }
        return list;
    }

    @Override
    public void update(Anggota anggota) {
        String sql = "UPDATE anggota SET nama = ?, email = ?, no_telepon = ? WHERE id = ?";
        try (Connection conn = connectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, anggota.getNama());
            stmt.setString(2, anggota.getEmail());
            stmt.setString(3, anggota.getNoTelepon());
            stmt.setInt(4, anggota.getId());

            stmt.executeUpdate();
            System.out.println("Anggota berhasil diupdate: " + anggota.getNama());
        } catch (SQLException e) {
            System.err.println("Gagal update anggota: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM anggota WHERE id = ?";
        try (Connection conn = connectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Anggota dengan ID " + id + " berhasil dihapus.");
        } catch (SQLException e) {
            System.err.println("Gagal hapus anggota: " + e.getMessage());
        }
    }

    private Anggota mapResultSetToAnggota(ResultSet rs) throws SQLException {
        Anggota a = new Anggota();
        a.setId(rs.getInt("id"));
        a.setNama(rs.getString("nama"));
        a.setEmail(rs.getString("email"));
        a.setNoTelepon(rs.getString("no_telepon"));
        return a;
    }
}