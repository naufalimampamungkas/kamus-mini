import javax.swing.SwingUtilities;

/** Titik masuk program. */
public class Main {
    public static void main(String[] args) {
        // Semua komponen Swing sebaiknya dibuat di Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new KamusGUI().setVisible(true));
    }
}
