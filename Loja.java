import java.util.Scanner;

public class Loja {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Notebook[] notebooks = new Notebook[3];
        Desktop[] desktops = new Desktop[3];
        Servidor[] servidores = new Servidor[3];

        System.out.println("=== Cadastro de 3 Notebooks ===");
        for (int i = 0; i < 3; i++) {
            System.out.println("\nNotebook #" + (i+1));
            String opc = InputUtil.readString(sc, "Deseja inserir MANUALMENTE os dados? (S para manual / N para usar um exemplo): ");
            if (opc.equalsIgnoreCase("S")) {
                Notebook n = new Notebook();
                n.entrada(sc);
                notebooks[i] = n;
            } else {
                notebooks[i] = exemploNotebook(i+1);
                System.out.println("Exemplo criado:");
                notebooks[i].imprimir();
            }
        }

        System.out.println("\n=== Cadastro de 3 Desktops ===");
        for (int i = 0; i < 3; i++) {
            System.out.println("\nDesktop #" + (i+1));
            String opc = InputUtil.readString(sc, "Deseja inserir MANUALMENTE os dados? (S para manual / N para usar um exemplo): ");
            if (opc.equalsIgnoreCase("S")) {
                Desktop d = new Desktop();
                d.entrada(sc);
                desktops[i] = d;
            } else {
                desktops[i] = exemploDesktop(i+1);
                System.out.println("Exemplo criado:");
                desktops[i].imprimir();
            }
        }

        System.out.println("\n=== Cadastro de 3 Servidores ===");
        for (int i = 0; i < 3; i++) {
            System.out.println("\nServidor #" + (i+1));
            String opc = InputUtil.readString(sc, "Deseja inserir MANUALMENTE os dados? (S para manual / N para usar um exemplo): ");
            if (opc.equalsIgnoreCase("S")) {
                Servidor s = new Servidor();
                s.entrada(sc);
                servidores[i] = s;
            } else {
                servidores[i] = exemploServidor(i+1);
                System.out.println("Exemplo criado:");
                servidores[i].imprimir();
            }
        }

        System.out.println("\n\n=== RELATÓRIO FINAL: Imprimindo todos os objetos (apenas os primeiros de cada tipo como amostra) ===\n");
        for (int i = 0; i < 3; i++) {
            notebooks[i].imprimir();
            System.out.println("----------------------");
            desktops[i].imprimir();
            System.out.println("----------------------");
            servidores[i].imprimir();
            System.out.println("#############################\n");
        }

        System.out.println("Fim do programa. Capture as telas do terminal e do código conforme instruções no documento.");
        sc.close();
    }

    // Métodos estáticos que criam exemplos (facilitam os testes)
    private static Notebook exemploNotebook(int i) {
        if (i == 1) {
            return new Notebook("Dell", 3500.0, 5,
                    new Memoria("DDR4", "Kingston", 16, 2),
                    new HD("SSD", "Samsung", 512),
                    new Fonte("Interna", "Dell", 90),
                    new Monitor("LED", "Dell", 1080));
        } else if (i == 2) {
            return new Notebook("Acer", 3200.0, 3,
                    new Memoria("DDR4", "Corsair", 8, 2),
                    new HD("SSD", "Kingston", 256),
                    new Fonte("Interna", "Acer", 65),
                    new Monitor("LCD", "Acer", 720));
        } else {
            return new Notebook("Apple", 9500.0, 2,
                    new Memoria("DDR5", "Apple", 16, 2),
                    new HD("SSD", "Apple", 512),
                    new Fonte("Interna", "Apple", 120),
                    new Monitor("Retina", "Apple", 1440));
        }
    }

    private static Desktop exemploDesktop(int i) {
        if (i == 1) {
            return new Desktop("Lenovo", 4200.0, 4,
                    new Memoria("DDR4", "Kingston", 16, 4),
                    new HD("HDD", "Seagate", 1000),
                    new Fonte("ATX", "Corsair", 500),
                    new Monitor("LED", "LG", 1080),
                    new PlacaVideo("NVIDIA GTX 1660", 1));
        } else if (i == 2) {
            return new Desktop("HP", 3800.0, 2,
                    new Memoria("DDR4", "HyperX", 8, 2),
                    new HD("SSD", "Samsung", 256),
                    new Fonte("ATX", "CoolerMaster", 450),
                    new Monitor("LCD", "HP", 900),
                    new PlacaVideo("AMD Radeon RX 580", 2));
        } else {
            return new Desktop("Positivo", 2500.0, 6,
                    new Memoria("DDR3", "Kingston", 4, 2),
                    new HD("HDD", "Seagate", 500),
                    new Fonte("Genérica", "Positivo", 350),
                    new Monitor("LED", "Samsung", 720),
                    new PlacaVideo("NVIDIA GT 710", 1));
        }
    }

    private static Servidor exemploServidor(int i) {
        if (i == 1) {
            return new Servidor("IBM", 15000.0, 1,
                    new Memoria("DDR4 ECC", "Kingston", 64, 8),
                    new HD("SAS", "Seagate", 2000),
                    new Fonte("Servidor", "IBM", 800),
                    new Gabinete("Rack", "IBM"), 8);
        } else if (i == 2) {
            return new Servidor("Dell PowerEdge", 18000.0, 2,
                    new Memoria("DDR4 ECC", "Dell", 128, 16),
                    new HD("SSD", "Samsung", 4000),
                    new Fonte("Servidor", "Dell", 1000),
                    new Gabinete("Rack", "Dell"), 12);
        } else {
            return new Servidor("HP ProLiant", 22000.0, 1,
                    new Memoria("DDR5 ECC", "HP", 256, 24),
                    new HD("SSD", "Intel", 8000),
                    new Fonte("Servidor", "HP", 1200),
                    new Gabinete("Blade", "HP"), 16);
        }
    }
}
