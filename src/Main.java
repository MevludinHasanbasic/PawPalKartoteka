import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame prozor = new JFrame("PawPal Kartoteka - Sklonište za pse");
            SklonisteForma forma = new SklonisteForma();

            prozor.setContentPane(forma.getGlavniPanel());
            prozor.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            prozor.setSize(900, 550);
            prozor.setLocationRelativeTo(null);
            prozor.setVisible(true);
        });
    }
}