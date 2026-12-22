
## TP19 — Event Handling dan Dokumentasi Pengujian

### 1. Dokumentasi Screenshot

Empat screenshot berikut mendokumentasikan interaksi utama pada Character Manager v0.8.
## Screenshot
![nama aktif](docs/nama-aktif.png)
![kartu hover](docs/hover-abu.png)
![kartu terpilih](docs/terpilih.png)
![filter](docs/filter.png)
![keseluruhan](docs/keseluruhan.png)


### 2. Tabel Pengujian Event (Bagian B)

Matriks berikut memuat skenario pengujian event versi 0.8. Kolom hasil merupakan kriteria yang harus dicocokkan dengan perilaku aplikasi saat dijalankan.

| No. | Skenario Pengujian | Hasil yang Diharapkan | Kriteria Lulus |
|---|---|---|---|
| 1 | Arahkan pointer ke kartu, lalu keluarkan | Kartu berubah menjadi abu-abu gelap saat pointer masuk dan kembali normal saat pointer keluar. | Perubahan hover terlihat dan kartu kembali normal. |
| 2 | Klik kartu Arjuna | Kartu menjadi ungu dan status menampilkan `Dipilih: Arjuna \| WARRIOR \| Lv.5`. | Kartu Arjuna terpilih dan status sesuai. |
| 3 | Saat Arjuna terpilih, klik Merlin | Arjuna kembali normal dan Merlin menjadi terpilih. | Hanya Merlin yang memiliki status terpilih. |
| 4 | Klik kembali kartu yang sedang terpilih | Pilihan dibatalkan dan status kembali menampilkan total karakter serta status siap. | Kartu kembali normal dan pilihan kosong. |
| 5 | Hover pada kartu yang sedang terpilih | Warna kartu tetap ungu. | Hover tidak menimpa warna pilihan. |
| 6 | Ketik `Gan` pada kolom nama | Counter menunjukkan `3/20` dan tombol Simpan aktif. | Counter dan status tombol berubah sesuai teks. |
| 7 | Hapus seluruh teks nama | Counter menunjukkan `0/20` dan tombol Simpan nonaktif. | Counter nol dan tombol tidak aktif. |
| 8 | Masukkan nama `Al`, tekan Simpan, lalu ketik kembali | Pesan validasi dan border error dibersihkan ketika teks berubah. | Pesan serta border error hilang setelah mengetik. |
| 9 | Isi sebagian form, lalu tekan Esc | Nama dikosongkan, role kembali ke pilihan awal, level menjadi 1, dan pesan dibersihkan. | Seluruh form kembali ke keadaan awal. |
| 10 | Kosongkan nama, lalu tekan Enter pada kolom nama | Validasi nama kosong tetap dijalankan. | Pesan validasi tampil; validasi tidak hanya bergantung pada tombol nonaktif. |
| 11 | Pilih filter MAGE | Hanya Merlin yang tampil; header menunjukkan `1 dari 3 karakter`; total pada status tetap 3. | Daftar terfilter, jumlah terlihat, dan total konsisten. |
| 12 | Saat filter MAGE aktif, simpan Gandalf dengan role WARRIOR | Gandalf tersimpan tetapi tidak tampil pada filter MAGE; header menunjukkan `1 dari 4 karakter`. | Data tersimpan dan filter tetap diterapkan. |
| 13 | Kembalikan filter ke SEMUA | Semua karakter, termasuk Gandalf, tampil. | Seluruh karakter kembali terlihat. |

**Catatan hasil:** Matriks ini mendokumentasikan perilaku yang diharapkan dari skenario pengujian. Status lulus aktual hanya dapat dinyatakan setelah setiap skenario dijalankan pada aplikasi.

### 3. Hasil Pengujian Regresi v0.7

Pengujian regresi memastikan validasi dan fungsi pengelolaan karakter dari versi 0.7 tidak rusak setelah penambahan event handling versi 0.8.

