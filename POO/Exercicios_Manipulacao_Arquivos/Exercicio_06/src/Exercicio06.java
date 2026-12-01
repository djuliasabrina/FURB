import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;
import java.util.zip.DataFormatException;

public class Exercicio06 {
    public static void main(String[] args) throws Exception {
        File arquivo = new File("C:\\Users\\Windows\\Documents\\teste\\medicoes.dat");
        HashMap<Integer, Medicao> medicoes = new HashMap<>();

        int numeroMedicao = 0;

        if (arquivo.exists()) {
            try (FileInputStream fis = new FileInputStream(arquivo);
                    DataInputStream dis = new DataInputStream(fis)) {

                while (dis.available() >= 13) { // cada medicao leva 13 bytes (int = 4bytes, double = 8 e boolean = 1)
                    numeroMedicao++;
                    int codigo = dis.readInt();
                    double temperatura = dis.readDouble();
                    boolean valida = dis.readBoolean();

                    medicoes.put(numeroMedicao, new Medicao(codigo, temperatura, valida));
                }

                if (dis.available() > 0) {
                    System.out.println("Aviso: existem bytes incompletos no final de medicoes.dat.");
                }

            } catch (IOException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        // Deseja acrescentar uma medição?
        Scanner s = new Scanner(System.in);
        System.out.println("Deseja acrescentar uma medição? (S/N)");
        String resposta = s.nextLine();

        while (resposta.equalsIgnoreCase("S")) {
            numeroMedicao++;
            System.out.print("Código do sensor: ");
            int cd = Integer.parseInt(s.nextLine().trim());
            System.out.print("Temperatura: ");
            double temp = Double.parseDouble(s.nextLine().trim());
            System.out.print("Válida? (true/false): ");
            boolean val = Boolean.parseBoolean(s.nextLine().trim());

            try (FileOutputStream f = new FileOutputStream(arquivo, true);
                    DataOutputStream dos = new DataOutputStream(f)) {

                medicoes.put(numeroMedicao, new Medicao(cd, temp, val));
                dos.writeInt(cd);
                dos.writeDouble(temp);
                dos.writeBoolean(val);

            } catch (IOException e) {
                System.out.println("Erro: " + e.getMessage());
            }

            System.out.println("Deseja acrescentar outra uma medição? (S/N)");
            resposta = s.nextLine();
        }

        // Lista as medicoes
        System.out.println("--- Listando Medições ---");
        int nr = 0;
        int medicoesValidas = 0;
        double soma = 0.0;

        for (Medicao a : medicoes.values()) {
            nr++;
            System.out.println("Medição " + nr + ":\n" +
                    "Código do sensor: " + a.getCodigo() +
                    " Temperatura: " + a.getTemperatura() +
                    " Valida: " + a.isValida());

            if (a.isValida()) {
                medicoesValidas++;
                soma += a.getTemperatura();
            }
        }

        if (medicoesValidas > 0) {
            System.out.print("Média das Temperaturas válidas: ");
            double media = soma / medicoesValidas;
            System.out.println(media);
        }else{
            System.out.println("Nenhuma medição válida.");
        }
    }
}
