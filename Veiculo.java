public class Veiculo {
    private static int totalCriados = 0;
    private static int proximoId = 1001;
    private final int id;
    private String modelo;

    // Construtor existente
    public Veiculo(int id, String modelo) {
        this.id = id;
        setModelo(modelo);
        totalCriados++;
    }

    // Construtor sobrecarregado
    public Veiculo(String modelo) {
        this(proximoId++, modelo);
    }

    // Construtor sem parâmetros
    public Veiculo() {
        this("Genérico");
    }

    // Método estático para obter o próximo ID
    public static int getProximoId() {
        return proximoId;
    }

    // Método para definir o modelo com validação
    private void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            this.modelo = "Indefinido";
        } else {
            this.modelo = modelo;
        }
    }

    // Método para descrever o veículo
    public String descricao() {
        return "Veículo ID: " + id + ", Modelo: " + modelo;
    }

    // Método estático para obter o total de veículos criados
    public static int getTotalCriados() {
        return totalCriados;
    }
}

