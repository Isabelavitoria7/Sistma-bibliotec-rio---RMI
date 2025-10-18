package view;

import controller.CategoriaController;
import model.Categoria;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaCategoria extends JFrame {
    private CategoriaController controller;
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField txtNome;
    private JButton btnSalvar, btnEditar, btnExcluir, btnLimpar, btnVoltar;
    private Categoria categoriaSelecionada;

    public TelaCategoria() {
        this.controller = new CategoriaController();
        initComponents();
        carregarTabela();
    }

    private void initComponents() {
        setTitle("Cadastro de Categorias");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Dados da Categoria"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panelForm.add(new JLabel("Nome da Categoria:"), gbc);
        gbc.gridx = 1;
        txtNome = new JTextField(20);
        panelForm.add(txtNome, gbc);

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
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        panelForm.add(panelBotoes, gbc);

        // Título acima da tabela
        JLabel lblCategoriasCadastrados = new JLabel("Categorias cadastrados");
        lblCategoriasCadastrados.setFont(new Font("Arial", Font.BOLD, 16));
        lblCategoriasCadastrados.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] colunas = { "ID", "Nome da Categoria" };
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
        panelCentral.add(lblCategoriasCadastrados, BorderLayout.NORTH);
        panelCentral.add(scrollPane, BorderLayout.CENTER);

        add(panelForm, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);

        configurarEventos();
        setVisible(true);
    }

    private void configurarEventos() {
        btnSalvar.addActionListener(e -> salvarCategoria());
        btnEditar.addActionListener(e -> editarCategoria());
        btnExcluir.addActionListener(e -> excluirCategoria());
        btnLimpar.addActionListener(e -> limparCampos());
        btnVoltar.addActionListener(e -> {
            new TelaPrincipal();
            dispose();
        });

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int linhaSelecionada = tabela.getSelectedRow();
                if (linhaSelecionada >= 0) {
                    selecionarCategoria(linhaSelecionada);
                }
            }
        });
    }

    private void salvarCategoria() {
        try {
            if (!validarCampos())
                return;
            Categoria categoria = new Categoria();
            categoria.setNome(txtNome.getText().trim());
            boolean resultado = controller.inserir(categoria);
            if (resultado) {
                JOptionPane.showMessageDialog(this, "Categoria salva com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao salvar categoria!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + e.getMessage());
        }
    }

    private void editarCategoria() {
        try {
            if (!validarCampos() || categoriaSelecionada == null)
                return;
            categoriaSelecionada.setNome(txtNome.getText().trim());
            boolean resultado = controller.atualizar(categoriaSelecionada);
            if (resultado) {
                JOptionPane.showMessageDialog(this, "Categoria atualizada com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar categoria!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + e.getMessage());
        }
    }

    private void excluirCategoria() {
        if (categoriaSelecionada == null)
            return;
        int opcao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir a categoria " + categoriaSelecionada.getNome() + "?",
                "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
        if (opcao == JOptionPane.YES_OPTION) {
            if (controller.excluir(categoriaSelecionada.getId())) {
                JOptionPane.showMessageDialog(this, "Categoria excluída com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao excluir categoria!");
            }
        }
    }

    private void selecionarCategoria(int linha) {
        int id = (Integer) modeloTabela.getValueAt(linha, 0);
        categoriaSelecionada = controller.buscarPorId(id);
        if (categoriaSelecionada != null) {
            txtNome.setText(categoriaSelecionada.getNome());
            btnEditar.setEnabled(true);
            btnExcluir.setEnabled(true);
            btnSalvar.setEnabled(false);
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        categoriaSelecionada = null;
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnSalvar.setEnabled(true);
        tabela.clearSelection();
    }

    private boolean validarCampos() {
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome da categoria é obrigatório!");
            txtNome.requestFocus();
            return false;
        }
        return true;
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        List<Categoria> categorias = controller.listarTodos();
        for (Categoria categoria : categorias) {
            Object[] linha = {
                    categoria.getId(),
                    categoria.getNome()
            };
            modeloTabela.addRow(linha);
        }
    }
}
