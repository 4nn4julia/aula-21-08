public class Main {
    public static void main(String[] args) {
        Veiculo v1 = new Veiculo(1001, "Fusca");
        Veiculo v2 = new Veiculo(1002, "Civic");
        Veiculo v3 = new Veiculo("Palio");
        Veiculo v4 = new Veiculo("Civic");
        Veiculo v5 = new Veiculo();

        System.out.println(v1.descricao());
        System.out.println(v2.descricao());
        System.out.println(v3.descricao());
        System.out.println(v4.descricao());
        System.out.println(v5.descricao());

        System.out.println("Total de veículos criados: " + Veiculo.getTotalCriados());
        System.out.println("Próximo ID: " + Veiculo.getProximoId());
    }
}
