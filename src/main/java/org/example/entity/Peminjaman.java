package org.example.entity;

import java.time.LocalDate;

public class Peminjaman {
    private int id;
    private int idBuku;
    private int idAnggota;
    private LocalDate tanggalPinjam;
    private LocalDate tanggalKembali;
    private String status;

    public Peminjaman() {}

    public Peminjaman(int idBuku, int idAnggota) {
        this.idBuku = idBuku;
        this.idAnggota = idAnggota;
        this.tanggalPinjam = LocalDate.now();
        this.status = "dipinjam";
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdBuku() { return idBuku; }
    public void setIdBuku(int idBuku) { this.idBuku = idBuku; }

    public int getIdAnggota() { return idAnggota; }
    public void setIdAnggota(int idAnggota) { this.idAnggota = idAnggota; }

    public LocalDate getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(LocalDate tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }

    public LocalDate getTanggalKembali() { return tanggalKembali; }
    public void setTanggalKembali(LocalDate tanggalKembali) { this.tanggalKembali = tanggalKembali; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Peminjaman{" +
                "id=" + id +
                ", idBuku=" + idBuku +
                ", idAnggota=" + idAnggota +
                ", tanggalPinjam=" + tanggalPinjam +
                ", tanggalKembali=" + tanggalKembali +
                ", status='" + status + '\'' +
                '}';
    }
}