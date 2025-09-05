public class Computador {
    protected String marca;
    protected double preco;
    protected int quantidade;

    public Computador() {}

    public Computador(String marca) {
        this.marca = marca;
    }

    public Computador(String marca, double preco) {
        this.marca = marca;
        this.preco = preco;
    }

    public Computador(String marca, double preco, int quantidade) {
        this.marca = marca;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Getters / Setters
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public void imprimir() {
        System.out.println("Marca: " + marca);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Quantidade: " + quantidade);
    }
}
