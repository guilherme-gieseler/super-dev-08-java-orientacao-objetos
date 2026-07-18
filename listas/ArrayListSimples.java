package listas;

import java.lang.reflect.Array;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class ArrayListSimples {
   public static void main(String[] args) {

        ArrayList<Integer> numeros = new ArrayList<>();

        // Solicita 10 números ao usuário
        for (int i = 0; i < 10; i++) {
            int numero = Integer.parseInt(JOptionPane.showInputDialog(
                    "Digite o " + (i + 1) + "º número:"));
            numeros.add(numero);
        }

        // Apresentar os números pares
        String pares = "Números pares:\n";
        for (int i = 0; i < numeros.size(); i++) {
            if (numeros.get(i) % 2 == 0) {
                pares += numeros.get(i) + "\n";
            }
        }
        JOptionPane.showMessageDialog(null, pares);

        // Apresentar os números positivos
        String positivos = "Números positivos:\n";
        for (int i = 0; i < numeros.size(); i++) {
            if (numeros.get(i) > 0) {
                positivos += numeros.get(i) + "\n";
            }
        }
        JOptionPane.showMessageDialog(null, positivos);

        // Quantidade de números acima de 10
        int acimaDe10 = 0;
        for (int i = 0; i < numeros.size(); i++) {
            if (numeros.get(i) > 10) {
                acimaDe10++;
            }
        }
        JOptionPane.showMessageDialog(null,
                "Quantidade de números acima de 10: " + acimaDe10);

        // Quantidade de números ímpares
        int impares = 0;
        for (int i = 0; i < numeros.size(); i++) {
            if (numeros.get(i) % 2 != 0) {
                impares++;
            }
        }
        JOptionPane.showMessageDialog(null,
                "Quantidade de números ímpares: " + impares);

        // Soma de todos os números negativos
        int somaNegativos = 0;
        for (int i = 0; i < numeros.size(); i++) {
            if (numeros.get(i) < 0) {
                somaNegativos += numeros.get(i);
            }
        }
        JOptionPane.showMessageDialog(null,
                "Soma dos números negativos: " + somaNegativos);
    }
}
