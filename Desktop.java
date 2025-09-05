import java.util.Scanner;

public class Desktop extends Computador {
    private Memoria memoria;
    private HD hd;
    private Fonte fonte;
    private Monitor monitor;
    private PlacaVideo placaVideo;

    // 5 construtores
    public Desktop() { super(); }
    public Desktop(String marca) { super(marca); }
    public Desktop(String marca, double preco) { super(marca, preco); }
    public Desktop(String marca, double preco, int quantidade) { super(marca, preco, quantidade); }
    public Desktop(String marca, double preco, int quantidade, Memoria memoria, HD hd, Fonte fonte, Monitor monitor, PlacaVideo placaVideo) {
        super(marca, preco, quantidade);
        this.memoria = memoria; this.hd = hd; this.fonte = fonte; this.monitor = monitor; this.placaVideo = placaVideo;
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

    public PlacaVideo getPlacaVideo() { return placaVideo; }
    public void setPlacaVideo(PlacaVideo placaVideo) { this.placaVideo = placaVideo; }

    @Override
    public void imprimir() {
        System.out.println("=== DESKTOP ===");
        super.imprimir();
        if (memoria != null) memoria.imprimir();
        if (hd != null) hd.imprimir();
        if (fonte != null) fonte.imprimir();
        if (monitor != null) monitor.imprimir();
        if (placaVideo != null) placaVideo.imprimir();
    }

    public void cadastrar(String marca, double preco, int quantidade, Memoria memoria, HD hd, Fonte fonte, Monitor monitor, PlacaVideo placaVideo) {
        setMarca(marca); setPreco(preco); setQuantidade(quantidade);
        this.memoria = memoria; this.hd = hd; this.fonte = fonte; this.monitor = monitor; this.placaVideo = placaVideo;
    }

    public void entrada(Scanner sc) {
        this.marca = InputUtil.readString(sc, "Marca do Desktop: ");
        this.preco = InputUtil.readDouble(sc, "Preço (use .): ");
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

        System.out.println("---- Dados Placa de Vídeo ----");
        this.placaVideo = new PlacaVideo();
        placaVideo.entrada(sc);
    }
}
