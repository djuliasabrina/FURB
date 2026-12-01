import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;
import java.util.zip.DataFormatException;

public class Exercicio06 {
    public static void main(String[] args) throws Exception {
        File arquivo = new File("C:\\Users\\Windows\\Documents\\teste\\medicoes.txt");
        Scanner leitor = new Scanner(arquivo);

        HashMap<Integer, Medicao> medicoes = new HashMap<>();
        int numeroLinha = 0;

        while (leitor.hasNextLine()) {
            String linha = leitor.nextLine().trim();
            numeroLinha++;
            if (linha.isEmpty()) {
                System.out.println("Linha " + numeroLinha + " inválida: linha vazia.");
                continue;
            }

            String[] partes = linha.split(";");
            if (partes.length != 3) {
                System.out.println("Linha " + numeroLinha + " inválida: formato esperado codigo;temperatura;valida.");
                continue;
            }

            try {
                int codigo = Integer.parseInt(partes[0].trim());
                double temperatura = Double.parseDouble(partes[1].trim());
                boolean valida = Boolean.parseBoolean(partes[3].trim());

                medicoes.put(numeroLinha, new Medicao(codigo, temperatura, valida));

            } catch (NumberFormatException e) {
                System.out.println("Linha " + numeroLinha + " inválida: nota inválida.");
            }
        }

        // Deseja acrescentar uma medição?
        Scanner s = new Scanner(System.in);
        System.out.println("Deseja acrescentar uma medição? (S/N)");
        String resposta = s.nextLine();

        while (resposta.equalsIgnoreCase("S")) {
            numeroLinha++;
            System.out.print("Código do sensor: ");
            int cd = s.nextInt();
            System.out.print("Temperatura: ");
            double temp = s.nextDouble();
            System.out.print("Válida? (true/false)");
            boolean val = s.nextBoolean();

            try (FileOutputStream f = new FileOutputStream(arquivo, true);
                DataOutputStream dos = new DataOutputStream(f)){

                medicoes.put(numeroLinha, new Medicao(cd, temp, val));
                dos.writeInt(cd);
                dos.writeDouble(temp);
                dos.writeBoolean(val);
                
            } catch (IOException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

    }
}
