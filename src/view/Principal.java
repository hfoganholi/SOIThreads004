package view;

import controller.CorridaSapo;

public class Principal {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            new CorridaSapo("Sapo " + i).start();
        }
    }
}
	