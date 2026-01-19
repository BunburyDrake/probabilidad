package probabilidad;

import javax.swing.*;
import java.awt.*;

public class RegresionLineaApp extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public RegresionLineaApp() {
		getContentPane().setBackground(new Color(128, 255, 255));
        setTitle("Regresión Lineal");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea();
        area.setBackground(new Color(128, 255, 255));
        area.setEditable(false);

        
        JScrollPane scrollPane = new JScrollPane(area);
        getContentPane().add(scrollPane);

      
        String entradaX = JOptionPane.showInputDialog("Ingrese los valores de X separados por comas:");
        String entradaY = JOptionPane.showInputDialog("Ingrese los valores de Y separados por comas:");

        try {
            double[] x = parseEntrada(entradaX);
            double[] y = parseEntrada(entradaY);

            if (x.length != y.length || x.length == 0) {
                area.setText("Los conjuntos de datos deben tener la misma cantidad de elementos y no estar vacíos.");
                return;
            }

            double sumaX = 0, sumaY = 0, sumaXY = 0, sumaX2 = 0;
            int n = x.length;

            for (int i = 0; i < n; i++) {
                sumaX += x[i];
                sumaY += y[i];
                sumaXY += x[i] * y[i];
                sumaX2 += x[i] * x[i];
            }

            double pendiente = (n * sumaXY - sumaX * sumaY) / (n * sumaX2 - sumaX * sumaX);
            double interseccion = (sumaY - pendiente * sumaX) / n;

            area.setText("Ecuación de la recta de regresión:\n");
            area.append("Y = " + String.format("%.2f", pendiente) + "X + " + String.format("%.2f", interseccion) + "\n");
        } catch (Exception e) {
            area.setText("Error al procesar los datos. Asegúrate de que estén separados por comas y sean numéricos.");
        }
    }

    private double[] parseEntrada(String entrada) {
        String[] partes = entrada.split(",");
        double[] valores = new double[partes.length];
        for (int i = 0; i < partes.length; i++) {
            valores[i] = Double.parseDouble(partes[i].trim());
        }
        return valores;
    }
}

