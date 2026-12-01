public class Medicao {

    private int codigo;
    private double temperatura;
    private boolean valida;

    public Medicao(int codigo, double temperatura, boolean valida) {
        this.codigo = codigo;
        this.temperatura = temperatura;
        this.valida = valida;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public boolean isValida() {
        return valida;
    }

    public void setValida(boolean valida) {
        this.valida = valida;
    }

}
