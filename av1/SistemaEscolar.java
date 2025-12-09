import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SistemaEscolar extends JFrame {
    private JTextField[] camposNotas = new JTextField[8];
    private JTextArea resultadoArea;
    private JButton calcularBtn;

    public SistemaEscolar() {
        super("Sistema Escolar - Cálculo de Médias");
        setLayout(new BorderLayout());

        // Painel de entrada
        JPanel painelNotas = new JPanel(new GridLayout(4, 2, 10, 10));
        for (int i = 0; i < 8; i++) {
            camposNotas[i] = new JTextField();
            painelNotas.add(new JLabel("Nota " + (i + 1) + ":"));
            painelNotas.add(camposNotas[i]);
        }

        // Botão calcular
        calcularBtn = new JButton("Calcular Médias");
        calcularBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcularMedias();
            }
        });

        // Área de resultados
        resultadoArea = new JTextArea(8, 40);
        resultadoArea.setEditable(false);

        add(painelNotas, BorderLayout.NORTH);
        add(calcularBtn, BorderLayout.CENTER);
        add(new JScrollPane(resultadoArea), BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null); // Centraliza a janela
        setVisible(true);
    }

    private void calcularMedias() {
        try {
            double[] notas = new double[8];
            for (int i = 0; i < 8; i++) {
                notas[i] = Double.parseDouble(camposNotas[i].getText());
            }

            double b1 = (notas[0] + notas[1]) / 2;
            double b2 = (notas[2] + notas[3]) / 2;
            double b3 = (notas[4] + notas[5]) / 2;
            double b4 = (notas[6] + notas[7]) / 2;

            double s1 = (b1 + b2) / 2;
            double s2 = (b3 + b4) / 2;
            double mediaFinal = (s1 + s2) / 2;

            StringBuilder resultado = new StringBuilder();
            resultado.append("📊 Resultados:\n");
            resultado.append(String.format("Média 1º Bimestre: %.2f\n", b1));
            resultado.append(String.format("Média 2º Bimestre: %.2f\n", b2));
            resultado.append(String.format("Média 3º Bimestre: %.2f\n", b3));
            resultado.append(String.format("Média 4º Bimestre: %.2f\n", b4));
            resultado.append(String.format("Média 1º Semestre: %.2f\n", s1));
            resultado.append(String.format("Média 2º Semestre: %.2f\n", s2));
            resultado.append(String.format("Média Final Anual: %.2f\n", mediaFinal));

            resultadoArea.setText(resultado.toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, insira apenas números válidos nas notas.", "Erro de entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new SistemaEscolar();
    }
}
