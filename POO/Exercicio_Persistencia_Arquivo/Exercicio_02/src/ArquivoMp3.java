import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;

public class ArquivoMp3 {
    private static final int TAMANHO_TAG = 128;

    private TagMp3 tag;

    public ArquivoMp3(String nomeArquivo) throws FileNotFoundException {
        File arquivo = new File(nomeArquivo);

        if (!arquivo.exists()) {
            throw new FileNotFoundException("Arquivo '" + nomeArquivo + "' não encontrado.");
        }

        if (arquivo.isDirectory()) {
            throw new ArgumentoNaoEhArquivoException(nomeArquivo);
        }

        byte[] dados = new byte[TAMANHO_TAG];
        try (RandomAccessFile raf = new RandomAccessFile(arquivo, "r")) {
            if (raf.length() < TAMANHO_TAG) {
                throw new ArquivoNaoTemTagMp3(nomeArquivo);
            }
            raf.seek(raf.length() - TAMANHO_TAG);
            raf.readFully(dados);

        } catch (Exception e) {
            throw new FileNotFoundException("Erro ao ler '" + nomeArquivo + "': " + e.getMessage());
        }

        if (!"TAG".equals(texto(dados, 0, 3))) {
            throw new ArquivoNaoTemTagMp3(nomeArquivo);
        }

        tag = new TagMp3();
        tag.setTitulo(texto(dados, 3, 30));
        tag.setArtista(texto(dados, 33, 30));
        tag.setAlbum(texto(dados, 63, 30));
        tag.setAno(converterAno(texto(dados, 93, 4)));
        tag.setComentario(texto(dados, 97, 28));
        // byte 125 = flag de trilha (sempre zero)
        tag.setNumeroFaixa(dados[126] & 0xFF);
        tag.setGenero(dados[127] & 0xFF);
    }

    public TagMp3 getTagMp3() {
        return tag;
    }

    private String texto(byte[] dados, int inicio, int tamanho) {
        return new String(dados, inicio, tamanho, StandardCharsets.ISO_8859_1)
                .replace('\0', ' ')
                .trim();
    }

    private int converterAno(String valor) {
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
