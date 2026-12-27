# LAPORAN JOBSHEET 12
## Langkah 1 (Proyek dan Backend)
### Class Kategori
```java
package backend;

import java.util.ArrayList;

public class Kategori {
    private static final ArrayList<Kategori> DATA = new ArrayList<>();
    private static int nextId = 1;

    static {
        new Kategori("Novel", "Koleksi buku novel").save();
        new Kategori("Referensi", "Buku referensi ilmiah").save();
        new Kategori("Komik", "Komik anak-anak").save();
    }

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

    private Kategori copy() {
        Kategori k = new Kategori(nama, keterangan);
        k.idkategori = idkategori;
        return k;
    }

    public Kategori getById(int id) {
        for (Kategori k : DATA) {
            if (k.idkategori == id) {
                return k.copy();
            }
        }
        return new Kategori();
    }

    public ArrayList<Kategori> getAll() {
        ArrayList<Kategori> list = new ArrayList<>();
        for (Kategori k : DATA) {
            list.add(k.copy());
        }
        return list;
    }

    public ArrayList<Kategori> search(String keyword) {
        String key = keyword.toLowerCase();
        ArrayList<Kategori> list = new ArrayList<>();
        for (Kategori k : DATA) {
            if (k.nama.toLowerCase().contains(key)
                    || k.keterangan.toLowerCase().contains(key)) {
                list.add(k.copy());
            }
        }
        return list;
    }

    public void save() {
        if (idkategori == 0) {
            idkategori = nextId++;
            DATA.add(copy());
            return;
        }
        for (int i = 0; i < DATA.size(); i++) {
            if (DATA.get(i).idkategori == idkategori) {
                DATA.set(i, copy());
                return;
            }
        }
    }

    public void delete() {
        DATA.removeIf(k -> k.idkategori == idkategori);
    }
}
```
### Class Buku
```java
package backend;

import java.util.ArrayList;

public class Buku {
    private static final ArrayList<Buku> DATA = new ArrayList<>();
    private static int nextId = 1;

    static {
        new Buku(new Kategori().getById(1), "Timun Mas", "Elex Media", "Bang Supit").save();
        new Buku(new Kategori().getById(2), "Aljabar Linier", "Springer", "Alex Baldwin").save();
        new Buku(new Kategori().getById(1), "Bintang Terang", "Erlangga", "Mat Sewoot").save();
    }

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

    // Salinan buku; kategori dibaca ulang dari Kategori (setara JOIN pada database).
    private Buku copy() {
        Buku b = new Buku(new Kategori().getById(kategori.getIdkategori()),
                judul, penerbit, penulis);
        b.idbuku = idbuku;
        return b;
    }

    public Buku getById(int id) {
        for (Buku b : DATA) {
            if (b.idbuku == id) {
                return b.copy();
            }
        }
        return new Buku();
    }

    public ArrayList<Buku> getAll() {
        ArrayList<Buku> list = new ArrayList<>();
        for (Buku b : DATA) {
            list.add(b.copy());
        }
        return list;
    }

    public ArrayList<Buku> search(String keyword) {
        String key = keyword.toLowerCase();
        ArrayList<Buku> list = new ArrayList<>();
        for (Buku b : DATA) {
            if (b.judul.toLowerCase().contains(key)
                    || b.penerbit.toLowerCase().contains(key)
                    || b.penulis.toLowerCase().contains(key)) {
                list.add(b.copy());
            }
        }
        return list;
    }

    public void save() {
        if (idbuku == 0) {
            idbuku = nextId++;
            DATA.add(copy());
            return;
        }
        for (int i = 0; i < DATA.size(); i++) {
            if (DATA.get(i).idbuku == idbuku) {
                DATA.set(i, copy());
                return;
            }
        }
    }

    public void delete() {
        DATA.removeIf(b -> b.idbuku == idbuku);
    }
}
```
### Class TestBackend
```java
package frontend;

import backend.*;

public class TestBackend {
    public static void main(String[] args) {
        for (Kategori k : new Kategori().getAll()) {
            System.out.println(k.getIdkategori() + " " + k.getNama());
        }
        Buku b = new Buku().getById(1);
        System.out.println(b.getJudul() + " - " + b.getKategori().getNama());
    }
}
```
### Output
```
1 Novel
2 Referensi
3 Komik
Timun Mas - Novel
```
## Langkah 2-5 (FrmKategori)
### * Tampilan form dirancang lewat Matisse, sehingga isi `initComponents()` dibuat otomatis oleh NetBeans dan tidak ditulis di laporan. Kode di bawah adalah bagian yang ditulis sendiri.
### Class FrmKategori
```java
package frontend;
import backend.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author rafaeldimass
 */
public class FrmKategori extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmKategori.class.getName());

    /**
     * Creates new form FrmKategori
     */
    public FrmKategori() {
        initComponents();
        setLocationRelativeTo(null);
        tampilkanData();
        kosongkanForm();
    }
    
    public void kosongkanForm() {
        txtIdKategori.setText("0");
        txtNama.setText("");
        txtKeterangan.setText("");
        txtNama.requestFocus();
    }
    public void tampilkan(ArrayList<Kategori> list) {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for(Kategori kat : list) {
            model.addRow(new Object[] {
                kat.getIdkategori(), kat.getNama(), kat.getKeterangan()
            });
        }
        tblKategori.setModel(model);
    }
    
    public void tampilkanData() {
        tampilkan(new Kategori().getAll());
    }
    
    // initComponents() dibuat otomatis oleh NetBeans

    private void txtIdKategoriActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void txtKeteranganActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori wajib diisi.");
            txtNama.requestFocus();
            return;
        }
        Kategori kat = new Kategori();
        kat.setIdkategori(Integer.parseInt(txtIdKategori.getText()));
        kat.setNama(nama);
        kat.setKeterangan(txtKeterangan.getText());
        kat.save();
        
        txtIdKategori.setText(String.valueOf(kat.getIdkategori()));
        tampilkanData();
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanForm();
        tblKategori.clearSelection();
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        tampilkan(new Kategori().search(txtCari.getText()));
    }

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void tblKategoriMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblKategori.getSelectedRow();
        if (row < 0) {
            return;
        }
        txtIdKategori.setText(tblKategori.getValueAt(row, 0).toString());
        txtNama.setText(tblKategori.getValueAt(row, 1).toString());
        txtKeterangan.setText(tblKategori.getValueAt(row, 2).toString());
    }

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
        new Kategori().getById(id).delete();
        kosongkanForm();
        tampilkanData();
    }

}
```
### Output
### 1. FrmKategori saat dibuka (Langkah 3)
- ![FrmKategori awal](Dokumentasi/p12-kategori-awal.png)
### 2. Setelah menyimpan Majalah dan Sci-fi's (Langkah 4)
- ![FrmKategori simpan](Dokumentasi/p12-kategori-simpan.png)
### * Dengan Nama kosong, muncul dialog "Nama kategori wajib diisi." dan tabel tidak berubah.
### * Pencarian `novel` hanya menampilkan baris Novel (Langkah 5).

