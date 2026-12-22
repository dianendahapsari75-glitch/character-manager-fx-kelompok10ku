package com.unpri.charactermanager.view;

import java.util.List;
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

/** Controller v0.8: menambah hover, pilih kartu, shortcut Esc, listener teks, dan filter role. */
public class CharacterController {

    private static final String ALL_ROLES = "SEMUA";
    private static final String BASE = "-fx-background-radius: 6; -fx-padding: 8 12;";
    private static final String CARD_NORMAL   = "-fx-background-color: #dfe6e9; " + BASE;
    private static final String CARD_HOVER    = "-fx-background-color: #b2bec3; " + BASE;
    private static final String CARD_SELECTED = "-fx-background-color: #6c5ce7; -fx-text-fill: white; " + BASE;

    @FXML private Label countLabel;
    @FXML private ComboBox<String> filterCombo;               // BARU: filter role
    @FXML private TextField nameField;
    @FXML private Label nameCounter;                          // BARU: "n/20"
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private Label messageLabel;
    @FXML private Button saveButton;                          // BARU: perlu fx:id agar bisa di-disable
    @FXML private VBox cardsBox;
    @FXML private Label statusLabel;

    private CharacterManager manager;                         // Model
    private Label selectedCard;   

    @FXML 
    private Button deleteButton;
    private Character selectedCharacter;                          // BARU: kartu terpilih (null = tidak ada)

