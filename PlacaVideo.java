import java.util.Scanner;

public class PlacaVideo {
    private String marca;
    private int quantidade;

    public PlacaVideo() {}
    public PlacaVideo(String marca) { this.marca = marca; }
    public PlacaVideo(String marca, int quantidade) { this.marca = marca; this.quantidade = quantidade; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public void imprimir() {
        System.out.println("Placa de Vídeo -> Marca: " + marca + ", Quantidade: " + quantidade);
    }

    public void cadastrar(String marca, int quantidade) {
        this.marca = marca; this.quantidade = quantidade;
    }

    public void entrada(Scanner sc) {
        this.marca = InputUtil.readString(sc, "Marca da Placa de Vídeo: ");
        this.quantidade = InputUtil.readInt(sc, "Quantidade de placas de vídeo: ");
    }
}
