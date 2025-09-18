import PCMania_PCs.Computador;

public class Cliente {

    private String nome;
    private long CPF;
    Computador[] computadores = new Computador[10];

    public Cliente(String nome, long CPF) {
        this.nome = nome;
        this.CPF = CPF;
    }

    public String getNome() {
        return nome;
    }

    public long getCPF() {
        return CPF;
    }

    public float calculaTotalCompra()
    {
        float total = 0;

        for(int i = 0; computadores[i] != null; i++)
            total += computadores[i].getPreco();

        return total;
    }
}