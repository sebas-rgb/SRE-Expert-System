import java.util.LinkedHashMap;
import java.util.HashMap;
import java.util.Map;

public class BaseDeConocimiento {

    private String[] hipotesis;
    private LinkedHashMap<String, HashMap<Integer, Double>> matrizPesos;

    public BaseDeConocimiento() {
        inicializarHipotesis();
        inicializarMatrizPesos();
    }

    private void inicializarHipotesis() {
        hipotesis = new String[]{
                "Ataque DDoS en curso",
                "Falla de Base de Datos",
                "Certificado SSL expirado",
                "Cuello de botella en red",
                "Disco del servidor lleno"
        };
    }

    private void inicializarMatrizPesos() {
        matrizPesos = new LinkedHashMap<>();

        agregarPregunta("¿Hay un pico inusual de peticiones por segundo?",
                new double[]{0.90, 0.10, 0.00, 0.50, 0.00});

        agregarPregunta("¿Los logs muestran errores de conexión a la base de datos?",
                new double[]{0.00, 0.95, 0.00, 0.20, 0.00});

        agregarPregunta("¿El navegador muestra advertencias de certificado no válido?",
                new double[]{0.00, 0.00, 0.99, 0.00, 0.00});

        agregarPregunta("¿Hay alta latencia o pérdida de paquetes en la red?",
                new double[]{0.20, 0.10, 0.00, 0.90, 0.00});

        agregarPregunta("¿Los logs indican 'No space left on device'?",
                new double[]{0.00, 0.20, 0.00, 0.00, 0.99});

        agregarPregunta("¿El servicio responde con errores 500 de forma frecuente?",
                new double[]{0.20, 0.70, 0.00, 0.30, 0.40});

        agregarPregunta("¿El consumo de CPU del servidor está por encima del 90%?",
                new double[]{0.70, 0.20, 0.00, 0.30, 0.10});

        agregarPregunta("¿Las consultas SQL están tardando más de lo normal?",
                new double[]{0.00, 0.90, 0.00, 0.10, 0.20});
    }

    private void agregarPregunta(String pregunta, double[] pesos) {
        HashMap<Integer, Double> impactos = new HashMap<>();

        for (int i = 0; i < pesos.length; i++) {
            impactos.put(i, pesos[i]);
        }

        matrizPesos.put(pregunta, impactos);
    }

    public String[] getHipotesis() {
        return hipotesis;
    }

    public LinkedHashMap<String, HashMap<Integer, Double>> getMatrizPesos() {
        return matrizPesos;
    }
}