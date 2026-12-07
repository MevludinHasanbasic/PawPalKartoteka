import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //dodavanje Nimbus dizajna
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrame prozor = new JFrame("PawPal Kartoteka - Sklonište za pse");
                SklonisteForma forma = new SklonisteForma();

                prozor.setContentPane(forma.getGlavniPanel());
                prozor.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                prozor.setSize(900, 550);
                prozor.setLocationRelativeTo(null);
                prozor.setVisible(true);
            }
        });
    }
}