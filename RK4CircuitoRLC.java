/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RK4CircuitoRLC;
import java.util.Locale;

/**
 *
 * @author Carde
 */
public class RK4CircuitoRLC {

      static final double WD = Math.sqrt(0.96); // frecuencia amortiguada ≈ 0.979796

    // Vector de derivadas F(t, Y) donde Y[0] = y1 (carga) e Y[1] = y2 (corriente)
    public static double[] evaluarSistema(double t, double[] Y) {
        double y1 = Y[0];
        double y2 = Y[1];

        // TODO 1
        double dy1 = y2;
        double dy2 = -y1 - 0.4 * y2;

        return new double[]{dy1, dy2};
    }

    // Suma vectorial escalada: res[i] = A[i] + factor * B[i]
    public static double[] sumaEscalada(double[] A, double factor, double[] B) {
        int n = A.length;
        double[] res = new double[n];
        for (int i = 0; i < n; i++) {
            res[i] = A[i] + factor * B[i];
        }
        return res;
    }

    // Solución analítica exacta de la carga
    public static double qExacta(double t) {
        return Math.exp(-0.2 * t) * (Math.cos(WD * t) + (0.2 / WD) * Math.sin(WD * t));
    }

    public static void imprimirFila(int n, double t, double[] Y) {
        double qe = qExacta(t);
        double error = Math.abs(qe - Y[0]);
        System.out.printf(Locale.US, "%d\t%.2f\t%.6f\t%.6f\t%.6f\t%.2e%n",
                n, t, Y[0], Y[1], qe, error);
    }

    public static void main(String[] args) {
        double t0 = 0.0;
        double h = 0.2;     // Variar: 0.2, 0.1, 0.05
        int nPuntos = 25;   // Puntos a calcular después del inicial

        double[] Y = {1.0, 0.0}; // q(0) = 1.0, q'(0) = 0.0
        double t = t0;

        System.out.println("n\tt_n\ty1 (Carga)\ty2 (Corr)\tq_exacta\tError abs");
        System.out.println("---------------------------------------------------------------");
        imprimirFila(0, t, Y);

        for (int i = 0; i < nPuntos; i++) {
            double[] k1 = evaluarSistema(t, Y);
            double[] k2 = evaluarSistema(t + h / 2.0, sumaEscalada(Y, h / 2.0, k1));
            double[] k3 = evaluarSistema(t + h / 2.0, sumaEscalada(Y, h / 2.0, k2));

            // TODO 2
            double[] k4 = evaluarSistema(t + h, sumaEscalada(Y, h, k3));

            // TODO 3
            for (int j = 0; j < Y.length; j++) {
                Y[j] = Y[j] + (h / 6.0) * (k1[j] + 2 * k2[j] + 2 * k3[j] + k4[j]);
            }

            t += h;
            imprimirFila(i + 1, t, Y);
        }
    }
}
