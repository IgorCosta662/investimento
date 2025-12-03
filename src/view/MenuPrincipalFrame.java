package view;

import java.awt.*;
import javax.swing.*;
import model.*;

/**
 * menu principal do sistema depois que faz login
 */
public class MenuPrincipalFrame extends JFrame {
    
    private final Investidor usuarioLogado;
    
    public MenuPrincipalFrame(Investidor usuario) {
        this.usuarioLogado = usuario;
        
        setTitle("sibov - menu principal");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicializarComponentes();
    }
    
    private void inicializarComponentes() {
        // painel principal da tela
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // cabecalho com boas vindas
        JPanel painelCabecalho = new JPanel(new BorderLayout());
        JLabel lblBemVindo = new JLabel("bem-vindo, " + usuarioLogado.getNome() + 
                                        " (" + usuarioLogado.getPerfil().getDescricao() + ")");
        lblBemVindo.setFont(new Font("Arial", Font.BOLD, 16));
        
        JLabel lblSaldo = new JLabel(String.format("saldo: r$ %.2f", usuarioLogado.getSaldo()));
        lblSaldo.setFont(new Font("Arial", Font.PLAIN, 14));
        lblSaldo.setHorizontalAlignment(SwingConstants.RIGHT);
        
        painelCabecalho.add(lblBemVindo, BorderLayout.WEST);
        painelCabecalho.add(lblSaldo, BorderLayout.EAST);
        
        painelPrincipal.add(painelCabecalho, BorderLayout.NORTH);
        
        // menu com as opcoes
        JPanel painelMenu = new JPanel(new GridLayout(0, 2, 20, 20));
        painelMenu.setBorder(BorderFactory.createTitledBorder("opcoes do sistema"));
        
        // cria os botoes do menu
        JButton btnCadastrarAtivo = criarBotaoMenu("cadastrar ativo");
        JButton btnComprar = criarBotaoMenu("comprar ativos");
        JButton btnVender = criarBotaoMenu("vender ativos");
        JButton btnAportar = criarBotaoMenu("aportar/retirar");
        JButton btnProventos = criarBotaoMenu("registrar proventos");
        JButton btnCarteira = criarBotaoMenu("visualizar carteira");
        JButton btnHistorico = criarBotaoMenu("historico de operacoes");
        JButton btnRelatorios = criarBotaoMenu("relatorios");
        
        painelMenu.add(btnCadastrarAtivo);
        painelMenu.add(btnComprar);
        painelMenu.add(btnVender);
        painelMenu.add(btnAportar);
        painelMenu.add(btnProventos);
        painelMenu.add(btnCarteira);
        painelMenu.add(btnHistorico);
        painelMenu.add(btnRelatorios);
        
        painelPrincipal.add(painelMenu, BorderLayout.CENTER);
        
        // botao de sair
        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSair = new JButton("sair");
        btnSair.addActionListener(e -> {
            int opcao = JOptionPane.showConfirmDialog(this, 
                "deseja realmente sair?", 
                "confirmar saida", 
                JOptionPane.YES_NO_OPTION);
            if (opcao == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        painelRodape.add(btnSair);
        
        painelPrincipal.add(painelRodape, BorderLayout.SOUTH);
        
        add(painelPrincipal);
        
        // configura os eventos dos botoes
        configurarEventos(btnCadastrarAtivo, btnComprar, btnVender, btnAportar, 
                         btnProventos, btnCarteira, btnHistorico, btnRelatorios);
    }
    
    private JButton criarBotaoMenu(String texto) {
        JButton botao = new JButton(texto);
        botao.setPreferredSize(new Dimension(200, 60));
        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        // pode adicionar icone aqui depois se quiser
        return botao;
    }
    
    private void configurarEventos(JButton btnCadastrarAtivo, JButton btnComprar, 
                                  JButton btnVender, JButton btnAportar,
                                  JButton btnProventos, JButton btnCarteira, 
                                  JButton btnHistorico, JButton btnRelatorios) {
        
        btnCadastrarAtivo.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, "funcionalidade em desenvolvimento: cadastrar ativo"));
        
        btnComprar.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, "funcionalidade em desenvolvimento: comprar ativos"));
        
        btnVender.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, "funcionalidade em desenvolvimento: vender ativos"));
        
        btnAportar.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, "funcionalidade em desenvolvimento: aportar/retirar"));
        
        btnProventos.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, "funcionalidade em desenvolvimento: registrar proventos"));
        
        btnCarteira.addActionListener(e -> exibirCarteira());
        
        btnHistorico.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, "funcionalidade em desenvolvimento: historico"));
        
        btnRelatorios.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, "funcionalidade em desenvolvimento: relatorios"));
    }
    
    private void exibirCarteira() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== carteira ===\n\n");
        sb.append(String.format("saldo em caixa: r$ %.2f\n\n", usuarioLogado.getSaldo()));
        
        if (usuarioLogado.getPosicoes().isEmpty()) {
            sb.append("voce ainda nao possui ativos na carteira.");
        } else {
            sb.append("posicoes:\n");
            for (Posicao p : usuarioLogado.getPosicoes()) {
                sb.append(String.format("\n%s (%s)\n", 
                    p.getAtivo().getTicker(), 
                    p.getAtivo().getTipo().getDescricao()));
                sb.append(String.format("  quantidade: %d\n", p.getQuantidade()));
                sb.append(String.format("  preco medio: r$ %.2f\n", p.getPrecoMedio()));
                sb.append(String.format("  valor investido: r$ %.2f\n", p.getValorInvestido()));
            }
        }
        
        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));
        
        JOptionPane.showMessageDialog(this, scrollPane, "minha carteira", JOptionPane.INFORMATION_MESSAGE);
    }
}
