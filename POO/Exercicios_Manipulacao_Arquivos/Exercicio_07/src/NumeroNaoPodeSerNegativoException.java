public class NumeroNaoPodeSerNegativoException extends IllegalArgumentException {

    public NumeroNaoPodeSerNegativoException(String campo){
        super("O campo " + campo + " deve ser maior que 0.");
    }
}