| No. | Fitur Regresi v0.7 | Kriteria Lulus | Hasil |
|---|---|---|---|
| 1 | Validasi nama kosong | Nama kosong ditolak dan pesan validasi ditampilkan. | Belum diverifikasi |
| 2 | Validasi nama terlalu pendek | Nama di bawah batas minimum ditolak. | Belum diverifikasi |
| 3 | Validasi nama mengandung angka | Nama yang mengandung angka ditolak. | Belum diverifikasi |
| 4 | Validasi nama duplikat | Nama duplikat ditolak tanpa membedakan huruf besar/kecil. | Belum diverifikasi |
| 5 | Validasi level bukan angka | Input level nonangka ditangani sebagai input tidak valid. | Belum diverifikasi |
| 6 | Validasi level di luar rentang | Level di luar 1–99 ditolak. | Belum diverifikasi |
| 7 | Penambahan karakter | Karakter valid berhasil ditambahkan. | Belum diverifikasi |
| 8 | Penghapusan karakter | Karakter yang dipilih berhasil dihapus. | Belum diverifikasi |
| 9 | Pencarian/filter karakter berdasarkan role | Karakter dengan role yang dipilih ditampilkan. | Belum diverifikasi |
| 10 | Batas maksimum karakter | Penambahan karakter ditolak ketika kapasitas 20 tercapai. | Belum diverifikasi |

**Kesimpulan regresi:** Pengujian regresi v0.7 perlu dijalankan kembali pada aplikasi v0.8. Perbaikan dilakukan apabila ditemukan perbedaan perilaku dari versi sebelumnya. Tidak ada perubahan aturan bisnis Model yang dimaksudkan oleh penambahan event handling ini.

### 4. Peta Handler Aplikasi

Tabel berikut memetakan event, node penerima event, cara pendaftaran, dan method yang menangani interaksi pada aplikasi.

| Event | Node | Cara Mendaftar | Method / Penanganan |
|---|---|---|---|
| `ActionEvent` — Simpan dari kolom nama | `nameField` | FXML `onAction="#handleSave"` | `handleSave()` |
| `ActionEvent` — Tombol Simpan | `saveButton` | FXML `onAction="#handleSave"` | `handleSave()` |
| `KeyEvent` — Tombol Esc | `nameField` | FXML `onKeyPressed="#handleNameKey"` | `handleNameKey()` |
| `ActionEvent` — Perubahan filter role | `filterCombo` | FXML `onAction="#handleFilter"` | `handleFilter()` |
| Perubahan teks nama | `nameField.textProperty()` | `addListener()` di `initialize()` | `onNameChanged()` |
| `MouseEvent` — Pointer masuk | Setiap kartu karakter (`Label`) | `setOnMouseEntered()` di `createCard()` | Logika hover di `createCard()` |
| `MouseEvent` — Pointer keluar | Setiap kartu karakter (`Label`) | `setOnMouseExited()` di `createCard()` | Logika hover di `createCard()` |
| `MouseEvent` — Klik kartu | Setiap kartu karakter (`Label`) | `setOnMouseClicked()` di `createCard()` | `selectCard()` |
| `KeyEvent` — Tombol Delete | `cardsBox` | `setOnKeyPressed()` di `initialize()` | `handleDelete()` |

**Alasan pemilihan dan penempatan handler:**

- `ActionEvent` digunakan untuk menjalankan aksi ketika pengguna menekan Simpan atau mengubah pilihan filter.
- `KeyEvent` digunakan untuk menangani shortcut Esc pada kolom nama dan Delete pada area daftar kartu.
- `ChangeListener` digunakan pada `textProperty()` agar counter nama, status tombol Simpan, dan pesan validasi dapat diperbarui langsung ketika teks berubah.
- `MouseEvent` digunakan pada setiap kartu untuk memberikan umpan balik visual saat hover dan memilih atau membatalkan pilihan kartu.
- Handler antarmuka ditempatkan pada Controller. Controller mengatur respons tampilan dan meneruskan operasi ke Model; aturan bisnis dan pengelolaan data karakter tetap menjadi tanggung jawab Model.

## 5. Bagian D
Google Docs: [Klik di sini](https://docs.google.com/document/d/1A8lOEZ5iOlM-lvWvSMEU29Xtfo8hhZtwCfU4ZyaoNLs/edit?usp=sharing)