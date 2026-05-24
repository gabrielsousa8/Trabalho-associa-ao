import java.util.ArrayList;
import java.util.List;

public class Livro {
    private String titulo;
    private int anoPublicacao;
    private Autor autor;
    private List<Capitulo> capitulos;

    public Livro(String titulo, int anoPublicacao, Autor autor) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.autor = autor;
        this.capitulos = new ArrayList<Capitulo>();
    }

    public String getTitulo() {
        return this.titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnoPublicacao() {
        return this.anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public Autor getAutor() {
        return this.autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public void adicionarCapitulo(int numero, String titulo) {
        this.capitulos.add(new Capitulo(numero, titulo));
    }

    public List<Capitulo> getCapitulos() {
        return this.capitulos;
    }

    public void exibirDados() {
        System.out.println("Livro: " + this.titulo);
        System.out.println("Ano de publicacao: " + this.anoPublicacao);
        System.out.println("Autor: " + this.autor);
        System.out.println("Capitulos:");

        for (Capitulo capitulo : this.capitulos) {
            System.out.println("- " + capitulo);
        }
    }
}
