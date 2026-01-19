package probabilidad;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class MedidasDispercionApp extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public MedidasDispercionApp(double[] datos) {
		setBackground(new Color(128, 255, 255));
        setTitle("Medidas de Dispersión");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        double rango = calcularRango(datos);
        double varianza = calcularVarianza(datos);
        double desviacionEstandar = Math.sqrt(varianza);
        double media = calcularMedia(datos);
        double coeficienteVariacion = (media == 0) ? 0 : (desviacionEstandar / media) * 100;

        StringBuilder resultado = new StringBuilder();
        resultado.append("Rango: ").append(String.format("%.2f", rango)).append("\n");
        resultado.append("Varianza: ").append(String.format("%.2f", varianza)).append("\n");
        resultado.append("Desviación estándar: ").append(String.format("%.2f", desviacionEstandar)).append("\n");
        resultado.append("Coeficiente de variación: ").append(String.format("%.2f", coeficienteVariacion)).append(" %");

        JTextArea textArea = new JTextArea(resultado.toString());
        textArea.setBackground(new Color(128, 255, 255));
        textArea.setEditable(false);
        getContentPane().add(new JScrollPane(textArea));
    }

    private double calcularRango(double[] datos) {
        double min = Arrays.stream(datos).min().orElse(0);
        double max = Arrays.stream(datos).max().orElse(0);
        return max - min;
    }

    private double calcularMedia(double[] datos) {
        double suma = 0;
        for (double d : datos) suma += d;
        return suma / datos.length;
    }

    private double calcularVarianza(double[] datos) {
        double media = calcularMedia(datos);
        double suma = 0;
        for (double d : datos) {
            suma += Math.pow(d - media, 2);
        }
        return suma / datos.length;
    }
}
