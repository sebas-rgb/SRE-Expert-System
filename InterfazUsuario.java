import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class InterfazUsuario {

    private BaseDeConocimiento base;
    private MotorInferencia motor;
    private Scanner scanner;

    public InterfazUsuario() {
        base = new BaseDeConocimiento();
        motor = new MotorInferencia(base.getHipotesis().length);
        scanner = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("========================================");
        System.out.println(" SISTEMA EXPERTO DE DIAGNÓSTICO SRE");
        System.out.println("========================================");
        System.out.println("Responda con:");
        System.out.println("s = Sí");
        System.out.println("n = No");
        System.out.println("? = No lo sé");
        System.out.println("----------------------------------------");

        Map<String, Double> mapaRespuestas = new HashMap<>();
        mapaRespuestas.put("s", 1.0);
        mapaRespuestas.put("n", 0.0);
        mapaRespuestas.put("?", 0.0);

        LinkedHashMap<String, HashMap<Integer, Double>> matriz = base.getMatrizPesos();

        for (Map.Entry<String, HashMap<Integer, Double>> entrada : matriz.entrySet()) {
            String pregunta = entrada.getKey();
            HashMap<Integer, Double> impactos = entrada.getValue();

            System.out.println();
            System.out.println(pregunta);
            System.out.print("Respuesta: ");

            String respuestaTexto = scanner.nextLine().trim().toLowerCase();

            double respuestaNumerica = mapaRespuestas.getOrDefault(respuestaTexto, 0.0);

            motor.actualizarProbabilidades(impactos, respuestaNumerica);
        }

        mostrarResultado();
    }

    private void mostrarResultado() {
        String[] hipotesis = base.getHipotesis();
        double[] porcentajes = motor.normalizarPorcentajes();

        ordenarDescendente(hipotesis, porcentajes);

        System.out.println();
        System.out.println("========================================");
        System.out.println(" RANKING FINAL DE HIPÓTESIS");
        System.out.println("========================================");

        for (int i = 0; i < hipotesis.length; i++) {
            System.out.printf("%d. %s - %.2f%%\n",
                    i + 1,
                    hipotesis[i],
                    porcentajes[i]);
        }
    }

    private void ordenarDescendente(String[] hipotesis, double[] porcentajes) {
        for (int i = 0; i < porcentajes.length - 1; i++) {
            for (int j = i + 1; j < porcentajes.length; j++) {
                if (porcentajes[j] > porcentajes[i]) {
                    double tempPorcentaje = porcentajes[i];
                    porcentajes[i] = porcentajes[j];
                    porcentajes[j] = tempPorcentaje;

                    String tempHipotesis = hipotesis[i];
                    hipotesis[i] = hipotesis[j];
                    hipotesis[j] = tempHipotesis;
                }
            }
        }
    }
}