    @FXML
    private void initialize() {
        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1));

        filterCombo.getItems().add(ALL_ROLES);                       // pilihan pertama: tampilkan semua
        for (CharacterType type : CharacterType.values()) {
            filterCombo.getItems().add(type.name());                 // satu pilihan per role
        }
        filterCombo.getSelectionModel().selectFirst();

        saveButton.setDisable(true);                                 // nama masih kosong
        nameField.textProperty().addListener(                        // LISTENER: dipanggil tiap teks berubah
                (observable, oldText, newText) -> onNameChanged(newText));
        clearMessage();
        cardsBox.setOnMouseClicked(e -> {                    // event naik dari kartu (bubbling)
    if (e.getClickCount() == 1) cardsBox.requestFocus();
});
cardsBox.setOnKeyPressed(e -> {
    if (e.getCode() == KeyCode.DELETE) {
        handleDelete();
        e.consume();
    }
});
    }

    /** Dipanggil listener setiap isi kolom nama berubah. */
    private void onNameChanged(String newText) {
        nameCounter.setText(newText.length() + "/20");               // counter langsung
        saveButton.setDisable(newText.trim().isEmpty());             // aktif hanya bila ada isi
        clearMessage();                                              // error lama hilang saat mengetik
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    private void handleSave() {
        clearMessage();
        String name = nameField.getText().trim();
        String problem = validateName(name);
        if (problem != null) {
            showError(problem, nameField);
            nameField.requestFocus();
            return;
        }

        int level;
        try {
            level = Integer.parseInt(levelSpinner.getEditor().getText().trim());
        } catch (NumberFormatException ex) {
            showError("Level harus berupa angka", levelSpinner);
            return;
        }

        CharacterType role = typeCombo.getValue();
        try {
            manager.addCharacter(new Character(name, role, level));
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage(), levelSpinner);
            return;
        }

        resetForm();                                                 // BERUBAH: tiga baris reset kini satu method
        showSuccess("Tersimpan: " + name);
        nameField.requestFocus();
        refreshList();
    }

    private String validateName(String name) {
        if (name.isEmpty())                 return "Nama wajib diisi";
        if (name.length() < 3 || name.length() > 20)
                                            return "Nama harus 3-20 karakter";
        if (!name.matches("[A-Za-z ]+"))    return "Nama hanya huruf dan spasi";
        if (manager.isNameTaken(name))      return "Nama sudah dipakai";
        return null;
    }

    /** Dari onKeyPressed="#handleNameKey" di FXML. */
    @FXML
    private void handleNameKey(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {                     // Esc = batalkan isian
            resetForm();
            event.consume();                                         // tidak perlu diteruskan ke induk
        }
    }

    private void resetForm() {
        nameField.clear();                                           // memicu listener: counter kembali 0/20
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.getValueFactory().setValue(1);
        clearMessage();                                              // wajib: listener tidak terpicu bila sudah kosong
    }

    /** Dari onAction="#handleFilter" pada filterCombo. */
    @FXML
    private void handleFilter() {
        if (manager == null) {                                       // bisa terpicu saat initialize(), sebelum setManager()
            return;
        }
        refreshList();
    }

    /** Daftar yang ditampilkan sesuai filter; pencarian per role dilakukan oleh Model. */
    private List<Character> visibleCharacters() {
        String choice = filterCombo.getValue();
        if (choice == null || ALL_ROLES.equals(choice)) {
            return manager.getAllCharacters();
        }
        return manager.findByType(CharacterType.valueOf(choice));
    }

    private void refreshList() {
    cardsBox.getChildren().clear();
    selectedCard = null;
    selectedCharacter = null;
    deleteButton.setDisable(true);
    List<Character> visible = visibleCharacters();
    for (Character c : visible) {
        cardsBox.getChildren().add(createCard(c));
    }
    int total = manager.getTotalCharacters();
    countLabel.setText(visible.size() == total
            ? total + " karakter"
            : visible.size() + " dari " + total + " karakter");
    statusLabel.setText("Total: " + total + " karakter  |  Siap");
    };


    private Label createCard(Character c) {
        String info = c.getName() + " | " + c.getType()
                    + " | Lv." + c.getLevel()
                    + " | HP:" + c.getHitPoints()
                    + " | ATK:" + c.getAttackPower();
        Label card = new Label(info);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(CARD_NORMAL);

        card.setOnMouseEntered(e -> {                                // pointer masuk
            if (card != selectedCard) card.setStyle(CARD_HOVER);
        });
        card.setOnMouseExited(e -> {                                 // pointer keluar
            if (card != selectedCard) card.setStyle(CARD_NORMAL);
        });
        card.setOnMouseClicked(e -> selectCard(card, c));            // klik = pilih
        card.setOnMouseClicked(e -> {                        // EVENT: MouseEvent
    if (e.getClickCount() == 1) {                    // klik sekali = pilih / batal
        selectCard(card, c);
    } else if (e.getClickCount() == 2) {             // klik ganda
        if (selectedCard != card) selectCard(card, c);
        nameField.setText(c.getName());              // salin nama
        nameField.requestFocus();                    // pindahkan fokus
    }
});
        return card;
    }

    private void selectCard(Label card, Character c) {
    if (selectedCard != null) selectedCard.setStyle(CARD_NORMAL);
    if (selectedCard == card) {                      // batal pilih
        selectedCard = null;
        selectedCharacter = null;
        deleteButton.setDisable(true);
        statusLabel.setText("Total: " + manager.getTotalCharacters() + " karakter  |  Siap");
        return;
    }
    selectedCard = card;
    selectedCharacter = c;
    card.setStyle(CARD_SELECTED);
    deleteButton.setDisable(false);
    statusLabel.setText("Dipilih: " + c.getName() + " | " + c.getType() + " | Lv." + c.getLevel());
}

@FXML
private void handleDelete() {
    if (selectedCharacter == null) return;
    String name = selectedCharacter.getName();
    if (manager.removeCharacter(name)) {             // Model yang menghapus
        refreshList();
        showSuccess("Dihapus: " + name);
    }
}

    private void showError(String text, Control source) {
        messageLabel.setText(text);
        messageLabel.setStyle("-fx-text-fill: #d63031;");
        source.setStyle("-fx-border-color: #d63031; -fx-border-width: 2;");
    }

    private void showSuccess(String text) {
        messageLabel.setText(text);
        messageLabel.setStyle("-fx-text-fill: #0a8f6a;");
    }

    private void clearMessage() {
        messageLabel.setText(" ");
        messageLabel.setStyle("");
        nameField.setStyle("");
        levelSpinner.setStyle("");
    }
}
