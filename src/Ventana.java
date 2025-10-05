import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTextArea txtCodigo;
    private JButton comprobarButton;
    private JPanel principal;
    private JLabel lblResultado;
    private JLabel lblParentesis;
    private JLabel lblLlaves;
    private JLabel lblCorchetes;

    Pila pila=new Pila();

    public Ventana() {
        comprobarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 1️⃣ Obtener el código del JTextArea
                String codigo = txtCodigo.getText();

                // 2️⃣ Verificar balanceo
                boolean balanceado = pila.estaBalanceado(codigo);
                lblResultado.setText(balanceado ? "Código balanceado" : "Código no balanceado");

                // 3️⃣ Contar aperturas de cada tipo
                int totalParentesis = pila.contarAperturas(codigo, '(');
                int totalLlaves = pila.contarAperturas(codigo, '{');
                int totalCorchetes = pila.contarAperturas(codigo, '[');

                // 4️⃣ Actualizar los labels
                lblParentesis.setText("Paréntesis de apertura: " + totalParentesis);
                lblLlaves.setText("Llaves de apertura: " + totalLlaves);
                lblCorchetes.setText("Corchetes de apertura: " + totalCorchetes);

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
