import java.util.ArrayList;
import java.util.List;

public class sensor {
   private String id;
   private List<Double> leituras;

   public sensor(String id) {
       this.id = id;
       this.leituras = new ArrayList<>();
   }

   public void registrarLeituras(List<Double> leituras) throws LeituraInvalidaExeception {
       if(leituras.size() !=100) {
           throw new IllegalArgumentException("É obrigatorio ter 100 leituras");
       }
       for (int i = 0; i < leituras.size(); i++) {
           double temp = leituras.get(i);
           if(temp <-60 || temp > 60) {
               throw new LeituraInvalidaExeception(i, temp);
           }
       }
       this.leituras = leituras;
   }
   public String getId() {
       return id;
   }

}
