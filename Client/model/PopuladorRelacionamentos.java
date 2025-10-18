package model;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

/**
 * Classe utilitária para popular automaticamente as tabelas de relacionamento
 * motorista_rotas e motoristas_veiculos após a inserção de dados nas tabelas
 * principais.
 */
public class PopuladorRelacionamentos {

    private UsuarioDAO usuarioDAO;
    private LivroDAO livroDAO;
    private EmprestimoDAO emprestimoDAO;
    private Random random;

    public PopuladorRelacionamentos() {
        this.usuarioDAO = new UsuarioDAO();
        this.livroDAO = new LivroDAO();
        this.emprestimoDAO = new EmprestimoDAO();
        this.random = new Random();
    }

    /**
     * Popula automaticamente a tabela de empréstimos baseado nos dados existentes
     */
    public void popularEmprestimos() {
        System.out.println("=== Iniciando população da tabela de empréstimos ===");

        List<Usuario> usuarios = usuarioDAO.listarTodos();
        List<Livro> livros = livroDAO.listarTodos();

        if (usuarios.isEmpty()) {
            System.out.println("❌ Nenhum usuário encontrado. Cadastre usuários primeiro.");
            return;
        }

        if (livros.isEmpty()) {
            System.out.println("❌ Nenhum livro encontrado. Cadastre livros primeiro.");
            return;
        }

        int emprestimosAdicionados = 0;
        for (Usuario usuario : usuarios) {
            // Cada usuário pega emprestado 1-3 livros aleatórios
            int numLivros = random.nextInt(3) + 1;
            for (int i = 0; i < numLivros && i < livros.size(); i++) {
                Livro livro = livros.get(random.nextInt(livros.size()));
                LocalDate dataEmprestimo = gerarDataAleatoria();
                LocalDate dataDevolucao = dataEmprestimo.plusDays(random.nextInt(15) + 1); // 1 a 15 dias depois
                Emprestimo emp = new Emprestimo(usuario.getId(), livro.getId(), dataEmprestimo, dataDevolucao);
                emprestimoDAO.inserir(emp);
                emprestimosAdicionados++;
            }
        }
        System.out.println("Total de empréstimos adicionados: " + emprestimosAdicionados);
    }

    /**
     * Gera uma data aleatória nos últimos 6 meses
     */
    private LocalDate gerarDataAleatoria() {
        LocalDate hoje = LocalDate.now();
        int diasParaTras = random.nextInt(180); // 0 a 180 dias atrás
        return hoje.minusDays(diasParaTras);
    }

    /**
     * Limpa todos os empréstimos existentes (use com cuidado!)
     */
    public void limparEmprestimos() {
        System.out.println("=== Limpando todos os empréstimos ===");
        try {
            String sql = "DELETE FROM emprestimos";
            java.sql.Connection conn = DatabaseConnection.getConnection();
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
            int deleted = stmt.executeUpdate();
            System.out.println("✅ Empréstimos removidos: " + deleted);
            DatabaseConnection.closeConnection(conn);
        } catch (Exception e) {
            System.err.println("❌ Erro ao limpar empréstimos: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Exibe estatísticas dos empréstimos
     */
    public void exibirEstatisticas() {
        System.out.println("\n=== Estatísticas dos Empréstimos ===");
        try {
            java.sql.Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT COUNT(*) FROM emprestimos";
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
            java.sql.ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                System.out.println("Total de empréstimos: " + rs.getInt(1));
            }
            DatabaseConnection.closeConnection(conn);
        } catch (Exception e) {
            System.err.println("❌ Erro ao obter estatísticas: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Popula empréstimos automaticamente quando um novo usuário é inserido
     */
    public void popularEmprestimosParaNovoUsuario(int idUsuario) {
        try {
            Usuario usuario = usuarioDAO.buscarPorId(idUsuario);
            if (usuario == null)
                return;
            List<Livro> livros = livroDAO.listarTodos();
            if (!livros.isEmpty()) {
                int numLivros = random.nextInt(3) + 1;
                for (int i = 0; i < numLivros && i < livros.size(); i++) {
                    Livro livro = livros.get(random.nextInt(livros.size()));
                    LocalDate dataEmprestimo = gerarDataAleatoria();
                    LocalDate dataDevolucao = dataEmprestimo.plusDays(random.nextInt(15) + 1);
                    Emprestimo emp = new Emprestimo(usuario.getId(), livro.getId(), dataEmprestimo, dataDevolucao);
                    emprestimoDAO.inserir(emp);
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao popular empréstimos automáticos: " + e.getMessage());
        }
    }

    /**
     * Popula empréstimos automaticamente quando um novo livro é inserido
     */
    public void popularEmprestimosParaNovoLivro(int idLivro) {
        try {
            Livro livro = livroDAO.buscarPorId(idLivro);
            if (livro == null)
                return;
            List<Usuario> usuarios = usuarioDAO.listarTodos();
            if (!usuarios.isEmpty()) {
                int numUsuarios = random.nextInt(3) + 1;
                for (int i = 0; i < numUsuarios && i < usuarios.size(); i++) {
                    Usuario usuario = usuarios.get(random.nextInt(usuarios.size()));
                    LocalDate dataEmprestimo = gerarDataAleatoria();
                    LocalDate dataDevolucao = dataEmprestimo.plusDays(random.nextInt(15) + 1);
                    Emprestimo emp = new Emprestimo(usuario.getId(), livro.getId(), dataEmprestimo, dataDevolucao);
                    emprestimoDAO.inserir(emp);
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao popular empréstimos automáticos: " + e.getMessage());
        }
    }
}
