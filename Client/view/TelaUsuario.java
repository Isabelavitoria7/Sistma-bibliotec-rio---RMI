package view;

import controller.UsuarioController;
import model.Usuario;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class TelaUsuario extends JFrame {
    private UsuarioController controller;
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField txtPrimeiroNome, txtSegundoNome, txtEndereco, txtNumTelefone, txtEmail, txtCidade, txtEstado,
            txtDataNascimento;
    private JButton btnSalvar, btnEditar, btnExcluir, btnLimpar, btnVoltar;
    private Usuario usuarioSelecionado;

    public TelaUsuario() {
        this.controller = new UsuarioController();
        initComponents();
        carregarTabela();
    }

    private void initComponents() {
        setTitle("Cadastro de Usuários");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Dados do Usuário"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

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
        panelForm.add(new JLabel("Endereço:"), gbc);
        gbc.gridx = 1;
        txtEndereco = new JTextField(15);
        panelForm.add(txtEndereco, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Telefone:"), gbc);
        gbc.gridx = 3;
        txtNumTelefone = new JTextField(15);
        panelForm.add(txtNumTelefone, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panelForm.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        txtEmail = new JTextField(15);
        panelForm.add(txtEmail, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Cidade:"), gbc);
        gbc.gridx = 3;
        txtCidade = new JTextField(15);
        panelForm.add(txtCidade, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panelForm.add(new JLabel("Estado:"), gbc);
        gbc.gridx = 1;
        txtEstado = new JTextField(15);
        panelForm.add(txtEstado, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("Data Nascimento (dd/MM/yyyy):"), gbc);
        gbc.gridx = 3;
        txtDataNascimento = new JTextField(15);
        panelForm.add(txtDataNascimento, gbc);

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
        gbc.gridy = 4;
        gbc.gridwidth = 4;
        panelForm.add(panelBotoes, gbc);

        // Título acima da tabela
        JLabel lblUsuariosCadastrados = new JLabel("Usuários cadastrados");
        lblUsuariosCadastrados.setFont(new Font("Arial", Font.BOLD, 16));
        lblUsuariosCadastrados.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] colunas = { "ID", "Primeiro Nome", "Segundo Nome", "Endereço", "Telefone", "Email", "Cidade", "Estado",
                "Data Nascimento" };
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
        panelCentral.add(lblUsuariosCadastrados, BorderLayout.NORTH);
        panelCentral.add(scrollPane, BorderLayout.CENTER);

        add(panelForm, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);

        configurarEventos();
        setVisible(true);
    }

    private void configurarEventos() {
        btnSalvar.addActionListener(e -> salvarUsuario());
        btnEditar.addActionListener(e -> editarUsuario());
        btnExcluir.addActionListener(e -> excluirUsuario());
        btnLimpar.addActionListener(e -> limparCampos());
        btnVoltar.addActionListener(e -> {
            new TelaPrincipal();
            dispose();
        });
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int linhaSelecionada = tabela.getSelectedRow();
                if (linhaSelecionada >= 0) {
                    selecionarUsuario(linhaSelecionada);
                }
            }
        });
    }

    private void salvarUsuario() {
        try {
            if (!validarCampos())
                return;
            Usuario usuario = new Usuario();
            usuario.setPrimeiroNome(txtPrimeiroNome.getText().trim());
            usuario.setSegundoNome(txtSegundoNome.getText().trim());
            usuario.setEndereco(txtEndereco.getText().trim());
            usuario.setNumTelefone(txtNumTelefone.getText().trim());
            usuario.setEmail(txtEmail.getText().trim());
            usuario.setCidade(txtCidade.getText().trim());
            usuario.setEstado(txtEstado.getText().trim());
            if (!txtDataNascimento.getText().trim().isEmpty()) {
                usuario.setDataNascimento(
                        LocalDate.parse(txtDataNascimento.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }
            boolean resultado = controller.inserir(usuario);
            if (resultado) {
                JOptionPane.showMessageDialog(this, "Usuário salvo com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao salvar usuário!");
            }
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Data deve estar no formato dd/MM/yyyy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + e.getMessage());
        }
    }

    private void editarUsuario() {
        try {
            if (!validarCampos() || usuarioSelecionado == null)
                return;
            usuarioSelecionado.setPrimeiroNome(txtPrimeiroNome.getText().trim());
            usuarioSelecionado.setSegundoNome(txtSegundoNome.getText().trim());
            usuarioSelecionado.setEndereco(txtEndereco.getText().trim());
            usuarioSelecionado.setNumTelefone(txtNumTelefone.getText().trim());
            usuarioSelecionado.setEmail(txtEmail.getText().trim());
            usuarioSelecionado.setCidade(txtCidade.getText().trim());
            usuarioSelecionado.setEstado(txtEstado.getText().trim());
            if (!txtDataNascimento.getText().trim().isEmpty()) {
                usuarioSelecionado.setDataNascimento(
                        LocalDate.parse(txtDataNascimento.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }
            boolean resultado = controller.atualizar(usuarioSelecionado);
            if (resultado) {
                JOptionPane.showMessageDialog(this, "Usuário atualizado com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar usuário!");
            }
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Data deve estar no formato dd/MM/yyyy!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + e.getMessage());
        }
    }

    private void excluirUsuario() {
        if (usuarioSelecionado == null)
            return;
        int opcao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir o usuário " + usuarioSelecionado.getPrimeiroNome() + "?",
                "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
        if (opcao == JOptionPane.YES_OPTION) {
            if (controller.excluir(usuarioSelecionado.getId())) {
                JOptionPane.showMessageDialog(this, "Usuário excluído com sucesso!");
                limparCampos();
                carregarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao excluir usuário!");
            }
        }
    }

    private void selecionarUsuario(int linha) {
        int id = (Integer) modeloTabela.getValueAt(linha, 0);
        usuarioSelecionado = controller.buscarPorId(id);
        if (usuarioSelecionado != null) {
            txtPrimeiroNome.setText(usuarioSelecionado.getPrimeiroNome());
            txtSegundoNome.setText(usuarioSelecionado.getSegundoNome());
            txtEndereco.setText(usuarioSelecionado.getEndereco());
            txtNumTelefone.setText(usuarioSelecionado.getNumTelefone());
            txtEmail.setText(usuarioSelecionado.getEmail());
            txtCidade.setText(usuarioSelecionado.getCidade());
            txtEstado.setText(usuarioSelecionado.getEstado());
            txtDataNascimento.setText(usuarioSelecionado.getDataNascimento() != null
                    ? usuarioSelecionado.getDataNascimento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                    : "");
            btnEditar.setEnabled(true);
            btnExcluir.setEnabled(true);
            btnSalvar.setEnabled(false);
        }
    }

    private void limparCampos() {
        txtPrimeiroNome.setText("");
        txtSegundoNome.setText("");
        txtEndereco.setText("");
        txtNumTelefone.setText("");
        txtEmail.setText("");
        txtCidade.setText("");
        txtEstado.setText("");
        txtDataNascimento.setText("");
        usuarioSelecionado = null;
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
        if (txtEndereco.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Endereço é obrigatório!");
            txtEndereco.requestFocus();
            return false;
        }
        if (txtNumTelefone.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Telefone é obrigatório!");
            txtNumTelefone.requestFocus();
            return false;
        }
        if (txtEmail.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email é obrigatório!");
            txtEmail.requestFocus();
            return false;
        }
        if (txtCidade.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cidade é obrigatória!");
            txtCidade.requestFocus();
            return false;
        }
        if (txtEstado.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Estado é obrigatório!");
            txtEstado.requestFocus();
            return false;
        }
        if (!txtDataNascimento.getText().trim().isEmpty()) {
            try {
                LocalDate.parse(txtDataNascimento.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this, "Data de nascimento deve estar no formato dd/MM/yyyy!");
                txtDataNascimento.requestFocus();
                return false;
            }
        }
        return true;
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        List<Usuario> usuarios = controller.listarTodos();
        for (Usuario usuario : usuarios) {
            Object[] linha = {
                    usuario.getId(),
                    usuario.getPrimeiroNome(),
                    usuario.getSegundoNome(),
                    usuario.getEndereco(),
                    usuario.getNumTelefone(),
                    usuario.getEmail(),
                    usuario.getCidade(),
                    usuario.getEstado(),
                    usuario.getDataNascimento() != null
                            ? usuario.getDataNascimento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                            : ""
            };
            modeloTabela.addRow(linha);
        }
    }
}
