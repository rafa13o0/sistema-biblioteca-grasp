public class SistemaBiblioteca {
    public static void main(String[] args) {
        // O Main interage APENAS com o ControladorBiblioteca, seguindo o padrão Controller
        ControladorBiblioteca controlador = new ControladorBiblioteca();
        
        // Adicionar dados iniciais
        controlador.adicionarUsuario(101, "Alice");
        controlador.adicionarUsuario(102, "Bob");
        controlador.adicionarLivro("Clean Code", "978-0132350884");
        controlador.adicionarLivro("Padrões de Projeto", "978-0201633610");
        
        System.out.println("--- Sistema de Biblioteca GRASP ---");
        System.out.println("Total de livros no acervo: 2\n");

        // Simulação 1: Aluguel
        System.out.println(">> Tenta alugar Livro 1 (Alice):");
        System.out.println(controlador.alugarLivro("978-0132350884", 101)); 

        // Simulação 2: Tentativa de aluguel indisponível
        System.out.println("\n>> Tenta alugar Livro 1 novamente (Bob):");
        System.out.println(controlador.alugarLivro("978-0132350884", 102)); 
        
        // Simulação 3: Devolução
        System.out.println("\n>> Devolve Livro 1 (Alice):");
        System.out.println(controlador.devolverLivro("978-0132350884")); 
        
        // Simulação 4: Aluguel após devolução
        System.out.println("\n>> Tenta alugar Livro 1 novamente (Bob):");
        System.out.println(controlador.alugarLivro("978-0132350884", 102));
    }
}