## TUGAS
### 1. FrmBuku
### Tambahan toString() di Class Kategori
```java
@Override
public String toString() {
    return nama;
}
```
### Class FrmBuku
### * FrmBuku memakai berkas dari folder `cadangan-pertemuan-12` pada starter Pertemuan 13.
```java
package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmBuku extends javax.swing.JFrame {

    public FrmBuku() {
        initComponents();
        setLocationRelativeTo(null);
        tampilkanCmbKategori();
        tampilkanData();
        kosongkanForm();
    }

    @SuppressWarnings("unchecked")
    public void tampilkanCmbKategori() {
        cmbKategori.setModel(new DefaultComboBoxModel(new Kategori().getAll().toArray()));
    }

    public void kosongkanForm() {
        txtIdBuku.setText("0");
        cmbKategori.setSelectedIndex(0);
        txtJudul.setText("");
        txtPenerbit.setText("");
        txtPenulis.setText("");
        txtJudul.requestFocus();
    }

    private void tampilkan(ArrayList<Buku> list) {
        String[] kolom = {"ID", "Kategori", "Judul", "Penulis", "Penerbit"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Buku buku : list) {
            model.addRow(new Object[]{
                buku.getIdbuku(), buku.getKategori().getNama(), buku.getJudul(),
                buku.getPenulis(), buku.getPenerbit()
            });
        }
        tblBuku.setModel(model);
    }

    public void tampilkanData() {
        tampilkan(new Buku().getAll());
    }

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        String judul = txtJudul.getText().trim();
        if (judul.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Judul buku wajib diisi.");
            txtJudul.requestFocus();
            return;
        }

        Buku buku = new Buku();
        buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
        buku.setKategori((Kategori) cmbKategori.getSelectedItem());
        buku.setJudul(judul);
        buku.setPenulis(txtPenulis.getText());
        buku.setPenerbit(txtPenerbit.getText());
        buku.save();

        txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
        tampilkanData();
    }

    private void tblBukuMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblBuku.getSelectedRow();
        if (row < 0) {
            return;
        }
        int id = (int) tblBuku.getValueAt(row, 0);
        Buku buku = new Buku().getById(id);

        txtIdBuku.setText(String.valueOf(buku.getIdbuku()));
        cmbKategori.setSelectedItem(buku.getKategori());
        txtJudul.setText(buku.getJudul());
        txtPenerbit.setText(buku.getPenerbit());
        txtPenulis.setText(buku.getPenulis());
    }

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanForm();
        tblBuku.clearSelection();
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        tampilkan(new Buku().search(txtCari.getText()));
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblBuku.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu.");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }

        int id = (int) tblBuku.getValueAt(row, 0);
        new Buku().getById(id).delete();
        kosongkanForm();
        tampilkanData();
    }

    // initComponents() berisi pembuatan komponen dan tata letak

}
```
### Output
### FrmBuku saat dibuka
- ![FrmBuku awal](Dokumentasi/p12-buku-awal.png)
### Setelah menambah buku
- ![FrmBuku tambah](Dokumentasi/p12-buku-tambah.png)
### 2. Pertanyaan
### a) Jelaskan perbedaan event source, listener, dan handler. Mengapa initComponents() tidak boleh diedit?
### * Event source adalah komponen yang diklik, yaitu `btnSimpan`. Listener adalah objek yang didaftarkan lewat `addActionListener(...)` untuk menunggu klik. Handler adalah method yang dijalankan saat klik terjadi, yaitu `btnSimpanActionPerformed`. Blok `initComponents()` tidak boleh diedit karena ditulis ulang oleh NetBeans setiap kali desain diubah, sehingga perubahan manual akan hilang.
### b) Mengapa setelah save() memanggil tampilkanData() dan tidak menambah baris langsung ke tabel?
### * Karena sumber data yang benar adalah backend, sedangkan tabel hanya tampilannya. Dengan memuat ulang, tabel pasti sama dengan data yang tersimpan, baik saat menambah maupun mengubah.
### c) Bagian mana dari form yang perlu diubah saat data pindah ke database?
### * Hampir tidak ada, karena form hanya memanggil method backend seperti `getAll()` dan `save()` yang nama dan tipenya tetap. Yang diganti adalah isi method di backend. Form hanya perlu tambahan penanganan error, misalnya ketika kategori yang dihapus masih dipakai buku.
