package probabilidad;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class MedidasTendenciaApp extends JFrame {
    public MedidasTendenciaApp(double[] datos) {
        setTitle("Medidas de Tendencia Central");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        double media = calcularMedia(datos);
        double mediana = calcularMediana(datos);
        List<Double> modas = calcularModa(datos);

        StringBuilder resultado = new StringBuilder();
        resultado.append("Media: ").append(String.format("%.2f", media)).append("\n");
        resultado.append("Mediana: ").append(String.format("%.2f", mediana)).append("\n");

        if (modas.size() == datos.length) {
            resultado.append("Moda: No hay moda");
        } else {
            resultado.append("Moda: ").append(modas.toString());
        }

        JTextArea textArea = new JTextArea(resultado.toString());
        textArea.setBackground(new Color(128, 255, 255));
        textArea.setEditable(false);
        getContentPane().add(new JScrollPane(textArea));
    }

    private double calcularMedia(double[] datos) {
        double suma = 0;
        for (double d : datos) suma += d;
        return suma / datos.length;
    }

    private double calcularMediana(double[] datos) {
        double[] copia = Arrays.copyOf(datos, datos.length);
        Arrays.sort(copia);
        int n = copia.length;
        return (n % 2 == 0) ? (copia[n / 2 - 1] + copia[n / 2]) / 2 : copia[n / 2];
    }

    private List<Double> calcularModa(double[] datos) {
        Map<Double, Integer> frecuencias = new HashMap<>();
        for (double d : datos) {
            frecuencias.put(d, frecuencias.getOrDefault(d, 0) + 1);
        }

        int maxFrecuencia = Collections.max(frecuencias.values());
        List<Double> modas = new ArrayList<>();

        for (Map.Entry<Double, Integer> entry : frecuencias.entrySet()) {
            if (entry.getValue() == maxFrecuencia) {
                modas.add(entry.getKey());
            }
        }

        return modas;
    }
}

