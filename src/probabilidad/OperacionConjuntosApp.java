package probabilidad;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.stream.Collectors;

public class OperacionConjuntosApp extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField campoA, campoB;
    private JTextArea resultado;

    public OperacionConjuntosApp() {
        setTitle("Operaciones entre Conjuntos");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());

        
        JPanel panelEntrada = new JPanel(new GridLayout(3, 2, 5, 5));
        panelEntrada.setBackground(new Color(128, 255, 128));
        panelEntrada.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelEntrada.add(new JLabel("Conjunto A (separado por comas):"));
        campoA = new JTextField();
        panelEntrada.add(campoA);

        panelEntrada.add(new JLabel("Conjunto B (separado por comas):"));
        campoB = new JTextField();
        panelEntrada.add(campoB);

        JButton calcularBtn = new JButton("Calcular operaciones");
        calcularBtn.setBackground(new Color(249, 68, 253));
        panelEntrada.add(calcularBtn);

        getContentPane().add(panelEntrada, BorderLayout.NORTH);

        
        resultado = new JTextArea();
        resultado.setBackground(new Color(128, 255, 255));
        resultado.setEditable(false);
        resultado.setFont(new Font("Monospaced", Font.PLAIN, 13));
        getContentPane().add(new JScrollPane(resultado), BorderLayout.CENTER);

        calcularBtn.addActionListener((ActionEvent e) -> calcularOperaciones());
    }

    private void calcularOperaciones() {
        try {
            Set<String> conjuntoA = new HashSet<>(Arrays.asList(campoA.getText().trim().split("\\s*,\\s*")));
            Set<String> conjuntoB = new HashSet<>(Arrays.asList(campoB.getText().trim().split("\\s*,\\s*")));

            Set<String> union = new HashSet<>(conjuntoA);
            union.addAll(conjuntoB);

            Set<String> interseccion = new HashSet<>(conjuntoA);
            interseccion.retainAll(conjuntoB);

            Set<String> restaAB = new HashSet<>(conjuntoA);
            restaAB.removeAll(conjuntoB);

            Set<String> restaBA = new HashSet<>(conjuntoB);
            restaBA.removeAll(conjuntoA);

            // Para complementos, tomamos el universo como A ∪ B
            Set<String> universo = new HashSet<>(union);

            Set<String> complementoA = new HashSet<>(universo);
            complementoA.removeAll(conjuntoA);

            Set<String> complementoB = new HashSet<>(universo);
            complementoB.removeAll(conjuntoB);

            StringBuilder sb = new StringBuilder();
            sb.append("Conjunto A: ").append(conjuntoA).append("\n");
            sb.append("Conjunto B: ").append(conjuntoB).append("\n\n");

            sb.append("Unión (A ∪ B): ").append(union).append("\n");
            sb.append("Intersección (A ∩ B): ").append(interseccion).append("\n");
            sb.append("Resta (A - B): ").append(restaAB).append("\n");
            sb.append("Resta (B - A): ").append(restaBA).append("\n");
            sb.append("Complemento de A (U - A): ").append(complementoA).append("\n");
            sb.append("Complemento de B (U - B): ").append(complementoB).append("\n");

            resultado.setText(sb.toString());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en el formato de entrada. Use comas para separar los elementos.");
        }
    }
}
