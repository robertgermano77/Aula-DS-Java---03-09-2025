package Escola;

public class aluno {

    String nome;
    int idade;

    public void mostrarDados(){
    System.out.println("Seu nome é: " + nome);
    System.out.println("Sua idade é: " + idade);


    }

    // Get e Set
    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }


    
}
