package Att_03;

public class Aluno extends Pessoa {

    private String matricula;

    public Aluno(String nome, String matricula) {
        super(nome); 
        this.matricula = matricula;
    }

    public void exibirAluno() {
        exibirPessoa();
        System.out.println("Matrícula: " + matricula);
    }
}