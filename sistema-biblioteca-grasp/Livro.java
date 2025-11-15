public class Livro {
    private String titulo;
    private String isbn;
    private boolean disponivel;

    public Livro(String titulo, String isbn) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.disponivel = true;
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getIsbn() { return isbn; }
    public boolean isDisponivel() { return disponivel; }

    // Setters
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
}