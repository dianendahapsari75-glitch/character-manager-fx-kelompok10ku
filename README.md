# Character Manager FX v0.7 — Kelompok [Kode Kelompok]

Migrasi Character Manager dari Swing (v0.6) ke JavaFX + FXML (v0.7).
Mata Kuliah Java Visual (SIH-6406) · UNPRI Prodi Sistem Informasi.

## Anggota dan Peran
| Nama                  | NIM          | Peran                | Username GitHub             | Branch               |
|-----------------------|--------------|----------------------|-----------------------------|----------------------|
| Dian Enda Hapsari     | 253303621293 | Model Manager        | dianendahapsari75           | feature/model        |
| Sola Gratia Hutasoit  | 253303621286 | View Manager         | solagratiahutasoit110607    | feature/view         |
| Sola Gratia Hutasoit  | 253303621286 | Controller Manager   | solagratiahutasoit110607    | feature/controller  |
## Teknologi
Java 17 · JavaFX 21 · Maven · Scene Builder · VS Code

## Cara Menjalankan
    git clone [url-repo]
    cd [nama-repo]
    mvn javafx:run

## Struktur Project
    src/main/java/com/unpri/charactermanager/
      CharacterManagerApp.java
      model/       (Model Manager)
      view/        (CharacterController — Controller Manager)
    src/main/resources/com/unpri/charactermanager/view/
      CharacterView.fxml   (View Manager)

## Alur MVC (tombol Simpan)
View (klik Simpan) -> Controller.handleSave() -> Model.addCharacter()
-> Controller.refreshList() -> View (kartu dan bar status diperbarui)

## Screenshot
![Aplikasi kosong](docs/01-kosong.jpeg)
![Aplikasi berisi data](docs/02-data.jpg)
![Pesan error validasi](docs/03-error.jpeg)
![Scene Builder](docs/scenebuilder.jpeg)

## Bukti Model Bersih
Perintah: grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model
Hasil: (kosong)

Perbandingan package model terhadap v0.6 (folder model dari TP14):
git diff --no-index --ignore-space-at-eol --stat <folder model v0.6> src\main\java\com\unpri\charactermanager\model
Hasil:
 ModelCheck.java | 61 ++++++++++++++++++++++
 1 file changed, 61 insertions(+)

Character.java, CharacterType.java, dan CharacterManager.java tidak berubah dari v0.6.
ModelCheck.java adalah file baru di sprint ini. getAverageLevel() sudah ada sejak v0.6,
sehingga tidak ada penambahan di Model.

## Perintah (Git Bash):

diff -r --strip-trailing-cr -x ModelCheck.java "<C:\Users\Dian\OneDrive\TUGAS JV\JV TP 14 DIAN 253303621293\com\unpri\charactermanager\model>" "src/main/java/com/unpri/charactermanager/model"

Hasil: satu perbedaan non-kode pada CharacterType.java baris 12 (kurung kurawal penutup): di v0.6 file tidak berakhir dengan baris baru, di versi sekarang berakhir dengan baris baru. Isi kode identik.

Kesimpulan: Character.java, CharacterType.java, dan CharacterManager.java tidak berubah dari v0.6. ModelCheck.java adalah file baru di sprint ini (uji cepat Model). getAverageLevel() sudah ada sejak v0.6, sehingga tidak ada penambahan method di Model.

3. Output ModelCheck
Tambah Arthas      : true
Total karakter     : 1
HP dan ATK Arthas  : 150 dan 35
Nama ARTHAS dipakai: true
Tambah arthas lagi : false
Rata-rata level    : 10.0
Buat '' MAGE Lv.5 : ditolak, Nama tidak boleh kosong
Buat 'Zed' null Lv.5 : ditolak, Role harus dipilih
Buat 'Zed' WARRIOR Lv.0 : ditolak, Level harus 1-99
Buat 'Zed' WARRIOR Lv.100 : ditolak, Level harus 1-99
Buat 'Zed' MAGE Lv.61 : ditolak, MAGE tidak boleh level di atas 60
Karakter ke-21     : ditolak, Daftar penuh: maksimal 20 karakter
Rata-rata kosong   : 0.0
Nama '  arthas  ' dipakai: true
Salinan list aman  : true

(Baris tambahan dari System.out.println di addCharacter, seperti "berhasil ditambahkan" dan "sudah ada", ikut tercetak di antara baris di atas.)

Method Model yang Dipakai Controller
Kebutuhan Controller	Method Model	Catatan
Menolak nama yang sudah ada	isNameTaken(String)	Tidak membedakan huruf besar/kecil, spasi tepi diabaikan
Membuat karakter dari input	new Character(name, type, level)	Melempar IllegalArgumentException (lihat tabel pesan)
Menyimpan karakter	addCharacter(Character)	false bila nama duplikat
Menggambar kartu	getAllCharacters()	Mengembalikan salinan list
Bar status: jumlah	getTotalCharacters()	
Bar status: rata-rata level	getAverageLevel()	Mengembalikan 0 bila daftar kosong

