package probabilidad;

import javax.swing.*;
import java.awt.*;

public class MedidasDeFormaApp extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public MedidasDeFormaApp(double[] datos) {
		setBackground(new Color(128, 255, 255));
        setTitle("Medidas de Forma");
        setSize(300, 200);
        setLocationRelativeTo(null);

        double asimetria = calcularAsimetria(datos);
        double curtosis = calcularCurtosis(datos) - 3; 

        JTextArea area = new JTextArea();
        area.setBackground(new Color(128, 255, 255));
        area.setEditable(false);
        area.setText("Coef. de Asimetría: " + String.format("%.2f", asimetria) +
                     "\nExceso de Curtosis: " + String.format("%.2f", curtosis));

        getContentPane().add(new JScrollPane(area));
    }

    private double calcularMedia(double[] datos) {
        double suma = 0;
        for (double d : datos) suma += d;
        return suma / datos.length;
    }

    private double calcularDesviacion(double[] datos) {
        double media = calcularMedia(datos);
        double suma = 0;
        for (double d : datos) {
            suma += Math.pow(d - media, 2);
        }
        return Math.sqrt(suma / datos.length);
    }

    private double calcularAsimetria(double[] datos) {
        double media = calcularMedia(datos);
        double desviacion = calcularDesviacion(datos);
        double suma = 0;
        for (double d : datos) {
            suma += Math.pow((d - media) / desviacion, 3);
        }
        return suma / datos.length;
    }

    private double calcularCurtosis(double[] datos) {
        double media = calcularMedia(datos);
        double desviacion = calcularDesviacion(datos);
        double suma = 0;
        for (double d : datos) {
            suma += Math.pow((d - media) / desviacion, 4);
        }
        return suma / datos.length;
    }
}

