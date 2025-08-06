import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<sensor> listaSensor =new ArrayList<>();
        List<List<Double>> listaLeitura = new ArrayList<>();

        for(int i = 1; i <= 3; i++) {
            listaSensor.add(new sensor(String.valueOf(i)));
            listaLeitura.add(gerarLeitura(i));

        }

        SistemaMonitoramento sistema = new SistemaMonitoramento();
        sistema.processatSensores(listaSensor, listaLeitura);

    }
}
