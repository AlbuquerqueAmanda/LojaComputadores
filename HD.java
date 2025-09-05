import java.util.Scanner;

public class HD {
    private String tipo;
    private String marca;
    private int capacidade; // em GB

    public HD() {}
    public HD(String tipo, String marca) {
        this.tipo = tipo; this.marca = marca;
    }
    public HD(String tipo, String marca, int capacidade) {
        this.tipo = tipo; this.marca = marca; this.capacidade = capacidade;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getCapacidade() { return capacidade; }
    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }

    public void imprimir() {
        System.out.println("HD -> Tipo: " + tipo + ", Marca: " + marca + ", Capacidade: " + capacidade + "GB");
    }

    public void cadastrar(String tipo, String marca, int capacidade) {
        this.tipo = tipo; this.marca = marca; this.capacidade = capacidade;
    }

    public void entrada(Scanner sc) {
        this.tipo = InputUtil.readString(sc, "Tipo HD (ex: SSD, HDD, SAS): ");
        this.marca = InputUtil.readString(sc, "Marca HD (ex: Samsung): ");
        this.capacidade = InputUtil.readInt(sc, "Capacidade HD (GB): ");
    }
}
