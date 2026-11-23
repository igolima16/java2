import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class TrabalhoPratico5 extends JFrame implements ActionListener {

    JLabel lblMaximo = new JLabel("Máximo:");
    JLabel lblPrioridade1 = new JLabel("Prioridade 1:");
    JLabel lblPrioridade2 = new JLabel("Prioridade 2:");

    JTextField txtMaximo = new JTextField();
    JTextField txtPrioridade1 = new JTextField();
    JTextField txtPrioridade2 = new JTextField();

    JButton btnIniciar = new JButton("Iniciar");
    JButton btnLimpar = new JButton("Limpar");

    PainelContador painel1 = new PainelContador();
    PainelContador painel2 = new PainelContador();

    public TrabalhoPratico5() {
        setTitle("Trabalho Prático 5");
        setSize(560, 480);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        lblMaximo.setBounds(40, 20, 100, 25);
        txtMaximo.setBounds(140, 20, 150, 25);

        lblPrioridade1.setBounds(40, 55, 100, 25);
        txtPrioridade1.setBounds(140, 55, 150, 25);

        lblPrioridade2.setBounds(40, 90, 100, 25);
        txtPrioridade2.setBounds(140, 90, 150, 25);

        btnIniciar.setBounds(235, 130, 90, 28);

        painel1.setBounds(115, 175, 120, 210);
        painel2.setBounds(325, 175, 120, 210);

        btnLimpar.setBounds(235, 400, 90, 28);

        add(lblMaximo);
        add(txtMaximo);
        add(lblPrioridade1);
        add(txtPrioridade1);
        add(lblPrioridade2);
        add(txtPrioridade2);
        add(btnIniciar);
        add(painel1);
        add(painel2);
        add(btnLimpar);

        btnIniciar.addActionListener(this);
        btnLimpar.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnIniciar) {
            try {
                int max = Integer.parseInt(txtMaximo.getText());
                int p1 = Integer.parseInt(txtPrioridade1.getText());
                int p2 = Integer.parseInt(txtPrioridade2.getText());

                if (max <= 0) {
                    JOptionPane.showMessageDialog(this, "O valor máximo deve ser maior que 0.");
                    return;
                }

                if (p1 < 1 || p1 > 10 || p2 < 1 || p2 > 10) {
                    JOptionPane.showMessageDialog(this, "As prioridades devem ser entre 1 e 10.");
                    return;
                }

                painel1.iniciar(max, p1);
                painel2.iniciar(max, p2);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Digite apenas números inteiros.");
            }
        } else if (e.getSource() == btnLimpar) {
            painel1.limpar();
            painel2.limpar();
            txtMaximo.setText("");
            txtPrioridade1.setText("");
            txtPrioridade2.setText("");
        }
    }

    public static void main(String[] args) {
        TrabalhoPratico5 tela = new TrabalhoPratico5();
        tela.setVisible(true);
    }
}
