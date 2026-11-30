import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) throws Exception {
        Scanner s = new Scanner(System.in);
        File arquivo = new File("C:\\Users\\dpreti\\Documents\\notas.txt");

        File relatorio = new File("relatorio.txt");

        // Lê o notas.txt e gera o relatorio
        PrintWriter f = new PrintWriter(relatorio);
        HashMap<Integer, Aluno> alunos = new HashMap<>();
        while (alunos.hasNext()) {
            String linha = s.next();
            String[] partes = linha.split(";");
            Aluno a = new Aluno(Integer.parseInt(partes[0]), partes[1]);

            if (a.getAprovado()) {
                f.write(";Aprovado");
            }
        }


    }
}
