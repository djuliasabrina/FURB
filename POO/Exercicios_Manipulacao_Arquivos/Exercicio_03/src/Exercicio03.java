import java.io.File;
import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) throws Exception {
        Scanner s = new Scanner(System.in);

        // Solicita o caminho do diretório
        System.out.println("Informe o caminho do diretório: ");
        String dire = s.nextLine();
        File caminho = new File(dire);

        // Verifica se o caminho é valido
        if (!caminho.exists() || !caminho.isDirectory()) {
            System.out.println("Caminho inválido ou não é um diretório.");
            return;
        }

        // Lista os arquivos e subpastas
        File[] itens = caminho.listFiles();
        if (itens == null) {
            System.out.println("Falha ao listar o conteúdo do diretório.");
            return;
        }

        if (itens.length == 0) {
            System.out.println("O diretório está vazio.");
            return;
        }

        // Exibe o nome e o tipo de cada item
        long qtdArquivos = 0;
        long qtdSubpastas = 0;
        long somaTamanhoArquivos = 0;
        long maiorArquivo = -1;
        String nomeMaiorArquivo = "";

        for (File i : itens) {
            if (i.isFile()) {
                long tamanho = i.length();
                System.out.println("Arquivo: " + i.getName() + " - Tamanho: " + tamanho + " bytes");
                qtdArquivos++;
                somaTamanhoArquivos += tamanho;

                if (tamanho > maiorArquivo) {
                    maiorArquivo = tamanho;
                    nomeMaiorArquivo = i.getName();
                } else if (i.isDirectory()) {
                    System.out.println("Subpasta: " + i.getName());
                    qtdSubpastas++;
                }
            }
        }

        System.out.println("--- RESUMO ---");
        System.out.println("Quantidade de arquivos: " + qtdArquivos);
        System.out.println("Quantidade de subpastas: " + qtdSubpastas);
        System.out.println("Soma do tamanho dos arquivos: " + somaTamanhoArquivos);
        System.out.println("Nome do maior arquivo: " + nomeMaiorArquivo + " | Tamanho: " + maiorArquivo);

        s.close();

    }
}
