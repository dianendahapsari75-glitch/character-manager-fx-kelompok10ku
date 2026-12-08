package com.unpri.charactermanager.model;

// Uji cepat Model tanpa tampilan. Dijalankan lewat tombol Run di atas main().
public class ModelCheck {

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        // Tes 1: tambah karakter yang valid
        Character arthas = new Character("Arthas", CharacterType.WARRIOR, 5);
        System.out.println("Tambah Arthas      : " + manager.addCharacter(arthas));
        System.out.println("Total karakter     : " + manager.getTotalCharacters());
        System.out.println("HP dan ATK Arthas  : " + arthas.getHitPoints() + " dan " + arthas.getAttackPower());

        // Tes 2: nama duplikat (huruf besar/kecil tidak dibedakan)
        System.out.println("Nama ARTHAS dipakai: " + manager.isNameTaken("ARTHAS"));
        System.out.println("Tambah arthas lagi : " + manager.addCharacter(new Character("arthas", CharacterType.MAGE, 3)));

        // Tes 3: rata-rata level (5 dan 15 jadi 10.0)
        manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 15));
        System.out.println("Rata-rata level    : " + manager.getAverageLevel());

        // Tes 4: aturan data di class Character
        cobaBuat("", CharacterType.MAGE, 5);
        cobaBuat("Zed", null, 5);
        cobaBuat("Zed", CharacterType.WARRIOR, 0);
        cobaBuat("Zed", CharacterType.WARRIOR, 100);
        cobaBuat("Zed", CharacterType.MAGE, 61);

        // Tes 5: daftar penuh (maksimal 20 karakter)
        int nomor = 1;
        while (manager.getTotalCharacters() < CharacterManager.MAKS_KARAKTER) {
            manager.addCharacter(new Character("K" + nomor, CharacterType.ARCHER, 1));
            nomor++;
        }
        try {
            manager.addCharacter(new Character("Lebih", CharacterType.HEALER, 1));
            System.out.println("Karakter ke-21     : berhasil (SEHARUSNYA ditolak)");
        } catch (IllegalArgumentException e) {
            System.out.println("Karakter ke-21     : ditolak, " + e.getMessage());
        }

        // Tes 6: rata-rata level saat daftar kosong
        CharacterManager kosong = new CharacterManager();
        System.out.println("Rata-rata kosong   : " + kosong.getAverageLevel());

        // Tes 7: spasi dan huruf besar/kecil tidak mempengaruhi pemeriksaan duplikat
        System.out.println("Nama '  arthas  ' dipakai: " + manager.isNameTaken("  arthas  "));

        // Tes 8: getAllCharacters mengembalikan salinan, bukan list asli
        int sebelum = manager.getTotalCharacters();
        manager.getAllCharacters().clear();
        System.out.println("Salinan list aman  : " + (manager.getTotalCharacters() == sebelum));
    }

    // Mencoba membuat karakter, lalu mencetak hasilnya
    private static void cobaBuat(String nama, CharacterType role, int level) {
        try {
            new Character(nama, role, level);
            System.out.println("Buat '" + nama + "' " + role + " Lv." + level + " : berhasil");
        } catch (IllegalArgumentException e) {
            System.out.println("Buat '" + nama + "' " + role + " Lv." + level + " : ditolak, " + e.getMessage());
        }
    }
}
