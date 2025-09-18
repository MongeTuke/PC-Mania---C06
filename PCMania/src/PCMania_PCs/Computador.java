package PCMania_PCs;

public class Computador {

    private String marca;
    private float preco;
    SistemaOperacional SistemaOP;
    HardwareBasico[] HardwareBasico;
    MemoriaUSB memoria;

    public Computador(String marca, float preco, String nome_SO, int tipo, String nome_Proc, int cap_Proc, String nome_RAM, int cap_RAM, String nome_HD, int cap_HD)
    {
        this.marca = marca;
        this.preco = preco;
        SistemaOP = new SistemaOperacional(nome_SO, tipo);
        HardwareBasico = new HardwareBasico[3];      

        HardwareBasico[0] = new HardwareBasico(nome_Proc, cap_Proc);
        HardwareBasico[1] = new HardwareBasico(nome_RAM, cap_RAM);
        HardwareBasico[2] = new HardwareBasico(nome_HD, cap_HD);
    }

    public float getPreco() {
        return preco;
    }

    public void addMemoriaUSB(MemoriaUSB musb) {
        this.memoria = musb;
    }

    public void mostraPCConfigs()
    {
        System.out.println("Valor: R$" + this.preco + "\n");
        System.out.println("Marca: " + this.marca);
        System.out.println("Sistema Operacional: " + this.SistemaOP.getNome() + " (" + this.SistemaOP.getTipo() + " bits)");
        System.out.println("Processador: " + this.HardwareBasico[0].getNome() + " (" + this.HardwareBasico[0].getCapacidade() + " MHz)");
        System.out.println("Memória RAM: " + this.HardwareBasico[1].getCapacidade() + " GB");

        System.out.print("HD: " + this.HardwareBasico[2].getCapacidade());
        if(this.HardwareBasico[2].getCapacidade() > 10) System.out.println(" GB");
        else System.out.println(" Tb");

        if(memoria != null) {  
            System.out.print("Acompanha " + this.memoria.getNome() + " de " + this.memoria.getCapacidade());
            if(this.memoria.getCapacidade() > 10) System.out.println(" GB");
            else System.out.println(" Tb");
        }

        System.out.println("______________________________________________________________________________");
    }

}