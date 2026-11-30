import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Informe o caminho de uma pasta-base: ");
        String caminho = s.nextLine().trim();

        System.out.print("Informe o nome do projeto: ");
        String nome = s.nextLine().trim();

        File pastaBase = new File(caminho);
        if (!pastaBase.exists() || !pastaBase.isDirectory()) {
            System.out.println("Erro -> A pasta-base informada não existe ou não é um diretório.");
            s.close();
            return;
        }

        File base = new File(pastaBase, nome);
        processarPasta(base);

        if (base.isDirectory()) {
            File subpasta1 = new File(base, "dados");
            File subpasta2 = new File(base, "relatorios");
            File subpasta3 = new File(base, "backup");
            File readme = new File(base, "README.txt");

            processarPasta(subpasta1);
            processarPasta(subpasta2);
            processarPasta(subpasta3);
            processarArquivo(readme);
        } else {
            System.out.println("Aviso -> Não foi possível criar os itens internos porque o caminho do projeto não é um diretório.");
        }

        s.close();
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
                System.out.println("Criado -> " + pasta.getName());
            } else {
                System.out.println("Erro -> Não foi possível criar a pasta: " + pasta.getName());
            }
        }
    }

    private static void processarArquivo(File arquivo) {
        if (arquivo.exists()) {
            if (arquivo.isFile()) {
                System.out.println("Já existe -> " + arquivo.getName());
            } else {
                System.out.println("Conflito -> Existe um diretório com o nome do arquivo: " + arquivo.getName());
            }
        } else {
            try {
                if (arquivo.createNewFile()) {
                    System.out.println("Criado -> " + arquivo.getName());
                } else {
                    System.out.println("Erro -> Não foi possível criar o arquivo: " + arquivo.getName());
                }
            } catch (IOException e) {
                System.out.println("Erro -> Falha ao criar " + arquivo.getName() + ": " + e.getMessage());
            }
        }
    }
}