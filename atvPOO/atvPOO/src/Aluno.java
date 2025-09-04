public class Aluno {

    protected String nome;
    private int idade;
    public String matricula;
    String curso;

    public Aluno(){
        this.nome = "Lucas";
        this.idade = 25;
        this.matricula = "123dgh";
        this.curso = "Eng. Soft.";
    }

    public Aluno(String nome, int idade, String matricula, String curso) {
        this.nome = nome;
        this.idade = idade;
        this.matricula = matricula;
        this.curso = curso;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Curso: R$ " + curso);
    }
}
