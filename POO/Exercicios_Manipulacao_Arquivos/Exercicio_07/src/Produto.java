public class Produto {

    private int codigo;
    private int qtdDisponivel;
    private double precoUnitario;

    public Produto(int codigo, int qtdDisponivel, double precoUnitario) {
        this.codigo = codigo;
        this.qtdDisponivel = qtdDisponivel;
        this.precoUnitario = precoUnitario;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getQtdDisponivel() {
        return qtdDisponivel;
    }

    public void setQtdDisponivel(int qtdDisponivel) throws IllegalArgumentException{
        if (qtdDisponivel < 0) {
            throw new IllegalArgumentException("Quantidade disponível deve ser maior oiu igual a 0.");
        }
        this.qtdDisponivel = qtdDisponivel;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) throws NumeroNaoPodeSerNegativoException{
        if (precoUnitario <= 0) {
            throw new NumeroNaoPodeSerNegativoException("Preco unitário");
        }
        this.precoUnitario = precoUnitario;
    }

}
