import java.util.Scanner;

public class Memoria {
    private String tipo;
    private String marca;
    private int capacidade; // em GB
    private int slots;

    // Construtores (>=3)
    public Memoria() {}
    public Memoria(String tipo, String marca) {
        this.tipo = tipo;
        this.marca = marca;
    }
    public Memoria(String tipo, String marca, int capacidade, int slots) {
        this.tipo = tipo;
        this.marca = marca;
        this.capacidade = capacidade;
        this.slots = slots;
    }

    // Getters/Setters
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getCapacidade() { return capacidade; }
    public void setCapacidade(int capacidade) { this.capacidade = capacidade; }

    public int getSlots() { return slots; }
    public void setSlots(int slots) { this.slots = slots; }

    public void imprimir() {
        System.out.println("Memória -> Tipo: " + tipo + ", Marca: " + marca + ", Capacidade: " + capacidade + "GB, Slots: " + slots);
    }

    public void cadastrar(String tipo, String marca, int capacidade, int slots) {
        this.tipo = tipo; this.marca = marca; this.capacidade = capacidade; this.slots = slots;
    }

    public void entrada(Scanner sc) {
        this.tipo = InputUtil.readString(sc, "Tipo memória (ex: DDR4): ");
        this.marca = InputUtil.readString(sc, "Marca memória (ex: Kingston): ");
        this.capacidade = InputUtil.readInt(sc, "Capacidade memória (GB): ");
        this.slots = InputUtil.readInt(sc, "Número de slots memória: ");
    }
}
