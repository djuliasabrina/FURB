import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Scanner;

public class Exercicio09 {

    // Guarda os totais e estatísticas coletados durante a varredura recursiva
    private static class ResumoInventario {
        int quantidadeArquivos = 0;
        int quantidadeSubpastas = 0;
        long tamanhoTotalBytes = 0;
        long maiorTamanhoBytes = -1;
        String caminhoMaiorArquivo = null;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        // Solicita e limpa espaços extras do caminho da pasta-raiz
        System.out.print("Informe o caminho da pasta-raiz: ");
        String caminho = s.nextLine().trim();

        File raiz = new File(caminho);

        // Valida se o caminho existe e corresponde a um diretório
        if (!raiz.exists() || !raiz.isDirectory()) {
            System.out.println("Caminho inválido ou não é uma pasta.");
            s.close();
            return;
        }

        // Salva o inventario.csv fora da pasta analisada (na pasta pai da raiz)
        File pastaSaida = raiz.getAbsoluteFile().getParentFile();
        if (pastaSaida == null) {
            pastaSaida = new File(".");
        }
        File csvSaida = new File(pastaSaida, "inventario.csv");

        ResumoInventario resumo = new ResumoInventario();
        Path raizPath = raiz.toPath().toAbsolutePath().normalize();

        // Abre o arquivo CSV com UTF-8 e escreve o cabeçalho antes de percorrer a árvore
        try (PrintWriter pw = new PrintWriter(new FileWriter(csvSaida, StandardCharsets.UTF_8))) {
            pw.println("caminho_relativo;extensao;tamanho_bytes");
            percorrerRecursivo(raiz, raizPath, resumo, pw);
        } catch (IOException e) {
            System.out.println("Erro ao gerar inventario.csv: " + e.getMessage());
            s.close();
            return;
        }

        // Exibe o resumo final no console (sem contabilizar a própria pasta-raiz)
        System.out.println("\n--- Resumo do Inventário ---");
        System.out.println("Quantidade de arquivos: " + resumo.quantidadeArquivos);
        System.out.println("Quantidade de subpastas: " + resumo.quantidadeSubpastas);
        System.out.println("Tamanho total (bytes): " + resumo.tamanhoTotalBytes);

        if (resumo.quantidadeArquivos > 0 && resumo.caminhoMaiorArquivo != null) {
            System.out.println("Maior arquivo: " + resumo.caminhoMaiorArquivo + " (" + resumo.maiorTamanhoBytes + " bytes)");
        } else {
            System.out.println("Maior arquivo: nenhum arquivo encontrado.");
        }

        System.out.println("CSV salvo em: " + csvSaida.getAbsolutePath());
        s.close();
    }

    private static void percorrerRecursivo(File pastaAtual, Path raizPath, ResumoInventario resumo, PrintWriter pw) {
        File[] itens = pastaAtual.listFiles();

        // Se a pasta não puder ser listada (ex.: falta de permissão), avisa e segue nas demais
        if (itens == null) {
            System.out.println("Aviso: não foi possível listar a pasta -> " + pastaAtual.getAbsolutePath());
            return;
        }

        for (File item : itens) {
            if (item.isDirectory()) {
                // Conta apenas subpastas encontradas e desce recursivamente nelas
                resumo.quantidadeSubpastas++;
                percorrerRecursivo(item, raizPath, resumo, pw);
            } else if (item.isFile()) {
                long tamanho = item.length();

                // Calcula o caminho relativo à pasta-raiz usando '/' como separador padrão
                String relativo = raizPath.relativize(item.toPath().toAbsolutePath().normalize())
                        .toString()
                        .replace('\\', '/');
                String extensao = extrairExtensao(item.getName());

                resumo.quantidadeArquivos++;
                resumo.tamanhoTotalBytes += tamanho;

                // Atualiza o registro do maior arquivo quando encontra um tamanho maior
                if (tamanho > resumo.maiorTamanhoBytes) {
                    resumo.maiorTamanhoBytes = tamanho;
                    resumo.caminhoMaiorArquivo = relativo;
                }

                // Escreve uma linha por arquivo no inventario.csv
                pw.println(escaparCsv(relativo) + ";" + escaparCsv(extensao) + ";" + tamanho);
            }
        }
    }

    private static String extrairExtensao(String nomeArquivo) {
        int ponto = nomeArquivo.lastIndexOf('.');

        // Só considera extensão se houver ponto após o primeiro caractere e antes do fim do nome
        if (ponto > 0 && ponto < nomeArquivo.length() - 1) {
            return nomeArquivo.substring(ponto + 1).toLowerCase();
        }
        return "sem_extensao";
    }

    private static String escaparCsv(String campo) {
        // Protege valores que contenham separador, aspas ou quebra de linha no CSV
        if (campo.contains(";") || campo.contains("\"") || campo.contains("\n")) {
            return "\"" + campo.replace("\"", "\"\"") + "\"";
        }
        return campo;
    }
}