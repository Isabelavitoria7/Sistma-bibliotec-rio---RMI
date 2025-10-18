package view;

import controller.AutorController;
import model.Autor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaAutor extends JFrame {
    private AutorController controller;
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField txtPrimeiroNome, txtSegundoNome, txtNacionalidade;
    private JButton btnSalvar, btnEditar, btnExcluir, btnLimpar, btnVoltar;
    private Autor autorSelecionado;

    public TelaAutor() {
        this.controller = new AutorController();
        initComponents();
        carregarTabela();
    }

    private void initComponents() {
        setTitle("Cadastro de Autores");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel superior com formulário
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Dados do Autor"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Campos do formulário
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelForm.add(new JLabel("Primeiro Nome:"), gbc);
        gbc.gridx = 1;
        txtPrimeiroNome = new JTextField(15);
        panelForm.add(txtPrimeiroNome, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Segundo Nome:"), gbc);
        gbc.gridx = 3;
        txtSegundoNome = new JTextField(15);
        panelForm.add(txtSegundoNome, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panelForm.add(new JLabel("Nacionalidade:"), gbc);
        gbc.gridx = 1;
        txtNacionalidade = new JTextField(15);
        panelForm.add(txtNacionalidade, gbc);

        // Botões
        JPanel panelBotoes = new JPanel(new FlowLayout());
        btnSalvar = new JButton("Salvar");
        btnEditar = new JButton("Editar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");
        btnVoltar = new JButton("Voltar");

        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);

        panelBotoes.add(btnSalvar);
        panelBotoes.add(btnEditar);
        panelBotoes.add(btnExcluir);
        panelBotoes.add(btnLimpar);
        panelBotoes.add(btnVoltar);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 4;
        panelForm.add(panelBotoes, gbc);

        // Título acima da tabela
        JLabel lblAutoresCadastrados = new JLabel("Autores cadastrados");
        lblAutoresCadastrados.setFont(new Font("Arial", Font.BOLD, 16));
        lblAutoresCadastrados.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Tabela
        String[] colunas = { "ID", "Primeiro Nome", "Segundo Nome", "Nacionalidade" };
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(modeloTabela);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tabela);

        // Painel central para título + tabela
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BorderLayout());
        panelCentral.add(lblAutoresCadastrados, BorderLayout.NORTH);
        panelCentral.add(scrollPane, BorderLayout.CENTER);

        // Layout
        add(panelForm, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);

        // Eventos
        configurarEventos();

        setVisible(true);
    }

    private void configurarEventos() {
        btnSalvar.addActionListener(e -> salvarAutor());
        btnEditar.addActionListener(e -> editarAutor());
        btnExcluir.addActionListener(e -> excluirAutor());
        btnLimpar.addActionListener(e -> limparCampos());
        btnVoltar.addActionListener(e -> {
            new TelaPrincipal();
            dispose();
        });

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int linhaSelecionada = tabela.getSelectedRow();
                if (linhaSelecionada >= 0) {
                    selecionarAutor(linhaSelecionada);
                }
            }
        });
    }

    private void salvarAutor() {
        try {
            if (!validarCampos())
                return;
            Autor autor = new Autor();
            autor.setPrimeiroNome(txtPrimeiroNome.getText().trim());
            autor.setSegundoNome(txtSegundoNome.getText().trim());
            autor.setNacionalidade(txtNacionalidade.getText().trim());
            boolean resultado = controller.inserir(autor);
            if (resultado) {
                JOptionPane.showMessageDialog(this, "Autor salvo com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao salvar autor!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + e.getMessage());
        }
    }

    private void editarAutor() {
        try {
            if (!validarCampos() || autorSelecionado == null)
                return;
            autorSelecionado.setPrimeiroNome(txtPrimeiroNome.getText().trim());
            autorSelecionado.setSegundoNome(txtSegundoNome.getText().trim());
            autorSelecionado.setNacionalidade(txtNacionalidade.getText().trim());
            boolean resultado = controller.atualizar(autorSelecionado);
            if (resultado) {
                JOptionPane.showMessageDialog(this, "Autor atualizado com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar autor!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + e.getMessage());
        }
    }

    private void excluirAutor() {
        if (autorSelecionado == null)
            return;
        int opcao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir o autor " + autorSelecionado.getPrimeiroNome() + "?",
                "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
        if (opcao == JOptionPane.YES_OPTION) {
            if (controller.excluir(autorSelecionado.getId())) {
                JOptionPane.showMessageDialog(this, "Autor excluído com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao excluir autor!");
            }
        }
    }

    private void selecionarAutor(int linha) {
        int id = (Integer) modeloTabela.getValueAt(linha, 0);
        autorSelecionado = controller.buscarPorId(id);
        if (autorSelecionado != null) {
            txtPrimeiroNome.setText(autorSelecionado.getPrimeiroNome());
            txtSegundoNome.setText(autorSelecionado.getSegundoNome());
            txtNacionalidade
                    .setText(autorSelecionado.getNacionalidade() != null ? autorSelecionado.getNacionalidade() : "");
            btnEditar.setEnabled(true);
            btnExcluir.setEnabled(true);
            btnSalvar.setEnabled(false);
        }
    }

    private void limparCampos() {
        txtPrimeiroNome.setText("");
        txtSegundoNome.setText("");
        txtNacionalidade.setText("");
        autorSelecionado = null;
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnSalvar.setEnabled(true);
        tabela.clearSelection();
    }

    private boolean validarCampos() {
        if (txtPrimeiroNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Primeiro nome é obrigatório!");
            txtPrimeiroNome.requestFocus();
            return false;
        }
        if (txtSegundoNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Segundo nome é obrigatório!");
            txtSegundoNome.requestFocus();
            return false;
        }
        return true;
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        List<Autor> autores = controller.listarTodos();
        for (Autor autor : autores) {
            Object[] linha = {
                    autor.getId(),
                    autor.getPrimeiroNome(),
                    autor.getSegundoNome(),
                    autor.getNacionalidade() != null ? autor.getNacionalidade() : ""
            };
            modeloTabela.addRow(linha);
        }
    }
}
