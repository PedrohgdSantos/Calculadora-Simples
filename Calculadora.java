import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculadora extends JFrame implements ActionListener {

    private JTextField visor;
    private double valorAnterior = 0;
    private String operacao = "";
    private boolean novoNumero = true;

    public Calculadora() {
        setTitle("Calculadora");
        setSize(320, 440);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        visor = new JTextField("0");
        visor.setEditable(false);
        visor.setHorizontalAlignment(JTextField.RIGHT);
        visor.setFont(new Font("Arial", Font.BOLD, 36));
        visor.setPreferredSize(new Dimension(320, 80));
        add(visor, BorderLayout.NORTH);

        JPanel painel = new JPanel(new GridLayout(5, 4, 5, 5));

        String[] botoes = {
            "C", "±", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "=", ""
        };

        for (String texto : botoes) {
            if (texto.isEmpty()) {
                painel.add(new JLabel());
                continue;
            }
            JButton botao = new JButton(texto);
            botao.setFont(new Font("Arial", Font.BOLD, 20));
            botao.setFocusPainted(false);
            botao.addActionListener(this);
            painel.add(botao);
        }

        add(painel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        if (comando.matches("[0-9]")) {
            if (novoNumero) {
                visor.setText(comando);
                novoNumero = false;
            } else {
                visor.setText(visor.getText() + comando);
            }
        } else if (comando.equals(".")) {
            if (novoNumero) {
                visor.setText("0.");
                novoNumero = false;
            } else if (!visor.getText().contains(".")) {
                visor.setText(visor.getText() + ".");
            }
        } else if (comando.equals("C")) {
            visor.setText("0");
            valorAnterior = 0;
            operacao = "";
            novoNumero = true;
        } else if (comando.equals("±")) {
            double valor = Double.parseDouble(visor.getText());
            visor.setText(formatar(valor * -1));
        } else if (comando.equals("%")) {
            double valor = Double.parseDouble(visor.getText());
            visor.setText(formatar(valor / 100));
        } else if (comando.matches("[+\\-×÷]")) {
            if (!operacao.isEmpty() && !novoNumero) {
                calcular();
            }
            valorAnterior = Double.parseDouble(visor.getText());
            operacao = comando;
            novoNumero = true;
        } else if (comando.equals("=")) {
            calcular();
            operacao = "";
        }
    }

    private void calcular() {
        if (operacao.isEmpty()) return;

        double valorAtual = Double.parseDouble(visor.getText());
        double resultado = 0;

        switch (operacao) {
            case "+": resultado = valorAnterior + valorAtual; break;
            case "-": resultado = valorAnterior - valorAtual; break;
            case "×": resultado = valorAnterior * valorAtual; break;
            case "÷":
                if (valorAtual == 0) {
                    visor.setText("Erro");
                    operacao = "";
                    novoNumero = true;
                    return;
                }
                resultado = valorAnterior / valorAtual;
                break;
        }

        visor.setText(formatar(resultado));
        valorAnterior = resultado;
        novoNumero = true;
    }

    private String formatar(double valor) {
        if (valor == (long) valor) {
            return String.format("%d", (long) valor);
        }
        return String.valueOf(valor);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculadora::new);
    }
}