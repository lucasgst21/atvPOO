public class Main {
    public static void main(String[] args) {

        //Carro
        Carro carro1 = new Carro();
        Carro carro2 = new Carro("Fiat", "Uno", 2010, 1000.54);
        carro2.exibirDetalhes();

        //Livro
        Livro livro1 = new Livro();
        livro1.detalhesDoLivro();
        System.out.println();

        Livro livro2 = new Livro("Livro Teste", "Maria", 20.34, 54);
        livro2.detalhesDoLivro();

        // Aluno
        Aluno aluno1 = new Aluno();
        aluno1.exibirInformacoes();
        System.out.println();

        Aluno aluno2 = new Aluno("Maria Silva", 22, "20251234", "Engenharia de Software");
        aluno2.exibirInformacoes();

        // Conta Bancária
        ContaBancaria conta1 = new ContaBancaria();
        conta1.exibirSaldo();
        System.out.println();

        ContaBancaria conta2 = new ContaBancaria("56116516", 228.45);
        conta2.exibirSaldo();

        //Cliente
        Cliente cliente1 = new Cliente();
        cliente1.exibirDadosCliente();
        System.out.println();

        Cliente cliente2 = new Cliente("Lucasgddfs", "8798798798");
        cliente2.exibirDadosCliente();
    }
}
