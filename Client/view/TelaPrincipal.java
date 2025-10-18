
package view;

import java.awt.*;
import javax.swing.*;

public class TelaPrincipal extends JFrame {

    // Componente para indicar status da conexão
    private JPanel statusPanel;
    private JLabel statusLabel;
    private JButton reconnectButton;
    private Timer statusTimer;
    private boolean isConnected = false;

    public TelaPrincipal() {
        this.setTitle("Biblioteca Sideral"); // título da tela
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fecha a aplicação
        this.setResizable(false); // evita que a tela seja maximizada
        this.setSize(800, 720); // define x e y nas dimenções da tela
        this.setLocationRelativeTo(null); // centraliza a janela
        this.setVisible(true);

        ImageIcon logo = new ImageIcon(getClass().getResource("/resources/logo.jpg"));
        this.setIconImage(logo.getImage()); // muda o ícone da tela
        this.getContentPane().setBackground(new Color(0xfde82f)); // muda a cor do fundo

        // Adicionando a barra de menu
        JMenuBar menuBar = new JMenuBar();

        JMenu menuCadastros = new JMenu("Cadastros");
        JMenuItem itemLivro = new JMenuItem("Livro");
        JMenuItem itemAutor = new JMenuItem("Autor");
        JMenuItem itemEmprestimo = new JMenuItem("Empréstimo");
        JMenuItem itemCategoria = new JMenuItem("Categoria");
        JMenuItem itemUsuario = new JMenuItem("Usuário");

        menuCadastros.add(itemLivro);
        menuCadastros.add(itemAutor);
        menuCadastros.add(itemEmprestimo);
        menuCadastros.add(itemCategoria);
        menuCadastros.add(itemUsuario);

        menuBar.add(menuCadastros);

        // Criar indicador de status da conexão
        createDatabaseStatusIndicator();

        // Adicionar o indicador no lado direito da barra de menu
        menuBar.add(Box.createHorizontalGlue()); // Empurra o status para a direita
        menuBar.add(statusPanel);

        this.setJMenuBar(menuBar);

        // Panel principal com logo e informações
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(0xfde82f));

        // Logo
        JLabel labelLogo = new JLabel();
        labelLogo.setIcon(logo);
        labelLogo.setHorizontalAlignment(JLabel.CENTER);
        panelPrincipal.add(labelLogo, BorderLayout.CENTER);

        // Texto de boas-vindas
        JLabel labelTexto = new JLabel(
                "<html><center><h1>Sistema Bibliotecário</h1><p>Selecione uma opção no menu acima para realizar um cadastro.</p></center></html>");
        labelTexto.setHorizontalAlignment(JLabel.CENTER);
        labelTexto.setFont(new Font("Arial", Font.BOLD, 16));
        panelPrincipal.add(labelTexto, BorderLayout.SOUTH);

        this.add(panelPrincipal);

        // Ações dos menus
        itemLivro.addActionListener(e -> {
            new TelaLivros();
            this.dispose();
        });

        itemAutor.addActionListener(e -> {
            new TelaAutor();
            this.dispose();
        });

        itemEmprestimo.addActionListener(e -> {
            new TelaEmprestimo();
            this.dispose();
        });

        itemCategoria.addActionListener(e -> {
            new TelaCategoria();
            this.dispose();
        });

