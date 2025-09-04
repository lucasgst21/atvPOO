public class Carro {

    public String marca;
    protected String modelo;
    int ano;
    private double preco;

    public Carro() {
        this.marca = "Fiat";
        this.modelo = "Uno";
        this.ano = 2010;
        this.preco = 1000.53;
    }

    public Carro(String marca, String modelo, int ano, double preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.preco = preco;
    }

    public void exibirDetalhes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Preço: R$ " + preco);
    }
}
