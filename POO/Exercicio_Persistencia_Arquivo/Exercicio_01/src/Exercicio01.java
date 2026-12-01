import java.io.File;
import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) throws Exception {
        Scanner s = new Scanner(System.in);

        System.out.print("Informe um diretório: ");
        String diretorio = s.nextLine().trim();

        File pasta = new File(diretorio);

        if (!pasta.exists() || !pasta.isDirectory()) {
            System.out.println("Diretório inválido ou não encontrado.");
            s.close();
            return;
        }

        long somaEmBytes = calcularTamanhoDiretorio(pasta);
        // Divide por (1024.0 * 1024.0) para converter bytes em MB binários e manter as
        // casas decimais (evita divisão inteira)
        double somaEmMegaBytes = somaEmBytes / (1024.0 * 1024.0);

        System.out.printf("Soma total dos arquivos: %.2f MB (%d bytes)%n", somaEmMegaBytes, somaEmBytes);

        s.close();

    }

    public static long calcularTamanhoDiretorio(File diretorio) {
        long totalbytes = 0;
        File[] itens = diretorio.listFiles();

        // listfiles() pode retornar null
        if (itens == null) {
            return 0;
        }

        for (File item : itens) {
            if (item.isFile()) {
                totalbytes += item.length();
            } else if (item.isDirectory()) {
                totalbytes += calcularTamanhoDiretorio(item);
            }
        }

        return totalbytes;
    }
}
