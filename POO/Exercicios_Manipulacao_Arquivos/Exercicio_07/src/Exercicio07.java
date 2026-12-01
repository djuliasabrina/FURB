import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class Exercicio07 {
    Scanner s = new Scanner(System.in);
    Controle c = new Controle();
    File arquivo = new File("C:\\Users\\Windows\\Documents\\teste\\estoque.dat");

    public Exercicio07() {

            if (arquivo.exists()) {
                carregarArquivo();
            }

            int opcao = 0;

            do {
                // Exibe o menu
                System.out.println("--- Exibindo o menu ---");
                System.out.println("\n1 - Cadastrar produto" +
                        "\n2 - Listar estoque" +
                        "\n3 - Registrar entrada" +
                        "\n4 - Registrar saída" +
                        "\n0 - Sair");
                System.out.println("Opção escolhida: ");
                opcao = Integer.parseInt(s.nextLine().trim());

                switch (opcao) {
                    case 1:
                        cadastrarProduto();
                        break;

                    case 2:
                        listarEstoque();
                        break;

                    case 3:
                        registrarEntrada();
                        break;

                    case 4:
                        registrarSaida();
                        break;

                    case 0:
                        System.out.println("Saindo...");
                        break;

                    default:
                        break;
                }

            } while (opcao != 0);


        s.close();
    }

    private void registrarSaida() {
        System.out.print("Digite o código do produto que deseja: ");
        int codigo = Integer.parseInt(s.nextLine().trim());

        System.out.print("Informe a quantidade de saída: ");
        int quantidade = Integer.parseInt(s.nextLine().trim());

        c.registrarSaida(codigo, quantidade);
        int novaQtde = c.buscarProduto(codigo).getQtdDisponivel();

        try (RandomAccessFile raf = new RandomAccessFile(arquivo, "rw")) {
            while (raf.getFilePointer() + 16 <= raf.length()) {
                int codAtual = raf.readInt();

                if (codAtual == codigo) {
                    raf.writeInt(novaQtde);
                    System.out.println("Movimentação registrada! Saldo atual: " + novaQtde);
                    return;
                }

                // Se não é o produto procurado, pula os 4 bytes da quantidade + 8 bytes do
                // preço
                raf.skipBytes(12);
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void registrarEntrada() {
        System.out.print("Digite o código do produto que deseja: ");
        int codigo = Integer.parseInt(s.nextLine().trim());

        System.out.print("Informe a quantidade de entrada: ");
        int quantidade = Integer.parseInt(s.nextLine().trim());

        c.registrarEntrada(codigo, quantidade);
        int novaQtde = c.buscarProduto(codigo).getQtdDisponivel();

        // + 16: cada produto tem 16 bytes (int código = 4 bytes + int quantidade = 4
        // bytes + double preço = 8 bytes).
        try (RandomAccessFile raf = new RandomAccessFile(arquivo, "rw")) {
            while (raf.getFilePointer() + 16 <= raf.length()) {
                int codAtual = raf.readInt();

                if (codAtual == codigo) {
                    raf.writeInt(novaQtde);
                    System.out.println("Movimentação registrada! Saldo atual: " + novaQtde);
                    return ;
                }

                // Se não é o produto procurado, pula os 4 bytes da quantidade + 8 bytes do
                // preço
                raf.skipBytes(12);
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarEstoque() {
        System.out.println(c.listarProdutos());
    }

    private void cadastrarProduto() {
        System.out.print("Digite o código do produto: ");
        int codigo = Integer.parseInt(s.nextLine().trim());

        System.out.print("Digite a quantidade disponível: ");
        int quantidade = Integer.parseInt(s.nextLine().trim());

        System.out.print("Digite o preço unitário: ");
        double preco = Double.parseDouble(s.nextLine().trim());

        c.cadastrarProduto(new Produto(codigo, quantidade, preco));

        // Grava no arquivo
        try (FileOutputStream fos = new FileOutputStream(arquivo, true);
                DataOutputStream dos = new DataOutputStream(fos)) {
            dos.writeInt(codigo);
            dos.writeInt(quantidade);
            dos.writeDouble(preco);

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

    }

    // Lê o arquivo as informações q já tem, e adiciona na lista
    private void carregarArquivo() {
    try (DataInputStream dis = new DataInputStream(new FileInputStream(arquivo))) {
        while (dis.available() >= 16) {
            int codigo = dis.readInt();
            int quantidade = dis.readInt();
            double preco = dis.readDouble();
            c.cadastrarProduto(new Produto(codigo, quantidade, preco));
        }
    } catch (Exception e) {
        System.out.println("Erro ao carregar arquivo: " + e.getMessage());
    }
}

    public static void main(String[] args) throws Exception {
        new Exercicio07();
    }
}
