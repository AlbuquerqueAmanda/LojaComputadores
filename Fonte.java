import java.util.Scanner;

public class Fonte {
    private String tipo;
    private String marca;
    private int potencia; // W

    public Fonte() {}
    public Fonte(String tipo, String marca) { this.tipo = tipo; this.marca = marca; }
    public Fonte(String tipo, String marca, int potencia) { this.tipo = tipo; this.marca = marca; this.potencia = potencia; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getPotencia() { return potencia; }
    public void setPotencia(int potencia) { this.potencia = potencia; }

    public void imprimir() {
        System.out.println("Fonte -> Tipo: " + tipo + ", Marca: " + marca + ", Potência: " + potencia + "W");
    }

    public void cadastrar(String tipo, String marca, int potencia) {
        this.tipo = tipo; this.marca = marca; this.potencia = potencia;
    }

    public void entrada(Scanner sc) {
        this.tipo = InputUtil.readString(sc, "Tipo da Fonte (ex: ATX, Interna, Servidor): ");
        this.marca = InputUtil.readString(sc, "Marca da Fonte: ");
        this.potencia = InputUtil.readInt(sc, "Potência (W): ");
    }
}
