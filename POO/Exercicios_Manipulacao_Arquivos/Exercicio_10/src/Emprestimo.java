import java.io.Serializable;
import java.time.LocalDate;

public class Emprestimo implements Serializable {
    private static final long serialVersionUID = 1L;

    private int codigoLivro;
    private String tituloLivro;
    private String usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(int codigoLivro, String tituloLivro, String usuario, LocalDate dataEmprestimo,
            LocalDate dataDevolucao) {
        this.codigoLivro = codigoLivro;
        this.tituloLivro = tituloLivro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    public int getCodigoLivro() {
        return codigoLivro;
    }

    public void setCodigoLivro(int codigoLivro) {
        this.codigoLivro = codigoLivro;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public void setTituloLivro(String tituloLivro) {
        this.tituloLivro = tituloLivro;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public void registrarDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    @Override
    public String toString() {
        String devolucaoStr;

        if (dataDevolucao == null) {
            devolucaoStr = "Em aberto";
        } else {
            devolucaoStr = dataDevolucao.toString();
        }

        return "Livro [" + codigoLivro + "] " + tituloLivro +
                " | Usuário: " + usuario +
                " | Empréstimo: " + dataEmprestimo +
                " | Devolução: " + devolucaoStr;
    }

    public boolean isAtivo() {
        return dataDevolucao == null;
    }
}