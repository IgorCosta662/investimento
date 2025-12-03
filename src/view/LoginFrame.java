package view;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import model.*;

/**
 * tela de login do sistema
 * mostra como usar swing com jframe, jpanel, jbutton e tal
 */
public class LoginFrame extends JFrame {
    
    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private JButton btnEntrar;
    private JButton btnCancelar;
    
    // simula um banco de dados temporario so pra testar
    private static final List<Investidor> usuarios = new ArrayList<>();
    
    static {
        // cria uns usuarios de exemplo
        usuarios.add(new Investidor("Admin", "000.000.000-00", "admin", "admin", 
                                    PerfilUsuario.ADMINISTRADOR, 0));
        usuarios.add(new Investidor("Investidor Teste", "111.111.111-11", "investidor", "123", 
                                    PerfilUsuario.INVESTIDOR, 10000.00));
    }
    
    public LoginFrame() {
        setTitle("sibov - sistema de bolsa de valores");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        inicializarComponentes();
    }
    
    private void inicializarComponentes() {
        // painel principal
        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setLayout(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // titulo
        JLabel lblTitulo = new JLabel("bem-vindo ao sibov", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        painelPrincipal.add(lblTitulo, BorderLayout.NORTH);
        
        // painel central com os campos
        JPanel painelCentral = new JPanel(new GridLayout(2, 2, 10, 10));
        
        JLabel lblLogin = new JLabel("login:");
        txtLogin = new JTextField();
        
        JLabel lblSenha = new JLabel("senha:");
        txtSenha = new JPasswordField();
        
        painelCentral.add(lblLogin);
        painelCentral.add(txtLogin);
        painelCentral.add(lblSenha);
        painelCentral.add(txtSenha);
        
        painelPrincipal.add(painelCentral, BorderLayout.CENTER);
        
        // painel com os botoes
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        
        btnEntrar = new JButton("entrar");
        btnCancelar = new JButton("cancelar");
        
        painelBotoes.add(btnEntrar);
        painelBotoes.add(btnCancelar);
        
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);
        
        add(painelPrincipal);
        
        // configura os eventos dos botoes
        configurarEventos();
    }
    
    private void configurarEventos() {
        btnEntrar.addActionListener(e -> realizarLogin());
        
        btnCancelar.addActionListener(e -> System.exit(0));
        
        // apertar enter no campo senha tambem faz login
        txtSenha.addActionListener(e -> realizarLogin());
    }
    
    private void realizarLogin() {
        String login = txtLogin.getText().trim();
        String senha = new String(txtSenha.getPassword());
        
        if (login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "por favor, preencha login e senha!", 
                "campos vazios", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // procura o usuario na lista
        Investidor usuarioEncontrado = null;
        for (Investidor u : usuarios) {
            if (u.getLogin().equals(login) && u.getSenha().equals(senha)) {
                usuarioEncontrado = u;
                break;
            }
        }
        
        if (usuarioEncontrado != null) {
            JOptionPane.showMessageDialog(this, 
                "login realizado com sucesso!\nbem-vindo, " + usuarioEncontrado.getNome(), 
                "sucesso", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // abre a tela principal
            abrirTelaPrincipal(usuarioEncontrado);
        } else {
            JOptionPane.showMessageDialog(this, 
                "login ou senha incorretos!", 
                "erro de autenticacao", 
                JOptionPane.ERROR_MESSAGE);
            txtSenha.setText("");
        }
    }
    
    private void abrirTelaPrincipal(Investidor usuario) {
        this.dispose();
        MenuPrincipalFrame menuFrame = new MenuPrincipalFrame(usuario);
        menuFrame.setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginFrame frame = new LoginFrame();
            frame.setVisible(true);
        });
    }
}
