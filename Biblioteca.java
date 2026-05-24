import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nome;
    private List<Livro> livros;

    public Biblioteca(String nome) {
        this.nome = nome;
        this.livros = new ArrayList<Livro>();
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarLivro(Livro livro) {
        this.livros.add(livro);
    }

    public void removerLivro(Livro livro) {
        this.livros.remove(livro);
    }

    public List<Livro> getLivros() {
        return this.livros;
    }

    public void exibirLivros() {
        System.out.println("Biblioteca: " + this.nome);
        System.out.println("Livros cadastrados:");

        for (Livro livro : this.livros) {
            System.out.println("- " + livro.getTitulo());
        }
    }
}
