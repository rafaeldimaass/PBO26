# LAPORAN JOBSHEET 13
## Langkah 1 (Membuat Database dan Tabel)
### Skrip dbperpus.sql
```sql
-- Pertemuan 13: database perpustakaan mini (MySQL / MariaDB bawaan XAMPP)
CREATE DATABASE IF NOT EXISTS dbperpus CHARACTER SET utf8mb4;
USE dbperpus;

DROP TABLE IF EXISTS buku;
DROP TABLE IF EXISTS kategori;

CREATE TABLE kategori (
    idkategori INT AUTO_INCREMENT PRIMARY KEY,
    nama       VARCHAR(100) NOT NULL,
    keterangan VARCHAR(255) NOT NULL DEFAULT ''
) ENGINE=InnoDB;

CREATE TABLE buku (
    idbuku     INT AUTO_INCREMENT PRIMARY KEY,
    idkategori INT NOT NULL,
    judul      VARCHAR(200) NOT NULL,
    penerbit   VARCHAR(100) NOT NULL DEFAULT '',
    penulis    VARCHAR(100) NOT NULL DEFAULT '',
    FOREIGN KEY (idkategori) REFERENCES kategori (idkategori)
) ENGINE=InnoDB;

INSERT INTO kategori (nama, keterangan) VALUES
    ('Novel', 'Koleksi buku novel'),
    ('Referensi', 'Buku referensi ilmiah'),
    ('Komik', 'Komik anak-anak');

INSERT INTO buku (idkategori, judul, penerbit, penulis) VALUES
    (1, 'Timun Mas', 'Elex Media', 'Bang Supit'),
    (2, 'Aljabar Linier', 'Springer', 'Alex Baldwin'),
    (1, 'Bintang Terang', 'Erlangga', 'Mat Sewoot');
```
### Query JOIN
```sql
SELECT b.judul, k.nama FROM buku b JOIN kategori k ON b.idkategori = k.idkategori;
```
### Output
```
+----------------+-----------+
| judul          | nama      |
+----------------+-----------+
| Timun Mas      | Novel     |
| Aljabar Linier | Referensi |
| Bintang Terang | Novel     |
+----------------+-----------+
```
## Langkah 2 (Menghubungkan Java ke MySQL)
### Class DBHelper
```java
package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBHelper {
    private static final String URL = "jdbc:mysql://localhost:3306/dbperpus";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
```
### Class TestKoneksi
```java
package frontend;

import backend.DBHelper;
import java.sql.Connection;
import java.sql.SQLException;

public class TestKoneksi {
    public static void main(String[] args) {
        try (Connection con = DBHelper.getConnection()) {
            System.out.println("Koneksi berhasil ke database: " + con.getCatalog());
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
    }
}
```
### Output
```
Koneksi berhasil ke database: dbperpus
```
## Langkah 3-4 (Membaca dan Menulis Data Kategori)
### Class Kategori
```java
package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Kategori {
    private int idkategori;
    private String nama;
    private String keterangan;

    public Kategori() {
    }

    public Kategori(String nama, String keterangan) {
        this.nama = nama;
        this.keterangan = keterangan;
    }

    public int getIdkategori() {
        return idkategori;
    }

    public void setIdkategori(int idkategori) {
        this.idkategori = idkategori;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    // Dipakai JComboBox untuk mencocokkan item yang terpilih (dua kategori sama bila id-nya sama).
    @Override
    public boolean equals(Object obj) {
        return obj instanceof Kategori k && k.idkategori == idkategori;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idkategori);
    }

    // Mengubah satu baris hasil query menjadi satu objek Kategori.
    private static Kategori fromRow(ResultSet rs) throws SQLException {
        Kategori k = new Kategori(rs.getString("nama"), rs.getString("keterangan"));
        k.idkategori = rs.getInt("idkategori");
        return k;
    }

    public Kategori getById(int id) {
        String sql = "SELECT idkategori, nama, keterangan FROM kategori WHERE idkategori = ?";
        try (Connection con = DBHelper.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return fromRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal membaca kategori", e);
        }
        return new Kategori();
    }

    public ArrayList<Kategori> getAll() {
        return query("SELECT idkategori, nama, keterangan FROM kategori ORDER BY idkategori");
    }

    public ArrayList<Kategori> search(String keyword) {
        String sql = "SELECT idkategori, nama, keterangan FROM kategori "
                + "WHERE nama LIKE ? OR keterangan LIKE ? ORDER BY idkategori";
        String like = "%" + keyword + "%";
        return query(sql, like, like);
    }

    // Menjalankan SELECT dengan parameter teks (bila ada) untuk tanda tanya (?) pada query.
    private ArrayList<Kategori> query(String sql, String... params) {
        ArrayList<Kategori> list = new ArrayList<>();
        try (Connection con = DBHelper.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(fromRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal membaca kategori", e);
        }
        return list;
    }

    // id 0 = tambah (INSERT), selain itu = ubah (UPDATE).
    public void save() {
        try (Connection con = DBHelper.getConnection()) {
            if (idkategori == 0) {
                String sql = "INSERT INTO kategori (nama, keterangan) VALUES (?, ?)";
                try (PreparedStatement ps = con.prepareStatement(sql,
                        Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, nama);
                    ps.setString(2, keterangan);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) {
                            idkategori = keys.getInt(1);
                        }
                    }
                }
            } else {
                String sql = "UPDATE kategori SET nama = ?, keterangan = ? WHERE idkategori = ?";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, nama);
                    ps.setString(2, keterangan);
                    ps.setInt(3, idkategori);
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menyimpan kategori", e);
        }
    }

    public void delete() {
        String sql = "DELETE FROM kategori WHERE idkategori = ?";
        try (Connection con = DBHelper.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idkategori);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus kategori", e);
        }
    }

    @Override
    public String toString() {
        return nama;
    }
}
```
### Output TestBackend
```
1 Novel
2 Referensi
3 Komik
Timun Mas - Novel
```
### * Hasilnya sama dengan Pertemuan 12, tetapi datanya sekarang berasal dari MySQL. TestBackend tidak diubah.
### FrmKategori setelah menyimpan Majalah dan Sci-fi's
- ![FrmKategori simpan](Dokumentasi/p13-kategori-simpan.png)
### * Setelah aplikasi ditutup dan dibuka lagi, Majalah dan Sci-fi's masih ada karena tersimpan di database.
## Langkah 5 (Menangani Error Database di GUI)
### Error saat menghapus Novel sebelum diberi try-catch
```
Exception in thread "main" java.lang.RuntimeException: Gagal menghapus kategori
Caused by: java.sql.SQLIntegrityConstraintViolationException: Cannot delete or update a parent row: a foreign key constraint fails (`dbperpus`.`buku`, CONSTRAINT `buku_ibfk_1` FOREIGN KEY (`idkategori`) REFERENCES `kategori` (`idkategori`))
```
### Perubahan btnHapusActionPerformed pada FrmKategori
```java
private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
    int row = tblKategori.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu.");
        return;
    }
    int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
    if (jawab != JOptionPane.YES_OPTION) {
        return;
    }
    int id = (int)tblKategori.getValueAt(row, 0);
    try {
        new Kategori().getById(id).delete();
    } catch (RuntimeException ex) {
        JOptionPane.showMessageDialog(this,
                "Kategori tidak dapat dihapus karena masih dipakai oleh data buku.");
        return;
    }
    kosongkanForm();
    tampilkanData();
}
```
### Output
### 1. Dialog saat menghapus Novel
- ![Dialog foreign key](Dokumentasi/p13-dialog-fk.png)
### 2. FrmKategori setelah menghapus Komik
- ![FrmKategori hapus](Dokumentasi/p13-kategori-hapus.png)
### * Novel tetap ada karena masih dipakai buku Timun Mas dan Bintang Terang. Komik berhasil dihapus karena tidak dipakai buku mana pun.

