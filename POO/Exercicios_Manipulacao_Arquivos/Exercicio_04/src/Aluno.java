public class Aluno {

    private String nome;
    private double nota;
    
    public Aluno(String nome, double nota) {
        this.nome = nome;
        this.nota = nota;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) throws IllegalArgumentException{
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome deve ser preenchido.");
        }
        this.nome = nome;
    }
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) throws IllegalArgumentException{
        if (nota < 0) {
            throw new IllegalArgumentException("Nota deve maior ou igual a 0.");
        }
        this.nota = nota;
    }

    public boolean isAprovado(){
        return nota >= 6.0;
    }

    public String getAprovado(){
        if (nota >= 6) {
            return "Aprovado";
        }

        return "Reprovado";
    }

}
