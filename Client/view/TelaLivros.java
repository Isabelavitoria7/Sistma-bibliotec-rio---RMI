package view;

import controller.LivroController;
import model.Livro;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaLivros extends JFrame {
    private String buscarNomeAutorPorId(int idAutor) {
        controller.AutorController autorController = new controller.AutorController();
        model.Autor autor = autorController.buscarPorId(idAutor);
        if (autor != null) {
            return autor.getPrimeiroNome() + (autor.getSegundoNome() != null ? " " + autor.getSegundoNome() : "");
        }
        return "";
    }

    private String buscarNomeCategoriaPorId(int idCategoria) {
        controller.CategoriaController categoriaController = new controller.CategoriaController();
        model.Categoria categoria = categoriaController.buscarPorId(idCategoria);
        if (categoria != null) {
            return categoria.getNome();
        }
        return "";
    }

    private LivroController controller;
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField txtNomeLivro, txtNomeAutor, txtNomeCategoria;
    private JButton btnSalvar, btnEditar, btnExcluir, btnLimpar, btnVoltar;
    private Livro livroSelecionado;

    public TelaLivros() {
        this.controller = new LivroController();
        initComponents();
        carregarTabela();
    }

    private void initComponents() {
        setTitle("Cadastro de Livros");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel superior com formulário
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Dados do Livro"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Campos do formulário
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelForm.add(new JLabel("Nome do Livro:"), gbc);
        gbc.gridx = 1;
        txtNomeLivro = new JTextField(30);
        panelForm.add(txtNomeLivro, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panelForm.add(new JLabel("Nome do Autor:"), gbc);
        gbc.gridx = 1;
        txtNomeAutor = new JTextField(20);
        panelForm.add(txtNomeAutor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panelForm.add(new JLabel("Nome da Categoria:"), gbc);
        gbc.gridx = 1;
        txtNomeCategoria = new JTextField(20);
        panelForm.add(txtNomeCategoria, gbc);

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
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panelForm.add(panelBotoes, gbc);

        // Título acima da tabela
        JLabel lblLivrosCadastrados = new JLabel("Livros cadastrados");
        lblLivrosCadastrados.setFont(new Font("Arial", Font.BOLD, 16));
        lblLivrosCadastrados.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Tabela
        String[] colunas = { "ID", "Nome do Livro", "Nome do Autor", "Nome da Categoria" };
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
        panelCentral.add(lblLivrosCadastrados, BorderLayout.NORTH);
        panelCentral.add(scrollPane, BorderLayout.CENTER);

        // Layout
        add(panelForm, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);

        // Eventos
        configurarEventos();

        setVisible(true);
    }

    private void configurarEventos() {
        btnSalvar.addActionListener(e -> salvarLivro());
        btnEditar.addActionListener(e -> editarLivro());
        btnExcluir.addActionListener(e -> excluirLivro());
        btnLimpar.addActionListener(e -> limparCampos());
        btnVoltar.addActionListener(e -> {
            new TelaPrincipal();
            dispose();
        });

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int linhaSelecionada = tabela.getSelectedRow();
                if (linhaSelecionada >= 0) {
                    selecionarLivro(linhaSelecionada);
                }
            }
        });
    }

    private void salvarLivro() {
        try {
            if (!validarCampos())
                return;
            String nomeAutor = txtNomeAutor.getText().trim();
            String nomeCategoria = txtNomeCategoria.getText().trim();
            int idAutor = buscarIdAutorPorNome(nomeAutor);
            int idCategoria = buscarIdCategoriaPorNome(nomeCategoria);
            if (idAutor == -1) {
                JOptionPane.showMessageDialog(this, "Autor não encontrado! Cadastre o autor antes.");
                return;
            }
            if (idCategoria == -1) {
                JOptionPane.showMessageDialog(this, "Categoria não encontrada! Cadastre a categoria antes.");
                return;
            }
            Livro livro = new Livro();
            livro.setNomeLivro(txtNomeLivro.getText().trim());
            livro.setIdAutor(idAutor);
            livro.setIdCategoria(idCategoria);
            boolean resultado = controller.inserir(livro);
            if (resultado) {
                JOptionPane.showMessageDialog(this, "Livro salvo com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao salvar livro!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + e.getMessage());
        }
    }

    private int buscarIdAutorPorNome(String nomeAutor) {
        // Considera nome completo: primeiro e segundo nome separados por espaço
        if (nomeAutor == null || nomeAutor.trim().isEmpty()) {
            return -1;
        }
        String[] partes = nomeAutor.trim().split(" ", 2);
        String primeiroNome = partes[0];
        String segundoNome = partes.length > 1 ? partes[1] : "";
        controller.AutorController autorController = new controller.AutorController();
        java.util.List<model.Autor> autores = autorController.listarTodos();
        for (model.Autor autor : autores) {
            if (autor.getPrimeiroNome().equalsIgnoreCase(primeiroNome)
                    && autor.getSegundoNome().equalsIgnoreCase(segundoNome)) {
                return autor.getId();
            }
        }
        return -1;
    }

    private int buscarIdCategoriaPorNome(String nomeCategoria) {
        controller.CategoriaController categoriaController = new controller.CategoriaController();
        java.util.List<model.Categoria> categorias = categoriaController.buscarPorNome(nomeCategoria);
        if (categorias != null && !categorias.isEmpty()) {
            return categorias.get(0).getId();
        }
        return -1;
    }

    private void editarLivro() {
        try {
            if (!validarCampos() || livroSelecionado == null)
                return;
            livroSelecionado.setNomeLivro(txtNomeLivro.getText().trim());
            int idAutor = buscarIdAutorPorNome(txtNomeAutor.getText().trim());
            int idCategoria = buscarIdCategoriaPorNome(txtNomeCategoria.getText().trim());
            if (idAutor == -1) {
                JOptionPane.showMessageDialog(this, "Autor não encontrado! Cadastre o autor antes.");
                return;
            }
            if (idCategoria == -1) {
                JOptionPane.showMessageDialog(this, "Categoria não encontrada! Cadastre a categoria antes.");
                return;
            }
            livroSelecionado.setIdAutor(idAutor);
            livroSelecionado.setIdCategoria(idCategoria);

            boolean resultado = controller.atualizar(livroSelecionado);
            if (resultado) {
                JOptionPane.showMessageDialog(this, "Livro atualizado com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar livro!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + e.getMessage());
        }
    }

    private void excluirLivro() {
        if (livroSelecionado == null)
            return;
        int opcao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir o livro " + livroSelecionado.getNomeLivro() + "?",
                "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
        if (opcao == JOptionPane.YES_OPTION) {
            if (controller.excluir(livroSelecionado.getId())) {
                JOptionPane.showMessageDialog(this, "Livro excluído com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao excluir livro!");
            }
        }
    }

    private void selecionarLivro(int linha) {
        int id = (Integer) modeloTabela.getValueAt(linha, 0);
        livroSelecionado = controller.buscarPorId(id);
        if (livroSelecionado != null) {
            txtNomeLivro.setText(livroSelecionado.getNomeLivro());
            // Busca nome do autor e categoria pelos IDs
            txtNomeAutor.setText(buscarNomeAutorPorId(livroSelecionado.getIdAutor()));
            txtNomeCategoria.setText(buscarNomeCategoriaPorId(livroSelecionado.getIdCategoria()));
            btnEditar.setEnabled(true);
            btnExcluir.setEnabled(true);
            btnSalvar.setEnabled(false);
        }
    }

    private void limparCampos() {
        txtNomeLivro.setText("");
        txtNomeAutor.setText("");
        txtNomeCategoria.setText("");
        livroSelecionado = null;
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnSalvar.setEnabled(true);
        tabela.clearSelection();
    }

    private boolean validarCampos() {
        if (txtNomeLivro.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome do livro é obrigatório!");
            txtNomeLivro.requestFocus();
            return false;
        }
        if (txtNomeAutor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome do autor é obrigatório!");
            txtNomeAutor.requestFocus();
            return false;
        }
        if (txtNomeCategoria.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome da categoria é obrigatório!");
            txtNomeCategoria.requestFocus();
            return false;
        }
        return true;
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        List<Livro> livros = controller.listarTodos();
        for (Livro livro : livros) {
            String nomeAutor = buscarNomeAutorPorId(livro.getIdAutor());
            String nomeCategoria = buscarNomeCategoriaPorId(livro.getIdCategoria());
            Object[] linha = {
                    livro.getId(),
                    livro.getNomeLivro(),
                    nomeAutor,
                    nomeCategoria
            };
            modeloTabela.addRow(linha);
        }
    }
}
