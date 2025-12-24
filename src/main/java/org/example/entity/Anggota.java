package org.example.entity;

public class Anggota {
    private int id;
    private String nama;
    private String email;
    private String noTelepon;

    // Constructor
    public Anggota() {}

    public Anggota(String nama, String email, String noTelepon) {
        this.nama = nama;
        this.email = email;
        this.noTelepon = noTelepon;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNoTelepon() { return noTelepon; }
    public void setNoTelepon(String noTelepon) { this.noTelepon = noTelepon; }

    @Override
    public String toString() {
        return "Anggota{" +
                "id=" + id +
                ", nama='" + nama + '\'' +
                ", email='" + email + '\'' +
                ", noTelepon='" + noTelepon + '\'' +
                '}';
    }
}