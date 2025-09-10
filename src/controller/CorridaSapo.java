package controller;

import java.util.Random;

public class CorridaSapo extends Thread {
    private static final int DISTANCIA_TOTAL = 20; // metros
    private static final int MAX_PULO = 4; // metros
    private static int colocacao = 0; // compartilhado
    
    private final String nome;
    private final Random random = new Random();

    public CorridaSapo(String nome) {
        this.nome = nome;
    }

    @Override
    public void run() {
        int percorrido = 0;
        while (percorrido < DISTANCIA_TOTAL) {
            int salto = random.nextInt(MAX_PULO + 1); // 0 até MAX_PULO
            percorrido += salto;
            if (percorrido > DISTANCIA_TOTAL) {
                percorrido = DISTANCIA_TOTAL;
            }
            System.out.println(nome + " pulou " + salto + "m, total = " + percorrido + "m");
            
            try {
                Thread.sleep(500); // pausa para simular tempo
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        synchronized (CorridaSapo.class) {
            colocacao++;
            System.out.println(nome + " chegou em " + colocacao + "º lugar!");
        }
    }
}