## TUGAS
### 1. Buku ke Database
### Class Buku
```java
package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Buku {
    private static final String SELECT = "SELECT b.idbuku, b.judul, b.penerbit, b.penulis, "
            + "k.idkategori, k.nama, k.keterangan "
            + "FROM buku b JOIN kategori k ON b.idkategori = k.idkategori ";

    private int idbuku;
    private Kategori kategori = new Kategori();
    private String judul;
    private String penerbit;
    private String penulis;

    public Buku() {
    }

    public Buku(Kategori kategori, String judul, String penerbit, String penulis) {
        this.kategori = kategori;
        this.judul = judul;
        this.penerbit = penerbit;
        this.penulis = penulis;
    }

    public int getIdbuku() {
        return idbuku;
    }

    public void setIdbuku(int idbuku) {
        this.idbuku = idbuku;
    }

    public Kategori getKategori() {
        return kategori;
    }

    public void setKategori(Kategori kategori) {
        this.kategori = kategori;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    // Mengubah satu baris hasil JOIN menjadi objek Buku beserta objek Kategori-nya.
    private static Buku fromRow(ResultSet rs) throws SQLException {
        Kategori k = new Kategori(rs.getString("nama"), rs.getString("keterangan"));
        k.setIdkategori(rs.getInt("idkategori"));
        Buku b = new Buku(k, rs.getString("judul"), rs.getString("penerbit"), rs.getString("penulis"));
        b.idbuku = rs.getInt("idbuku");
        return b;
    }

    public Buku getById(int id) {
        try (Connection con = DBHelper.getConnection();
                PreparedStatement ps = con.prepareStatement(SELECT + "WHERE b.idbuku = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return fromRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal membaca buku", e);
        }
        return new Buku();
    }

    public ArrayList<Buku> getAll() {
        return query(SELECT + "ORDER BY b.idbuku");
    }

    public ArrayList<Buku> search(String keyword) {
        String like = "%" + keyword + "%";
        return query(SELECT + "WHERE b.judul LIKE ? OR b.penerbit LIKE ? OR b.penulis LIKE ? "
                + "ORDER BY b.idbuku", like, like, like);
    }

    // Menjalankan SELECT dengan parameter teks (bila ada) untuk tanda tanya (?) pada query.
    private ArrayList<Buku> query(String sql, String... params) {
        ArrayList<Buku> list = new ArrayList<>();
        try (Connection con = DBHelper.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(fromRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal membaca buku", e);
        }
        return list;
    }

    // id 0 = tambah (INSERT), selain itu = ubah (UPDATE).
    public void save() {
        try (Connection con = DBHelper.getConnection()) {
            if (idbuku == 0) {
                String sql = "INSERT INTO buku (idkategori, judul, penerbit, penulis) VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(sql,
                        Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, kategori.getIdkategori());
                    ps.setString(2, judul);
                    ps.setString(3, penerbit);
                    ps.setString(4, penulis);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) {
                            idbuku = keys.getInt(1);
                        }
                    }
                }
            } else {
                String sql = "UPDATE buku SET idkategori = ?, judul = ?, penerbit = ?, penulis = ? "
                        + "WHERE idbuku = ?";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, kategori.getIdkategori());
                    ps.setString(2, judul);
                    ps.setString(3, penerbit);
                    ps.setString(4, penulis);
                    ps.setInt(5, idbuku);
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menyimpan buku", e);
        }
    }

    public void delete() {
        String sql = "DELETE FROM buku WHERE idbuku = ?";
        try (Connection con = DBHelper.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idbuku);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus buku", e);
        }
    }
}
```
### * FrmBuku dan TestBackend tidak diubah. FrmBuku memakai berkas dari folder `cadangan-pertemuan-12`.
### Output
### FrmBuku saat dibuka
- ![FrmBuku awal](Dokumentasi/p13-buku-awal.png)
### Setelah menambah buku Pemrograman Java
- ![FrmBuku tambah](Dokumentasi/p13-buku-tambah.png)
### Setelah aplikasi dibuka lagi dan kategori buku diubah menjadi Komik
- ![FrmBuku ubah](Dokumentasi/p13-buku-ubah.png)
### * Buku juga berhasil dicari dan dihapus, dan setelah dihapus datanya hilang dari tabel `buku`.
### 2. Pertanyaan
### a) Mengapa query ditulis dengan ? dan apa yang terjadi pada Sci-fi's bila SQL dirakit dengan sambungan teks?
### * Dengan `?`, nilai dikirim terpisah dari perintah SQL sehingga selalu dianggap data dan aman dari SQL injection. Bila disambung sebagai teks, tanda petik pada `Sci-fi's` menutup string SQL terlalu cepat sehingga perintahnya rusak. Saat dicoba, muncul pesan:
```
You have an error in your SQL syntax; check the manual that corresponds to your MySQL server version for the right syntax to use near 's', '')' at line 1
```
### b) Konsep OOP apa yang membuat FrmKategori hampir tidak berubah? Di mana kontraknya ditulis?
### * Abstraction dan information hiding. Form hanya tahu apa yang dilakukan method, bukan caranya. Kontraknya ada pada deklarasi method public di class Kategori: `getAll()`, `getById(int)`, `search(String)`, `save()`, dan `delete()`, yang nama, parameter, dan tipe kembaliannya tidak berubah.
### c) Sebutkan satu kelebihan dan satu kekurangan DBHelper.getConnection() yang membuka koneksi baru setiap operasi!
### * Kelebihannya sederhana dan aman, karena setiap koneksi langsung ditutup oleh try-with-resources sehingga tidak bocor. Kekurangannya lebih lambat, karena setiap operasi harus menyambung ulang ke MySQL. Untuk aplikasi besar biasanya dipakai connection pool.
