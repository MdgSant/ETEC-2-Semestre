import java.util.Scanner;

public class TesteLivro
{
    public static void main(String[] args) {
        Scanner ler  = new Scanner(System.in);

        Livro meuLivro = new Livro();
        meuLivro.Titulo = "Harry Potter";
        meuLivro.Editora = "Rocco";
        meuLivro.Valor = 35.99;
        meuLivro.Paginas = 208;
        meuLivro.Resumo = "Harry potter é coisa de nerd";
        meuLivro.Autor = "Racista Rowling";
        meuLivro.TipoCapa = "Capa Dura";
        System.out.println(meuLivro.Titulo + " foi escrito por " + meuLivro.Autor + " tem " + meuLivro.Paginas + " paginas");



        Livro livroDaFatima = new Livro();
        livroDaFatima.Titulo = "Java";
        Livro favorito = new Livro();
    }
}
