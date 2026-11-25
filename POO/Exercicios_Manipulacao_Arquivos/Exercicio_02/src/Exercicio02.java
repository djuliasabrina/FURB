import java.io.File;
import java.io.FileOutputStream;
import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) throws Exception {
        Scanner s = new Scanner(System.in);

        System.out.print("Informe o caminho de uma pasta-base: ");
        String caminho = s.nextLine();

        System.out.print("Informe o nome do projeto: ");
        String nome = s.nextLine();

        File base = new File(caminho + "\\" + nome);
        File subpasta1 = new File(caminho + "\\dados");
        File subpasta2 = new File(caminho + "\\relatorios");
        File subpasta3 = new File(caminho + "\\backup");
        File readme = new File(caminho + "\\README.txt");

        processarPasta(base);
        processarPasta(subpasta1);
        processarPasta(subpasta2);
        processarPasta(subpasta3);
        
        if (readme.exists()) {
            if (readme.isFile()) {
                
            }
        }

    }

    private static void processarPasta(File pasta) {
        if (pasta.exists()) {
            if (pasta.isDirectory()) {
                System.out.println("Já existe -> " + pasta.getName());
            } else {
                System.out.println("Conflito -> Existe um arquivo com o nome da pasta: " + pasta.getName());
            }
        } else {

            if (pasta.mkdir()) {
                System.out.println("Criado ->" + pasta.getName());
            } else {
                System.out.println("Erro -> Não foi possível criar a pasta: " + pasta.getName());
            }

        }
    }
}
