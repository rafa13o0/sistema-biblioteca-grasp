import java.util.ArrayList;
import java.util.List;

// APLICAÇÃO DO PADRÃO GRASP: CONTROLLER
// Justificativa: Esta classe é o ponto de entrada para todas as operações do sistema.
// Ela recebe requisições (como 'alugarLivro') e coordena as classes internas.
// Isso garante Baixo Acoplamento (Low Coupling) entre a interface de usuário (Main) e a lógica de negócios.
public class ControladorBiblioteca {
    private List<Livro> catalogo;
    private List<Usuario> usuarios;
    private List<Emprestimo> emprestimosAtivos;

    public ControladorBiblioteca() {
        this.catalogo = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.emprestimosAtivos = new ArrayList<>();
    }

    // --- Métodos de Suporte ---
    public void adicionarLivro(String titulo, String isbn) {
        catalogo.add(new Livro(titulo, isbn));
    }

    public void adicionarUsuario(int id, String nome) {
        usuarios.add(new Usuario(id, nome));
    }
    
    private Livro buscarLivro(String isbn) {
        for (Livro l : catalogo) {
            if (l.getIsbn().equals(isbn)) {
                return l;
            }
        }
        return null;
    }
    
    private Usuario buscarUsuario(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    // --- Métodos de Operação Principal (Controller) ---
    public String alugarLivro(String isbnLivro, int idUsuario) {
        Livro livro = buscarLivro(isbnLivro);
        Usuario usuario = buscarUsuario(idUsuario);

        if (livro == null || usuario == null) {
            return "ERRO: Livro ou Usuário não encontrado.";
        }
        
        if (!livro.isDisponivel()) {
            return "ERRO: O livro '" + livro.getTitulo() + "' não está disponível para empréstimo.";
        }

        // APLICAÇÃO DO PADRÃO GRASP: CREATOR
        // Justificativa: O ControladorBiblioteca atua como o Creator do objeto Emprestimo
        // porque é ele quem gerencia a coleção de emprestimos ativos e possui todas
        // as informações (Livro e Usuario) necessárias no momento da criação.
        Emprestimo novoEmprestimo = Emprestimo.criarEmprestimo(livro, usuario);
        
        livro.setDisponivel(false); 
        emprestimosAtivos.add(novoEmprestimo); 
        
        return "SUCESSO: Livro alugado. " + novoEmprestimo.getDetalhes();
    }
    
    public String devolverLivro(String isbnLivro) {
        Livro livro = buscarLivro(isbnLivro);
        if (livro == null) {
            return "ERRO: Livro não encontrado.";
        }

        if (livro.isDisponivel()) {
            return "ERRO: O livro '" + livro.getTitulo() + "' já está no acervo.";
        }
        
        // Remove o empréstimo da lista de ativos
        emprestimosAtivos.removeIf(e -> e.getLivro().getIsbn().equals(isbnLivro));
        livro.setDisponivel(true); // Livro volta a estar disponível
        
        return "SUCESSO: Livro '" + livro.getTitulo() + "' devolvido e disponível no acervo.";
    }
}