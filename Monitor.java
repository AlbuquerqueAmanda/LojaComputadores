import java.util.Scanner;

public class Monitor {
    private String tipo;
    private String marca;
    private int resolucao; // ex: 1080, 1440

    public Monitor() {}
    public Monitor(String tipo, String marca) { this.tipo = tipo; this.marca = marca; }
    public Monitor(String tipo, String marca, int resolucao) { this.tipo = tipo; this.marca = marca; this.resolucao = resolucao; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getResolucao() { return resolucao; }
    public void setResolucao(int resolucao) { this.resolucao = resolucao; }

    public void imprimir() {
        System.out.println("Monitor -> Tipo: " + tipo + ", Marca: " + marca + ", Resolução: " + resolucao + "p");
    }

    public void cadastrar(String tipo, String marca, int resolucao) {
        this.tipo = tipo; this.marca = marca; this.resolucao = resolucao;
    }

    public void entrada(Scanner sc) {
        this.tipo = InputUtil.readString(sc, "Tipo do Monitor (ex: LED, LCD, Retina): ");
        this.marca = InputUtil.readString(sc, "Marca do Monitor: ");
        this.resolucao = InputUtil.readInt(sc, "Resolução (ex: 1080): ");
    }
}
