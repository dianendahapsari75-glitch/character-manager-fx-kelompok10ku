package com.unpri.charactermanager.model;;

public class ModelCheck {

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        // TEST 1: Menambahkan karakter
        System.out.println("=== TEST 1: TAMBAH KARAKTER ===");

        Character arthas = new Character(
            "Arthas", CharacterType.WARRIOR, 5
        );

        manager.addCharacter(arthas);

        System.out.println("Total karakter: "
            + manager.getTotalCharacters());

        System.out.println("Nama: " + arthas.getName());
        System.out.println("HP: " + arthas.getHitPoints());
        System.out.println("Attack: " + arthas.getAttackPower());


        // TEST 2: Memeriksa nama duplikat
        System.out.println("\n=== TEST 2: CEK DUPLIKAT ===");

        System.out.println("Nama ARTHAS sudah dipakai: "
            + manager.isNameTaken("ARTHAS"));

        boolean hasil = manager.addCharacter(
            new Character("ARTHAS", CharacterType.MAGE, 10)
        );

        System.out.println("Berhasil menambah duplikat: " + hasil);


        // TEST 3: Menghitung rata-rata level
        System.out.println("\n=== TEST 3: RATA-RATA LEVEL ===");

        manager.addCharacter(
            new Character("Merlin", CharacterType.MAGE, 15)
        );

        System.out.println("Total karakter: "
            + manager.getTotalCharacters());

        System.out.println("Rata-rata level: "
            + manager.getAverageLevel());
    }
}
