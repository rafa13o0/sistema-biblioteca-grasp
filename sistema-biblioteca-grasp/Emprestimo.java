import java.time.LocalDate;

public class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;

    // Construtor privado: Garante que a criação seja feita apenas pelo método de fábrica (Creator)
    private Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucaoPrevista = this.dataEmprestimo.plusDays(7);
    }
    
    // Método estático que o ControladorBiblioteca (Creator) irá chamar.
    public static Emprestimo criarEmprestimo(Livro livro, Usuario usuario) {
        return new Emprestimo(livro, usuario);
    }

    // Getters
    public Livro getLivro() { return livro; }
    public Usuario getUsuario() { return usuario; }

    public String getDetalhes() {
        return usuario.getNome() + " alugou '" + livro.getTitulo() + 
               "' (ISBN: " + livro.getIsbn() + ") em " + dataEmprestimo + 
               ", devolução prevista: " + dataDevolucaoPrevista;
    }
}