## Pesan error dari Model:

Kondisi	Pesan
Nama kosong	Nama tidak boleh kosong
Role null	Role harus dipilih
Level di luar 1–99	Level harus 1-99
MAGE level di atas 60	MAGE tidak boleh level di atas 60
Karakter ke-21	Daftar penuh: maksimal 20 karakter

Perhatian untuk Controller: new Character(...) dan addCharacter(...) harus berada di dalam try/catch (IllegalArgumentException ex) agar pesan tampil di messageLabel dan aplikasi tidak berhenti.

## Tabel Uji

Kasus 1–12 dijalankan oleh ModelCheck (lapisan Model). Kasus 13–14 diuji lewat aplikasi.

No	Input	Hasil diharapkan	Hasil nyata	Lapisan yang menangkap
1	Nama kosong, MAGE, level 5	Ditolak: "Nama tidak boleh kosong"	Ditolak: "Nama tidak boleh kosong"	Model (Character.validasiData)
2	Role tidak dipilih (null), level 5	Ditolak: "Role harus dipilih"	Ditolak: "Role harus dipilih"	Model (Character.validasiData)
3	Level 0	Ditolak: "Level harus 1-99"	Ditolak: "Level harus 1-99"	Model (Character.validasiData)
4	Level 100	Ditolak: "Level harus 1-99"	Ditolak: "Level harus 1-99"	Model (Character.validasiData)
5	MAGE level 61	Ditolak: "MAGE tidak boleh level di atas 60"	Ditolak: "MAGE tidak boleh level di atas 60"	Model (Character.periksaAturanRole)
6	Nama arthas saat Arthas sudah ada	isNameTaken = true, addCharacter = false	true dan false	Model (CharacterManager.isNameTaken)
7	Karakter ke-21	Ditolak: "Daftar penuh: maksimal 20 karakter"	Ditolak: "Daftar penuh: maksimal 20 karakter"	Model (CharacterManager.addCharacter)
8	Karakter level 5 dan 15	Rata-rata level 10.0	10.0	Model (getAverageLevel)
9	Arthas, WARRIOR, level 5	Berhasil; HP 150, Attack 35	true; 150 dan 35	Model (Character, addCharacter)
10	Daftar kosong	Rata-rata level 0	0.0	Model (getAverageLevel)
11	Cek nama "  arthas  " (spasi tepi)	Dianggap sudah dipakai (true)	true	Model (isNameTaken)
12	Ubah isi hasil getAllCharacters()	Data internal manager tidak berubah	true	Model (defensive copy)
13	Level diisi teks (mis. abc)	Pesan "level harus angka", tidak crash	[isi setelah uji aplikasi]	Controller (NumberFormatException)

## Kolaborasi Git
- Merge strategy: Merge commit
- Pull Request yang sudah merged:
  - [PR #1 Merge pull request #1 from dianendahapsari75-glitch/feature/model](https://github.com/dianendahapsari75-glitch/character-manager-fx-kelompok10ku/pull/1)
  - [PR #2 Merge pull request #2 from dianendahapsari75-glitch/feature/model](https://github.com/dianendahapsari75-glitch/character-manager-fx-kelompok10ku/pull/2)
  - [PR #3 Merge pull request #3 from dianendahapsari75-glitch/feature/model](https://github.com/dianendahapsari75-glitch/character-manager-fx-kelompok10ku/pull/3)
  - [PR #4 Merge pull request #4 from dianendahapsari75-glitch/feature/view](https://github.com/dianendahapsari75-glitch/character-manager-fx-kelompok10ku/pull/4)
   - [PR #6 Merge pull request #6 from dianendahapsari75-glitch/feature/controller](https://github.com/dianendahapsari75-glitch/character-manager-fx-kelompok10ku/pull/6) 

Kelompok terdiri dari tiga orang dengan satu peran per anggota. Dian mengerjakan Model, View Manager mengerjakan CharacterView.fxml, dan Sola mengerjakan Controller. Dian sebagai ketua juga menyusun README, CONTRACT, template Pull Request, dan tag v0.7.

Analisis Individu (Google Docs, Bagian E di AP22)
Dian Enda Hapsari: [https://docs.google.com/document/d/1GB6BLoSbJ-xN871W4cJKRjWKuem4b-sI0nEU8apUDqQ/edit?usp=sharing]
Sola Gratia Hutasoit: [https://docs.google.com/document/d/1CUKjynZZqhZyW8d0D3qhMEGxTxrDEeymYLPiXgj2B3U/edit?usp=sharing]