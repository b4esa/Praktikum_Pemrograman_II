package helper;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.Region;

public final class PesanDialog {

    private PesanDialog() {
    }

    public static void tampilInfo(String judul, String pesan) {
        buatAlert(Alert.AlertType.INFORMATION, judul, pesan).showAndWait();
    }

    public static void tampilPeringatan(String pesan) {
        buatAlert(Alert.AlertType.WARNING, "Validasi Input", pesan).showAndWait();
    }

    public static void tampilError(String pesan) {
        buatAlert(Alert.AlertType.ERROR, "Kesalahan Sistem", pesan).showAndWait();
    }

    public static boolean tanyaKonfirmasi(String pesan) {
        Alert dialog = new Alert(Alert.AlertType.CONFIRMATION, pesan, ButtonType.OK, ButtonType.CANCEL);
        dialog.setTitle("Konfirmasi Hapus");
        dialog.setHeaderText(null);
        dialog.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        return dialog.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    private static Alert buatAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        return alert;
    }
}