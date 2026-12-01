import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Exercicio10 {

    private static final File PASTA = new File("C:\\Users\\Windows\\Documents\\teste");
    private static final File ARQUIVO_PRINCIPAL = new File(PASTA, "biblioteca.ser");
    private static final DateTimeFormatter FORMATO_NOME = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
    private static final DateTimeFormatter FORMATO_EXIBICAO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final Scanner s = new Scanner(System.in);
    private Biblioteca biblioteca;

    public Exercicio10() {
        if (!PASTA.exists()) {
            PASTA.mkdirs();
        }

        carregarInicial();
        executarMenu();
        s.close();
    }

    private void carregarInicial() {
        if (!ARQUIVO_PRINCIPAL.exists()) {
            biblioteca = new Biblioteca();
            System.out.println("Arquivo biblioteca.ser não encontrado. Iniciando biblioteca vazia.");
            return;
        }

        try {
            biblioteca = lerBibliotecaDeArquivo(ARQUIVO_PRINCIPAL);
            System.out.println("Estado carregado com sucesso de biblioteca.ser.");
        } catch (Exception e) {
            biblioteca = new Biblioteca();
            System.out.println("Falha ao ler biblioteca.ser: " + e.getMessage());
            System.out.println("O arquivo principal foi preservado. Use a opção de restaurar cópia no menu se desejar.");
        }
    }

    private Biblioteca lerBibliotecaDeArquivo(File arquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            Object obj = ois.readObject();
            if (!(obj instanceof Biblioteca)) {
                throw new IOException("O conteúdo do arquivo não é uma instância válida de Biblioteca.");
            }
            return (Biblioteca) obj;
        }
    }

    private void salvarComSeguranca() {
        File arquivoTemp = new File(PASTA, "biblioteca.ser.tmp");

        // 1. Grava primeiro no arquivo temporário
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivoTemp))) {
            oos.writeObject(biblioteca);
        } catch (IOException e) {
            if (arquivoTemp.exists()) {
                arquivoTemp.delete();
            }
            System.out.println("Erro ao gravar arquivo temporário. Arquivo principal preservado: " + e.getMessage());
            return;
        }

        // 2. Se já existe arquivo principal, cria cópia de segurança com data e hora antes de substituir
        if (ARQUIVO_PRINCIPAL.exists()) {
            String timestamp = LocalDateTime.now().format(FORMATO_NOME);
            File backup = new File(PASTA, "biblioteca_" + timestamp + ".ser");
            try {
                Files.copy(ARQUIVO_PRINCIPAL.toPath(), backup.toPath(), StandardCopyOption.COPY_ATTRIBUTES);
            } catch (IOException e) {
                arquivoTemp.delete();
                System.out.println("Erro ao criar cópia de segurança. Arquivo principal preservado: " + e.getMessage());
                return;
            }
        }

        // 3. Substitui o arquivo principal pelo temporário já gravado com sucesso
        try {
            Files.move(arquivoTemp.toPath(), ARQUIVO_PRINCIPAL.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Alterações salvas em biblioteca.ser.");
        } catch (IOException e) {
            System.out.println("Erro ao atualizar biblioteca.ser a partir do temporário: " + e.getMessage());
        }
    }

    private File[] listarCopiasOrdenadas() {
        File[] copias = PASTA.listFiles((dir, nome) ->
                nome.startsWith("biblioteca_") && nome.endsWith(".ser") && !nome.equals("biblioteca.ser"));

        if (copias == null) {
            return new File[0];
        }

        Arrays.sort(copias, Comparator.comparingLong(File::lastModified).reversed());
        return copias;
    }

    private void listarCopias() {
        File[] copias = listarCopiasOrdenadas();
        if (copias.length == 0) {
            System.out.println("Nenhuma cópia de segurança encontrada.");
            return;
        }

        System.out.println("\n--- Cópias de segurança (mais recente para a mais antiga) ---");
        for (int i = 0; i < copias.length; i++) {
            File f = copias[i];
            LocalDateTime dataHora = LocalDateTime.ofInstant(
                    Instant.ofEpochMilli(f.lastModified()), ZoneId.systemDefault());
            System.out.printf("%d - %s | Data: %s | Tamanho: %d bytes%n",
                    i + 1, f.getName(), dataHora.format(FORMATO_EXIBICAO), f.length());
        }
    }

    private void restaurarCopia() {
        File[] copias = listarCopiasOrdenadas();
        if (copias.length == 0) {
            System.out.println("Não há cópias de segurança disponíveis para restaurar.");
            return;
        }

        listarCopias();
        System.out.print("Escolha o número da cópia para restaurar (0 para cancelar): ");
        int escolha = Integer.parseInt(s.nextLine().trim());
        if (escolha == 0) {
            return;
        }
        if (escolha < 1 || escolha > copias.length) {
            System.out.println("Opção inválida.");
            return;
        }

        File copiaEscolhida = copias[escolha - 1];
        try {
            // Valida antes de sobrescrever o arquivo principal
            Biblioteca restaurada = lerBibliotecaDeArquivo(copiaEscolhida);
            Files.copy(copiaEscolhida.toPath(), ARQUIVO_PRINCIPAL.toPath(), StandardCopyOption.REPLACE_EXISTING);
            this.biblioteca = restaurada;
            System.out.println("Cópia '" + copiaEscolhida.getName() + "' restaurada com sucesso!");
        } catch (Exception e) {
            System.out.println("A cópia selecionada não pôde ser restaurada (falha na desserialização): " + e.getMessage());
        }
    }

    private void excluirCopia() {
        File[] copias = listarCopiasOrdenadas();
        if (copias.length == 0) {
            System.out.println("Não há cópias de segurança para excluir.");
            return;
        }

        listarCopias();
        System.out.print("Escolha o número da cópia para excluir (0 para cancelar): ");
        int escolha = Integer.parseInt(s.nextLine().trim());
        if (escolha == 0) {
            return;
        }
        if (escolha < 1 || escolha > copias.length) {
            System.out.println("Opção inválida.");
            return;
        }

        File copiaEscolhida = copias[escolha - 1];
        System.out.print("Confirma a exclusão de '" + copiaEscolhida.getName() + "'? (s/n): ");
        String confirmacao = s.nextLine().trim();

        if (!confirmacao.equalsIgnoreCase("s")) {
            System.out.println("Exclusão cancelada.");
            return;
        }

        boolean removida = copiaEscolhida.delete();
        if (removida) {
            System.out.println("Cópia '" + copiaEscolhida.getName() + "' excluída com sucesso.");
        } else {
            System.out.println("Não foi possível excluir '" + copiaEscolhida.getName() + "'.");
        }
    }

    private void executarMenu() {
        int opcao;
        do {
            System.out.println("\n--- Biblioteca ---");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Consultar livros disponíveis");
            System.out.println("3 - Registrar empréstimo");
            System.out.println("4 - Registrar devolução");
            System.out.println("5 - Ver histórico de empréstimos");
            System.out.println("6 - Listar cópias de segurança");
            System.out.println("7 - Restaurar cópia de segurança");
            System.out.println("8 - Excluir cópia de segurança");
            System.out.println("0 - Sair");
            System.out.print("Opção escolhida: ");

            try {
                opcao = Integer.parseInt(s.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
                opcao = -1;
                continue;
            }

            try {
                switch (opcao) {
                    case 1 -> {
                        System.out.print("Código do livro: ");
                        int codigo = Integer.parseInt(s.nextLine().trim());
                        System.out.print("Título: ");
                        String titulo = s.nextLine().trim();
                        System.out.print("Autor: ");
                        String autor = s.nextLine().trim();
                        biblioteca.cadastrarLivro(new Livro(codigo, titulo, autor));
                        salvarComSeguranca();
                    }
                    case 2 -> {
                        List<Livro> disponiveis = biblioteca.listarDisponiveis();
                        if (disponiveis.isEmpty()) {
                            System.out.println("Nenhum livro disponível no momento.");
                        } else {
                            disponiveis.forEach(System.out::println);
                        }
                    }
                    case 3 -> {
                        System.out.print("Código do livro: ");
                        int codigo = Integer.parseInt(s.nextLine().trim());
                        System.out.print("Nome do usuário: ");
                        String usuario = s.nextLine().trim();
                        biblioteca.registrarEmprestimo(codigo, usuario);
                        salvarComSeguranca();
                    }
                    case 4 -> {
                        System.out.print("Código do livro: ");
                        int codigo = Integer.parseInt(s.nextLine().trim());
                        biblioteca.registrarDevolucao(codigo);
                        salvarComSeguranca();
                    }
                    case 5 -> {
                        if (biblioteca.getHistorico().isEmpty()) {
                            System.out.println("Nenhum empréstimo registrado.");
                        } else {
                            biblioteca.getHistorico().forEach(System.out::println);
                        }
                    }
                    case 6 -> listarCopias();
                    case 7 -> restaurarCopia();
                    case 8 -> excluirCopia();
                    case 0 -> System.out.println("Saindo...");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    public static void main(String[] args) {
        new Exercicio10();
    }
}