public class Pessoa {
    private static int totalPessoas = 0;
    private String nome;
    private int idade;

    // Construtores existentes
    public Pessoa(String nome, int idade) {
        setNome(nome);
        setIdade(idade);
        totalPessoas++;
    }

    public Pessoa(String nome) {
        this(nome, 0);
    }

    // Construtor sem parâmetros
    public Pessoa() {
        this("Sem nome", 0);
    }

    // Método estático para obter o total de pessoas
    public static int getTotalPessoas() {
        return totalPessoas;
    }

    // Método para redefinir o total (opcional)
    public static void resetTotal() {
        totalPessoas = 0;
    }

    // Método para definir o nome com validação
    private void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            this.nome = "Desconhecido";
        } else {
            this.nome = nome;
        }
    }

    // Método para definir a idade com validação
    private void setIdade(int idade) {
        if (idade < 0) {
            this.idade = 0;
        } else {
            this.idade = idade;
        }
    }

    // Método para verificar se a pessoa é maior de idade
    public boolean isMaiorDeIdade() {
        return idade >= 18;
    }

    // Método para imprimir informações da pessoa
    public String info() {
        return "Nome: " + nome + ", Idade: " + idade;
    }
}

