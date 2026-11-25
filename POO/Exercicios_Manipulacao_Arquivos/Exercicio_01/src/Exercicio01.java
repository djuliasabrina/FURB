import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class Exercicio01 {
    public static void main(String[] args) throws Exception {
        Scanner s = new Scanner(System.in);

        System.out.print("Informe o caminho: ");
        String caminho = s.nextLine();
        // OU
        // String caminho = JOptionPane.showInputDialog("Informe o caminho: ");

        File arquivo = new File(caminho);

        if (arquivo.exists()) {
            System.out.println("O caminho já existe.");
            System.out.println("Nome do arquivo: " + arquivo.getName());
            System.out.println("Caminho absoluto: " + arquivo.getAbsolutePath());
            System.out.print("Pode ler: ");
            if (arquivo.canRead()) {
                System.out.println("Sim");
            } else {
                System.out.println("Não");
            }
            System.out.print("Pode escrever: ");
            if (arquivo.canWrite()) {
                System.out.println("Sim");
            } else {
                System.out.println("Não");
            }

            // Verifica se é um arquivo ou um diretório
            if (arquivo.isFile()) {
                System.out.println("Tipo: arquivo.");
                System.out.println("Tamanho: " + arquivo.length() + " bytes");

            } else if (arquivo.isDirectory()) {
                System.out.println("Tipo: diretório.");
            }

        } else {
            System.out.println("Caminho não existe.");
        }

    }
}
