import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class Exercicio08 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        // Solicita e limpa espaços extras ao redor do caminho digitado
        System.out.print("Informe o caminho da pasta: ");
        String caminho = s.nextLine().trim();

        File pasta = new File(caminho);

        // Garante que o caminho existe e aponta para um diretório válido
        if (!pasta.exists() || !pasta.isDirectory()) {
            System.out.println("Caminho inválido ou não é uma pasta.");
            s.close();
            return;
        }

        // Lista apenas o primeiro nível da pasta (não entra em subpastas já existentes)
        File[] itens = pasta.listFiles();
        if (itens != null) {
            for (File item : itens) {
                // Ignora diretórios para preservar o que já está dentro de subpastas
                if (item.isFile()) {
                    moverArquivo(pasta, item);
                }
            }
        }

        System.out.println("Organização concluída.");
        s.close();
    }

    private static void moverArquivo(File pastaBase, File arquivo) {
        String nome = arquivo.getName();
        int ponto = nome.lastIndexOf('.');

        String nomeBase;
        String subpastaNome;

        // Considera extensão válida apenas quando há nome antes do ponto e caracteres após ele
        if (ponto > 0 && ponto < nome.length() - 1) {
            nomeBase = nome.substring(0, ponto);
            // Converte para minúsculas para agrupar extensões como .PDF e .pdf na mesma pasta
            subpastaNome = nome.substring(ponto + 1).toLowerCase();
        } else {
            nomeBase = nome;
            subpastaNome = "sem_extensao";
        }

        // Cria a subpasta da extensão caso ainda não exista
        File pastaDestino = new File(pastaBase, subpastaNome);
        if (!pastaDestino.exists()) {
            pastaDestino.mkdirs();
        }

        // Mantém o ponto e a extensão original do arquivo ao montar o caminho de destino
        String extensaoComPonto = (ponto > 0 && ponto < nome.length() - 1) ? nome.substring(ponto) : "";
        File destinoFinal = resolverNomeDisponivel(pastaDestino, nomeBase, extensaoComPonto);

        try {
            // Move o arquivo da pasta original para a subpasta de destino
            Files.move(arquivo.toPath(), destinoFinal.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.out.println("Erro ao mover '" + nome + "': " + e.getMessage());
        }
    }

    private static File resolverNomeDisponivel(File pastaDestino, String nomeBase, String extensaoComPonto) {
        File candidato = new File(pastaDestino, nomeBase + extensaoComPonto);
        int contador = 2;

        // Se já existir um arquivo com o mesmo nome, testa nome_2, nome_3, etc.
        while (candidato.exists()) {
            candidato = new File(pastaDestino, nomeBase + "_" + contador + extensaoComPonto);
            contador++;
        }

        return candidato;
    }
}