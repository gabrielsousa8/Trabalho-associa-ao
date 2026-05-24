public class ProgramaBiblioteca {
    public static void main(String[] args) {
        Autor autor = new Autor("Machado de Assis", "Brasileiro");

        Livro livro = new Livro("Dom Casmurro", 1899, autor);
        livro.adicionarCapitulo(1, "Do titulo");
        livro.adicionarCapitulo(2, "Do livro");
        livro.adicionarCapitulo(3, "A denuncia");

        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");
        biblioteca.adicionarLivro(livro);

        biblioteca.exibirLivros();
        System.out.println();
        livro.exibirDados();
    }
}
