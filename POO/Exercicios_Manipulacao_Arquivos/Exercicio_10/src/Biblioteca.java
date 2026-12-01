import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Biblioteca implements Serializable {
    private static final long serialVersionUID = 1L;

    private Map<Integer, Livro> livros = new LinkedHashMap<>();
    private List<Emprestimo> historico = new ArrayList<>();

    public void cadastrarLivro(Livro livro) {
        if (livros.containsKey(livro.getCodigo())) {
            throw new IllegalArgumentException("Já existe um livro com o código " + livro.getCodigo() + ".");
        }
        livros.put(livro.getCodigo(), livro);
    }

    public List<Livro> listarDisponiveis() {
        List<Livro> disponiveis = new ArrayList<>();
        for (Livro livro : livros.values()) {
            if (livro.isDisponivel()) {
                disponiveis.add(livro);
            }
        }
        return disponiveis;
    }

    public List<Livro> listarTodosLivros() {
        return new ArrayList<>(livros.values());
    }

    public void registrarEmprestimo(int codigoLivro, String usuario) {
        Livro livro = livros.get(codigoLivro);
        if (livro == null) {
            throw new IllegalArgumentException("Livro não encontrado.");
        }
        if (!livro.isDisponivel()) {
            throw new IllegalStateException("O livro '" + livro.getTitulo() + "' já está emprestado.");
        }

        livro.setDisponivel(false);
        historico.add(new Emprestimo(codigoLivro, livro.getTitulo(), usuario, LocalDate.now(), null));
    }

    public void registrarDevolucao(int codigoLivro) {
        Livro livro = livros.get(codigoLivro);
        if (livro == null) {
            throw new IllegalArgumentException("Livro não encontrado.");
        }
        if (livro.isDisponivel()) {
            throw new IllegalStateException("O livro '" + livro.getTitulo() + "' já consta como disponível.");
        }

        for (int i = historico.size() - 1; i >= 0; i--) {
            Emprestimo emp = historico.get(i);
            if (emp.getCodigoLivro() == codigoLivro && emp.isAtivo()) {
                emp.registrarDevolucao(LocalDate.now());
                break;
            }
        }

        livro.setDisponivel(true);
    }

    public List<Emprestimo> getHistorico() {
        return historico;
    }
}