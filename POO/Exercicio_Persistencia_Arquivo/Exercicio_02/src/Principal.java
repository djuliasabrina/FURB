import java.io.FileNotFoundException;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe o arquivo .mp3: ");
        String nome = sc.nextLine();

        try {
            ArquivoMp3 mp3 = new ArquivoMp3(nome);
            TagMp3 tag = mp3.getTagMp3();
            System.out.println("Título    : " + tag.getTitulo());
            System.out.println("Artista   : " + tag.getArtista());
            System.out.println("Álbum     : " + tag.getAlbum());
            System.out.println("Ano       : " + tag.getAno());
            System.out.println("Comentário: " + tag.getComentario());
        } catch (FileNotFoundException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (ArgumentoNaoEhArquivoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (ArquivoNaoTemTagMp3 e) {
            System.out.println("Erro: " + e.getMessage());
        }
        sc.close();
    }
}
