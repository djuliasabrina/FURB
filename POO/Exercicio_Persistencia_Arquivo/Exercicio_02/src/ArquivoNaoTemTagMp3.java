public class ArquivoNaoTemTagMp3 extends IllegalArgumentException{
    
    public ArquivoNaoTemTagMp3(String arquivo){
        super("O " + arquivo + " não possui tag MP3.");
    }
}
