import java.util.ArrayList;
import java.util.List;

public class sistemaMonitoramento {
    private List<sensor> sensoresValidos;
    private List<ErroSensor> sensoresComErro;

    public sistemaMonitoramento() {
        this.sensoresValidos = new ArrayList<>();
        this.sensoresComErro = new ArrayList<>();

    }
    public void processarSensores(List<sensor> ListaSensor, List<List<Double>> listaLeitura) {
        for(int i = 0; i < ListaSensor.size(); i++) {
            sensor sensor = ListaSensor.get(i);
            List<Double> leituras = listaLeitura.get(i);
            try {
                sensor.registrarLeituras(leituras);
                sensoresValidos.add(sensor);
            }
            catch (IllegalArgumentException | LeituraInvalidaExeception e) {
            sensoresComErro.add(new ErroSensor(sensor.getId(),e.getMessage()));
            }
        }
    }
    public  void exibirRelatorio() {
        System.out.println("");
    }
}