        itemUsuario.addActionListener(e -> {
            new TelaUsuario();
            this.dispose();
        });
    }

    // Método para criar o indicador de status da conexão do banco
    private void createDatabaseStatusIndicator() {
        statusPanel = new JPanel();
        statusPanel.setLayout(new BoxLayout(statusPanel, BoxLayout.Y_AXIS));
        statusPanel.setOpaque(false);

        // Panel para o indicador (bolinha + texto)
        JPanel indicatorPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        indicatorPanel.setOpaque(false);

        // Criar uma bolinha (círculo) para indicar o status
        statusLabel = new JLabel("●") {
            @Override
            public void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Determinar a cor baseada no status da conexão
                Color circleColor;
                try {
                    isConnected = model.DatabaseConnection.isConnectionAvailable();
                    if (isConnected) {
                        circleColor = Color.GREEN;
                    } else {
                        circleColor = Color.RED;
                    }
                } catch (Exception e) {
                    isConnected = false;
                    circleColor = Color.RED;
                }

                g2d.setColor(circleColor);
                g2d.fillOval(2, 2, 12, 12);
                g2d.dispose();
            }
        };

        statusLabel.setPreferredSize(new Dimension(16, 16));
        statusLabel.setToolTipText("Status da conexão com banco de dados");

        JLabel textLabel = new JLabel("Banco de Dados");
        textLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        textLabel.setForeground(Color.BLACK);

        indicatorPanel.add(statusLabel);
        indicatorPanel.add(textLabel);

        // Criar botão de reconexão (inicialmente invisível)
        reconnectButton = new JButton("Reconectar");
        reconnectButton.setFont(new Font("Arial", Font.PLAIN, 9));
        reconnectButton.setPreferredSize(new Dimension(80, 20));
        reconnectButton.setVisible(false);

        // Ação do botão de reconexão
        reconnectButton.addActionListener(e -> {
            reconnectButton.setText("...");
            reconnectButton.setEnabled(false);

            // Executar reconexão em thread separada para não travar a interface
            SwingUtilities.invokeLater(() -> {
                try {
                    // Tentar estabelecer conexão
                    boolean connected = attemptReconnection();

                    if (connected) {
                        JOptionPane.showMessageDialog(this, "Conexão estabelecida com sucesso!",
                                "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                        isConnected = true;
                        reconnectButton.setVisible(false);
                    } else {
                        JOptionPane.showMessageDialog(this, "Falha ao conectar com o banco de dados.",
                                "Erro", JOptionPane.ERROR_MESSAGE);
                        isConnected = false;
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Erro durante tentativa de conexão: " + ex.getMessage(),
                            "Erro", JOptionPane.ERROR_MESSAGE);
                    isConnected = false;
                } finally {
                    reconnectButton.setText("Reconectar");
                    reconnectButton.setEnabled(true);
                    statusLabel.repaint();
                    updateTooltipText();
                    updateReconnectButtonVisibility();
                }
            });
        });

        statusPanel.add(indicatorPanel);
        statusPanel.add(reconnectButton);

        // Timer para atualizar o status a cada 5 segundos
        statusTimer = new Timer(5000, e -> {
            statusLabel.repaint();
            updateTooltipText();
            updateReconnectButtonVisibility();
        });
        statusTimer.start();

        // Atualizar status inicial
        updateTooltipText();
        updateReconnectButtonVisibility();
    }

    // Método para atualizar o texto do tooltip
    private void updateTooltipText() {
        try {
            if (model.DatabaseConnection.isConnectionAvailable()) {
                statusLabel.setToolTipText("Banco de dados: CONECTADO");
                isConnected = true;
            } else {
                statusLabel.setToolTipText("Banco de dados: DESCONECTADO");
                isConnected = false;
            }
        } catch (Exception e) {
            statusLabel.setToolTipText("Banco de dados: ERRO");
            isConnected = false;
        }
    }

    // Método para controlar a visibilidade do botão de reconexão
    private void updateReconnectButtonVisibility() {
        if (reconnectButton != null) {
            reconnectButton.setVisible(!isConnected);
            statusPanel.revalidate();
            statusPanel.repaint();
        }
    }

    // Método para tentar reconectar ao banco de dados
    private boolean attemptReconnection() {
        try {
            // Tentar estabelecer uma nova conexão
            java.sql.Connection testConnection = model.DatabaseConnection.getConnection();
            if (testConnection != null && !testConnection.isClosed()) {
                model.DatabaseConnection.closeConnection(testConnection);
                System.out.println("Reconexão bem-sucedida!");
                return true;
            }
        } catch (Exception e) {
            System.err.println("Falha na reconexão: " + e.getMessage());
        }
        return false;
    }
}
