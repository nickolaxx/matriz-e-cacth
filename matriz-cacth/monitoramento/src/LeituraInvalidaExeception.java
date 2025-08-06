public class LeituraInvalidaExeception extends RuntimeException {
    public LeituraInvalidaExeception(int posicao, double temperatura) {
      super("leitura inválida na posição" + posicao + ": " + temperatura + "ºC");


    }
}
