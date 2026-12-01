import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) throws Exception {
        File arquivo = new File("C:\\Users\\Windows\\Documents\\teste\\notas.txt");
        File relatorio = new File("relatorio.txt");
        Scanner leitor = new Scanner(arquivo);

        HashMap<Integer, Aluno> alunos = new HashMap<>();
        int numeroLinha = 0;

        while (leitor.hasNextLine()) {
            numeroLinha++;
            String linha = leitor.nextLine().trim();

            if (linha.isEmpty()) {
                System.out.println("Linha " + numeroLinha + " inválida: linha vazia.");
                continue; // Encerra a volta atual (sem sair da main) e passa para a próxima linha
            }

            String[] partes = linha.split(";");
            if (partes.length != 2) {
                System.out.println("Linha " + numeroLinha + " inválida: formato esperado nome;nota.");
                continue;
            }

            try {
                String nome = partes[0].trim();
                double nota = Double.parseDouble(partes[1].trim());

                if (nome.isEmpty() || nota < 0.0 || nota > 10.0) {
                    System.out.println("Linha " + numeroLinha + " inválida: nome vazio ou nota fora de 0 a 10.");
                    continue;
                }

                alunos.put(numeroLinha, new Aluno(nome, nota)); // Adiciona oq esta no arquivo na lista alunos

            } catch (NumberFormatException e) {
                System.out.println("Linha " + numeroLinha + " inválida: nota inválida.");
            }
        }

        // RELATORIO
        int aprovados = 0;
        int reprovados = 0;
        double somaNotas = 0.0;

        try (PrintWriter f = new PrintWriter(relatorio)) {
            for (Aluno a : alunos.values()) {
                f.printf(Locale.US, "%s;%.1f;%s%n", a.getNome(), a.getNota(), a.getAprovado());
                somaNotas += a.getNota();

                if (a.isAprovado()) {
                    aprovados++;
                } else {
                    reprovados++;
                }
            }

            f.println();
            f.printf("--- RESUMO ---");
            f.println();
            f.printf("Aprovados: " + aprovados);
            f.println();
            f.printf("Reprovados: " + reprovados);
            f.println();
            
            if (alunos.isEmpty()) {
                System.out.println("Média indiponível.");
            }else{
                double media = somaNotas / alunos.size();
                f.printf("Média: " + media);
            }


        } catch (Exception e) {
            System.out.println("Erro ao escrever o relatorio.txt: " + e.getMessage());
        }

    }
}
