import java.util.Scanner;

public class Notebook extends Computador {
    private Memoria memoria;
    private HD hd;
    private Fonte fonte;
    private Monitor monitor;

    // 5 construtores mínimos
    public Notebook() { super(); }
    public Notebook(String marca) { super(marca); }
    public Notebook(String marca, double preco) { super(marca, preco); }
    public Notebook(String marca, double preco, int quantidade) { super(marca, preco, quantidade); }
    public Notebook(String marca, double preco, int quantidade, Memoria memoria, HD hd, Fonte fonte, Monitor monitor) {
        super(marca, preco, quantidade);
        this.memoria = memoria; this.hd = hd; this.fonte = fonte; this.monitor = monitor;
    }

    // getters/setters
    public Memoria getMemoria() { return memoria; }
    public void setMemoria(Memoria memoria) { this.memoria = memoria; }

    public HD getHd() { return hd; }
    public void setHd(HD hd) { this.hd = hd; }

    public Fonte getFonte() { return fonte; }
    public void setFonte(Fonte fonte) { this.fonte = fonte; }

    public Monitor getMonitor() { return monitor; }
    public void setMonitor(Monitor monitor) { this.monitor = monitor; }

    // imprimir
    @Override
    public void imprimir() {
        System.out.println("=== NOTEBOOK ===");
        super.imprimir();
        if (memoria != null) memoria.imprimir();
        if (hd != null) hd.imprimir();
        if (fonte != null) fonte.imprimir();
        if (monitor != null) monitor.imprimir();
    }

    // cadastrar (todos atributos)
    public void cadastrar(String marca, double preco, int quantidade, Memoria memoria, HD hd, Fonte fonte, Monitor monitor) {
        setMarca(marca); setPreco(preco); setQuantidade(quantidade);
        this.memoria = memoria; this.hd = hd; this.fonte = fonte; this.monitor = monitor;
    }

    // entrada: solicita dados ao usuário
    public void entrada(Scanner sc) {
        this.marca = InputUtil.readString(sc, "Marca do Notebook: ");
        this.preco = InputUtil.readDouble(sc, "Preço (use . como separador decimal): ");
        this.quantidade = InputUtil.readInt(sc, "Quantidade em estoque: ");

        System.out.println("---- Dados Memória ----");
        this.memoria = new Memoria();
        memoria.entrada(sc);

        System.out.println("---- Dados HD ----");
        this.hd = new HD();
        hd.entrada(sc);

        System.out.println("---- Dados Fonte ----");
        this.fonte = new Fonte();
        fonte.entrada(sc);

        System.out.println("---- Dados Monitor ----");
        this.monitor = new Monitor();
        monitor.entrada(sc);
    }
}
