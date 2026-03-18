package Att_03;

public class Pessoa {

    protected String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public void exibirPessoa() {
        System.out.println("Nome: " + nome);
    }
}