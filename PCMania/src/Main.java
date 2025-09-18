import PCMania_PCs.Computador;
import PCMania_PCs.MemoriaUSB;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String nome;
        long CPF;
        MemoriaUSB[] memoriaUSB = new MemoriaUSB[3];
        Computador[] computador = new Computador[3];
        Cliente cliente;
        Scanner sc = new Scanner(System.in);

        computador[0] = new Computador("Apple", 489,
                "macOS Sequoia", 64,
                "Pentium Core i3", 2200,
                "Memoria RAM", 8,
                "HD", 500);

        memoriaUSB[0] = new MemoriaUSB("Pen-drive", 16);
        computador[0].addMemoriaUSB(memoriaUSB[0]);

        computador[1] = new Computador("Samsung", 1723,
                "Windows 8", 64,
                "Pentium Core i5", 3370,
                "Memoria RAM",  16,
                "HD", 1000);

        memoriaUSB[1] = new MemoriaUSB("Pen-drive", 32);
        computador[1].addMemoriaUSB(memoriaUSB[1]);


        computador[2] = new Computador("Dell", 6167,
                "Windows 10", 64,
                " Pentium Core i7", 4500,
                "Memoria RAM", 32,
                "HD", 2000);

        memoriaUSB[2] = new MemoriaUSB("HD Externo", 1);
        computador[2].addMemoriaUSB(memoriaUSB[2]);

        System.out.println("Loja PC Mania! Para iniciar, informe seus dados para realização do cadastro:");
        System.out.print("Nome: ");
        nome = sc.nextLine();
        System.out.print("CPF: ");
        CPF = sc.nextLong();
        cliente = new Cliente(nome, CPF);

        System.out.println("\nOfertas disponiveis:\n");
        System.out.println("PROMOÇÃO 1");
        computador[0].mostraPCConfigs();
        System.out.println("PROMOÇÃO 2");
        computador[1].mostraPCConfigs();
        System.out.println("PROMOÇÃO 3");
        computador[2].mostraPCConfigs();

        System.out.println("Informe qual será a promoção escolhida (1, 2 ou 3) ou 0 para sair");
        int entrada = sc.nextInt();

        for(int i=0; entrada!=0; i++){
            cliente.computadores[i] = computador[entrada-1];
            System.out.println("\nDigite o número da próxima promoção escolhida ou 0 para sair");
            entrada = sc.nextInt();
        }
        if (cliente.computadores[0] != null) {
            System.out.println("\nCliente: " + cliente.getNome() + "\nCPF: " + cliente.getCPF() + "\nComputadores adquiridos:\n");
            for (int i = 0; cliente.computadores[i] != null; i++)
                cliente.computadores[i].mostraPCConfigs();
            sc.close();
        }
        System.out.println("Valor total: " + cliente.calculaTotalCompra());
        ProcessarPedido pedido = new ProcessarPedido();
        pedido.processar(cliente.computadores);

    }
}