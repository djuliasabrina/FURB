public class ArgumentoNaoEhArquivoException extends IllegalArgumentException{
    
    public ArgumentoNaoEhArquivoException(String arquivo){
        super("O argumento" + arquivo + " não é arquivo.");
    }
}
