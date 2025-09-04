public class Livro {

    public String titulo;
    private String autor;
    protected double preco;
    int paginas;

    public Livro() {
        this.titulo = "Onça";
        this.autor = "Lucas";
        this.preco = 10.56;
        this.paginas = 90;
    }

    public Livro(String titulo, String autor, double preco, int paginas) {

        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
        this.paginas = paginas;
    }


    public void detalhesDoLivro(){

        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Preço: " + preco);
        System.out.println("Paginas: R$ " + paginas);
    }
}
