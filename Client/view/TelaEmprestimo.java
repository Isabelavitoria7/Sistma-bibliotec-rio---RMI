package view;

import controller.EmprestimoController;
import model.Emprestimo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class TelaEmprestimo extends JFrame {
    private EmprestimoController controller = new EmprestimoController();
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField txtIdUsuario, txtNomeLivro, txtDataEmprestimo, txtDataDevolucao;
    private JButton btnSalvar, btnExcluir, btnLimpar, btnVoltar;
    private Emprestimo emprestimoSelecionado;

    public TelaEmprestimo() {
        // Garante que o controller está inicializado
        if (controller == null) {
            controller = new EmprestimoController();
        }
        initComponents();
        carregarTabela();
    }

    private void initComponents() {
        setTitle("Cadastro de Empréstimos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Dados do Empréstimo"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panelForm.add(new JLabel("ID Usuário:"), gbc);
        gbc.gridx = 1;
        txtIdUsuario = new JTextField(10);
        panelForm.add(txtIdUsuario, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panelForm.add(new JLabel("Nome do Livro:"), gbc);
        gbc.gridx = 1;
        txtNomeLivro = new JTextField(20);
        panelForm.add(txtNomeLivro, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panelForm.add(new JLabel("Data Empréstimo (dd/MM/yyyy):"), gbc);
        gbc.gridx = 1;
        txtDataEmprestimo = new JTextField(10);
        panelForm.add(txtDataEmprestimo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panelForm.add(new JLabel("Data Devolução (dd/MM/yyyy):"), gbc);
        gbc.gridx = 1;
        txtDataDevolucao = new JTextField(10);
        panelForm.add(txtDataDevolucao, gbc);

        JPanel panelBotoes = new JPanel(new FlowLayout());
        btnSalvar = new JButton("Salvar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");
        btnVoltar = new JButton("Voltar");

        btnExcluir.setEnabled(false);

        panelBotoes.add(btnSalvar);
        panelBotoes.add(btnExcluir);
        panelBotoes.add(btnLimpar);
        panelBotoes.add(btnVoltar);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panelForm.add(panelBotoes, gbc);

        String[] colunas = { "ID", "ID Usuário", "Nome do Livro", "Data Empréstimo", "Data Devolução" };
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(modeloTabela);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tabela);

        // Título acima da tabela
        JLabel lblEmprestimosRealizados = new JLabel("Empréstimos realizados");
        lblEmprestimosRealizados.setFont(new Font("Arial", Font.BOLD, 16));
        lblEmprestimosRealizados.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Painel central para título + tabela
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BorderLayout());
        panelCentral.add(lblEmprestimosRealizados, BorderLayout.NORTH);
        panelCentral.add(scrollPane, BorderLayout.CENTER);

        add(panelForm, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);

        configurarEventos();
        setVisible(true);
    }

    private void configurarEventos() {
        btnSalvar.addActionListener(e -> salvarEmprestimo());
        btnExcluir.addActionListener(e -> excluirEmprestimo());
        btnLimpar.addActionListener(e -> limparCampos());
        btnVoltar.addActionListener(e -> {
            new TelaPrincipal();
            dispose();
        });

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int linhaSelecionada = tabela.getSelectedRow();
                if (linhaSelecionada >= 0) {
                    selecionarEmprestimo(linhaSelecionada);
                }
            }
        });
    }

    private void salvarEmprestimo() {
        try {
            if (!validarCampos())
                return;
            Emprestimo emp = new Emprestimo();
            emp.setIdUsuario(Integer.parseInt(txtIdUsuario.getText().trim()));
            int idLivro = buscarIdLivroPorNome(txtNomeLivro.getText().trim());
            if (idLivro == -1) {
                JOptionPane.showMessageDialog(this, "Livro não encontrado! Cadastre o livro antes.");
                return;
            }
            emp.setIdLivro(idLivro);
            if (!txtDataEmprestimo.getText().trim().isEmpty()) {
                emp.setDataEmprestimo(
                        LocalDate.parse(txtDataEmprestimo.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }
            if (!txtDataDevolucao.getText().trim().isEmpty()) {
                emp.setDataDevolucao(
                        LocalDate.parse(txtDataDevolucao.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }
            boolean resultado = controller.inserir(emp);
            if (resultado) {
                JOptionPane.showMessageDialog(this, "Empréstimo salvo com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao salvar empréstimo!");
            }
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Data deve estar no formato dd/MM/yyyy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + e.getMessage());
        }
    }

    private void excluirEmprestimo() {
        if (emprestimoSelecionado == null)
            return;
        int opcao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir o empréstimo?",
                "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
        if (opcao == JOptionPane.YES_OPTION) {
            if (controller.excluir(emprestimoSelecionado.getId())) {
                JOptionPane.showMessageDialog(this, "Empréstimo excluído com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao excluir empréstimo!");
            }
        }
    }

    private void selecionarEmprestimo(int linha) {
        int id = (Integer) modeloTabela.getValueAt(linha, 0);
        emprestimoSelecionado = controller.buscarPorId(id);
        if (emprestimoSelecionado != null) {
            txtIdUsuario.setText(String.valueOf(emprestimoSelecionado.getIdUsuario()));
            txtNomeLivro.setText(buscarNomeLivroPorId(emprestimoSelecionado.getIdLivro()));
            txtDataEmprestimo.setText(emprestimoSelecionado.getDataEmprestimo() != null
                    ? emprestimoSelecionado.getDataEmprestimo().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                    : "");
            txtDataDevolucao.setText(emprestimoSelecionado.getDataDevolucao() != null
                    ? emprestimoSelecionado.getDataDevolucao().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                    : "");
            btnExcluir.setEnabled(true);
            btnSalvar.setEnabled(false);
        }
    }

    private void limparCampos() {
        txtIdUsuario.setText("");
        txtNomeLivro.setText("");
        txtDataEmprestimo.setText("");
        txtDataDevolucao.setText("");
        emprestimoSelecionado = null;
        btnExcluir.setEnabled(false);
        btnSalvar.setEnabled(true);
        tabela.clearSelection();
    }

    private boolean validarCampos() {
        if (txtIdUsuario.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID do usuário é obrigatório!");
            txtIdUsuario.requestFocus();
            return false;
        }
        try {
            int idUsuario = Integer.parseInt(txtIdUsuario.getText().trim());
            if (idUsuario <= 0)
                throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID do usuário deve ser um número positivo!");
            txtIdUsuario.requestFocus();
            return false;
        }
        if (txtNomeLivro.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome do livro é obrigatório!");
            txtNomeLivro.requestFocus();
            return false;
        }
        if (!txtDataEmprestimo.getText().trim().isEmpty()) {
            try {
                LocalDate.parse(txtDataEmprestimo.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this, "Data de empréstimo deve estar no formato dd/MM/yyyy!");
                txtDataEmprestimo.requestFocus();
                return false;
            }
        }
        if (!txtDataDevolucao.getText().trim().isEmpty()) {
            try {
                LocalDate.parse(txtDataDevolucao.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this, "Data de devolução deve estar no formato dd/MM/yyyy!");
                txtDataDevolucao.requestFocus();
                return false;
            }
        }
        return true;
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        List<Emprestimo> emprestimos = controller.listarTodos();
        for (Emprestimo emp : emprestimos) {
            String nomeLivro = buscarNomeLivroPorId(emp.getIdLivro());
            Object[] linha = {
                    emp.getId(),
                    emp.getIdUsuario(),
                    nomeLivro,
                    emp.getDataEmprestimo() != null
                            ? emp.getDataEmprestimo().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                            : "",
                    emp.getDataDevolucao() != null
                            ? emp.getDataDevolucao().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                            : ""
            };
            modeloTabela.addRow(linha);
        }

    }

    // Busca o ID do livro pelo nome
    private int buscarIdLivroPorNome(String nomeLivro) {
        controller.LivroController livroController = new controller.LivroController();
        java.util.List<model.Livro> livros = livroController.listarTodos();
        for (model.Livro livro : livros) {
            if (livro.getNomeLivro().equalsIgnoreCase(nomeLivro)) {
                return livro.getId();
            }
        }
        return -1;
    }

    // Busca o nome do livro pelo ID
    private String buscarNomeLivroPorId(int idLivro) {
        controller.LivroController livroController = new controller.LivroController();
        model.Livro livro = livroController.buscarPorId(idLivro);
        if (livro != null) {
            return livro.getNomeLivro();
        }
        return "";
    }
}
