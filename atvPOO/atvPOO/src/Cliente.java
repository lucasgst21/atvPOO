public class Cliente {

    protected String nome;
    String cpf;

    public Cliente(){
        this.nome = "Lucassss";
        this.cpf = "05055050";

    }

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public void exibirDadosCliente(){
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
    }
}





