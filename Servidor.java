import java.util.Scanner;

public class Servidor extends Computador {
    private Memoria memoria;
    private HD hd;
    private Fonte fonte;
    private Gabinete gabinete;
    private int numeroHDs;

    // 5 construtores
    public Servidor() { super(); }
    public Servidor(String marca) { super(marca); }
    public Servidor(String marca, double preco) { super(marca, preco); }
    public Servidor(String marca, double preco, int quantidade) { super(marca, preco, quantidade); }
    public Servidor(String marca, double preco, int quantidade, Memoria memoria, HD hd, Fonte fonte, Gabinete gabinete, int numeroHDs) {
        super(marca, preco, quantidade);
        this.memoria = memoria; this.hd = hd; this.fonte = fonte; this.gabinete = gabinete; this.numeroHDs = numeroHDs;
    }

    // getters/setters
    public Memoria getMemoria() { return memoria; }
    public void setMemoria(Memoria memoria) { this.memoria = memoria; }

    public HD getHd() { return hd; }
    public void setHd(HD hd) { this.hd = hd; }

    public Fonte getFonte() { return fonte; }
    public void setFonte(Fonte fonte) { this.fonte = fonte; }

    public Gabinete getGabinete() { return gabinete; }
    public void setGabinete(Gabinete gabinete) { this.gabinete = gabinete; }

    public int getNumeroHDs() { return numeroHDs; }
    public void setNumeroHDs(int numeroHDs) { this.numeroHDs = numeroHDs; }

    @Override
    public void imprimir() {
        System.out.println("=== SERVIDOR ===");
        super.imprimir();
        if (memoria != null) memoria.imprimir();
        if (hd != null) hd.imprimir();
        if (fonte != null) fonte.imprimir();
        if (gabinete != null) gabinete.imprimir();
        System.out.println("Número de HDs suportados: " + numeroHDs);
    }

    public void cadastrar(String marca, double preco, int quantidade, Memoria memoria, HD hd, Fonte fonte, Gabinete gabinete, int numeroHDs) {
        setMarca(marca); setPreco(preco); setQuantidade(quantidade);
        this.memoria = memoria; this.hd = hd; this.fonte = fonte; this.gabinete = gabinete; this.numeroHDs = numeroHDs;
    }

    public void entrada(Scanner sc) {
        this.marca = InputUtil.readString(sc, "Marca do Servidor: ");
        this.preco = InputUtil.readDouble(sc, "Preço (use .): ");
        this.quantidade = InputUtil.readInt(sc, "Quantidade em estoque: ");

        System.out.println("---- Dados Memória ----");
        this.memoria = new Memoria();
        memoria.entrada(sc);

        System.out.println("---- Dados HD (principal) ----");
        this.hd = new HD();
        hd.entrada(sc);

        System.out.println("---- Dados Fonte ----");
        this.fonte = new Fonte();
        fonte.entrada(sc);

        System.out.println("---- Dados Gabinete ----");
        this.gabinete = new Gabinete();
        gabinete.entrada(sc);

        this.numeroHDs = InputUtil.readInt(sc, "Número de HDs suportados (discos): ");
    }
}
