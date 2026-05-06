import java.util.HashMap;
import java.util.Map;

public class MotorInferencia {

    private double[] probabilidades;

    public MotorInferencia(int cantidadHipotesis) {
        probabilidades = new double[cantidadHipotesis];
    }

    public void actualizarProbabilidades(HashMap<Integer, Double> impactosPregunta, double respuestaUsuario) {

        for (Map.Entry<Integer, Double> entrada : impactosPregunta.entrySet()) {
            int indiceHipotesis = entrada.getKey();
            double peso = entrada.getValue();

            double incremento = peso * respuestaUsuario;
            probabilidades[indiceHipotesis] += incremento;
        }
    }

    public double[] normalizarPorcentajes() {
        double total = 0.0;

        for (double valor : probabilidades) {
            total += valor;
        }

        double[] porcentajes = new double[probabilidades.length];

        if (total == 0.0) {
            return porcentajes;
        }

        for (int i = 0; i < probabilidades.length; i++) {
            porcentajes[i] = (probabilidades[i] / total) * 100;
        }

        return porcentajes;
    }

    public double[] getProbabilidades() {
        return probabilidades;
    }
}

