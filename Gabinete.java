import java.util.Scanner;

public class Gabinete {
    private String tipo;
    private String marca;

    public Gabinete() {}
    public Gabinete(String tipo) { this.tipo = tipo; }
    public Gabinete(String tipo, String marca) { this.tipo = tipo; this.marca = marca; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public void imprimir() {
        System.out.println("Gabinete -> Tipo: " + tipo + ", Marca: " + marca);
    }

    public void cadastrar(String tipo, String marca) {
        this.tipo = tipo; this.marca = marca;
    }

    public void entrada(Scanner sc) {
        this.tipo = InputUtil.readString(sc, "Tipo Gabinete (ex: Rack, Tower, Blade): ");
        this.marca = InputUtil.readString(sc, "Marca Gabinete: ");
    }
}
