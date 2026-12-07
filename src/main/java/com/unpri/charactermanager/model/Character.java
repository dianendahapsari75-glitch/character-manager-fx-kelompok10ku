package com.unpri.charactermanager.model;

/**
 * Merepresentasikan satu karakter dalam aplikasi Character Manager.
 * Menerapkan prinsip Encapsulation: semua atribut private,
 * akses hanya melalui getter/setter.
 * [TP14] Class ini juga menjaga aturan datanya sendiri (nama, role, level),
 * jadi data dari mana pun (form, file) tetap diperiksa.
 */
public class Character {

    // ===== [BARU - TP14] ATURAN DATA: batas level disimpan sebagai konstanta =====
    public static final int LEVEL_MIN = 1;     // level terkecil yang sah
    public static final int LEVEL_MAX = 99;    // level terbesar yang sah
    public static final int LEVEL_MAX_MAGE = 60;   // [BARU - TP14 Mini-Challenge] batas level khusus MAGE

    // ===== ATRIBUT (private, tidak bisa diakses langsung dari luar class) =====
    private int id;
    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;
    private int mana;

    // ===== CONSTRUCTOR 1: untuk membuat karakter BARU =====
    // Dipakai saat user membuat karakter dari form (belum punya id dari database)
    public Character(String name, CharacterType type, int level) {
        validasiData(name, type, level);             // [BARU - TP14] periksa DULU, sebelum atribut diisi
        this.name = name.trim();                     // [DIUBAH - TP14] spasi di tepi nama dibuang
        this.type = type;
        this.level = level;
        this.hitPoints = calculateBaseHP();          // HP dihitung otomatis dari level
        this.attackPower = calculateBaseAttack();    // Attack dihitung otomatis dari level
    }

    // ===== CONSTRUCTOR 2: untuk MEMUAT karakter dari database =====
    // Dipakai saat data sudah ada (id dan statistik sudah final dari DB)
    public Character(int id, String name, CharacterType type, int level, int hitPoints, int attackPower) {
        validasiData(name, type, level);             // [BARU - TP14] data dari luar form juga harus sah
        this.id = id;
        this.name = name.trim();                     // [DIUBAH - TP14]
        this.type = type;
        this.level = level;
        this.hitPoints = hitPoints;
        this.attackPower = attackPower;
    }

    // ===== [BARU - TP14] PEMERIKSA DATA: satu pintu, dipakai kedua constructor =====
    // Pesan error ditulis di sini sekali saja; form akan menampilkan ex.getMessage()
    private static void validasiData(String name, CharacterType type, int level) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }
        if (type == null) {
            throw new IllegalArgumentException("Role harus dipilih");
        }
        if (level < LEVEL_MIN || level > LEVEL_MAX) {
            throw new IllegalArgumentException("Level harus " + LEVEL_MIN + "-" + LEVEL_MAX);
        }
        periksaAturanRole(type, level);   // [BARU - TP14 Mini-Challenge] aturan khusus per role, DI LUAR blok if
    }

    // [BARU - TP14 Mini-Challenge] aturan yang bergantung pada role; dipakai constructor dan setter
    private static void periksaAturanRole(CharacterType type, int level) {
        if (type == CharacterType.MAGE && level > LEVEL_MAX_MAGE) {
            throw new IllegalArgumentException("MAGE tidak boleh level di atas " + LEVEL_MAX_MAGE);
        }
    }

    // ===== HELPER PRIVATE: hanya dipakai internal class ini =====
    private int calculateBaseHP() {
        return 100 + (level * 10);   // contoh: level 5 → HP = 150
    }

    private int calculateBaseAttack() {
        return 10 + (level * 5);     // contoh: level 5 → Attack = 35
    }

    // ===== GETTER: cara AMAN membaca nilai atribut private dari luar =====
    public int getId() { return id; }
    public String getName() { return name; }
    public CharacterType getType() { return type; }
    public int getLevel() { return level; }
    public int getHitPoints() { return hitPoints; }
    public int getAttackPower() { return attackPower; }
    public int getMana() { return mana; }

    // ===== SETTER: cara AMAN mengubah atribut, dengan VALIDASI =====
    public void setId(int id) {
        this.id = id;
    }

    public void setLevel(int level) {
        if (level < LEVEL_MIN || level > LEVEL_MAX) {    // [DIUBAH - TP14] memakai konstanta, batas atas ikut diperiksa
            throw new IllegalArgumentException("Level harus " + LEVEL_MIN + "-" + LEVEL_MAX);
        }
        periksaAturanRole(this.type, level);   // [BARU - TP14] aturan role juga berlaku saat level diubah
        this.level = level;
        this.hitPoints = calculateBaseHP();      // statistik dihitung ULANG setiap level berubah
        this.attackPower = calculateBaseAttack();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {     // validasi: nama tidak boleh kosong
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }
        this.name = name.trim();
    }

    public void setType(CharacterType type) {
        if (type == null) {                              // validasi: jenis karakter harus diisi
            throw new IllegalArgumentException("Role harus dipilih");
        }
        this.type = type;
        periksaAturanRole(type, this.level);   // [BARU - TP14] role diganti: level yang ada harus tetap sah
    }

    public void setHitPoints(int hitPoints) {
        if (hitPoints < 0) {                             // validasi: HP tidak boleh negatif
            throw new IllegalArgumentException("HP tidak boleh negatif");
        }
        this.hitPoints = hitPoints;
    }

    public void setAttackPower(int attackPower) {
        if (attackPower < 0) {                           // validasi: attack tidak boleh negatif
            throw new IllegalArgumentException("Attack tidak boleh negatif");
        }
        this.attackPower = attackPower;
    }

    public void setMana(int mana) {
        if (mana < 0) {                                  // validasi: mana tidak boleh negatif
            throw new IllegalArgumentException("Mana tidak boleh negatif");
        }
        this.mana = mana;
    }

    // cek apakah karakter masih hidup
    public boolean isAlive() {
        return hitPoints > 0;                            // true kalau HP lebih dari 0
    }

    // ===== toString(): representasi teks object, berguna untuk debugging =====
    @Override
    public String toString() {
        return "Character{id=" + id +
               ", name='" + name + '\'' +
               ", type=" + type +
               ", level=" + level +
               ", hp=" + hitPoints +
               ", atk=" + attackPower +
               ", mana=" + mana + '}';
    }

    // ===== equals(): membandingkan ISI DATA, bukan alamat memori =====
    // Dua Character dianggap "sama" jika NAMA-nya identik (case-sensitive)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;                    // optimasi: jika memang object yang sama persis
        if (!(obj instanceof Character)) return false;   // jika bukan Character, pasti tidak sama
        Character other = (Character) obj;               // casting aman karena sudah dicek instanceof
        return this.name.equals(other.name);             // bandingkan isi atribut name
    }

    // hashCode(): dibuat berpasangan dengan equals(), dihitung dari atribut yang sama (name)
    @Override
    public int hashCode() {
        return name.hashCode();
    }

}