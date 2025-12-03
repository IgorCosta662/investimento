import javax.swing.*;
import view.LoginFrame;

/**
 * classe principal do sibov - sistema de bolsa de valores
 * aqui que inicia a aplicacao swing
 */
public class Main {
    public static void main(String[] args) {
        // configura o visual do sistema operacional
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
            System.err.println("nao foi possivel configurar o look and feel: " + e.getMessage());
        }
        
        // abre a tela de login
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}
