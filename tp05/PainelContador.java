import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

public class PainelContador extends JPanel implements Runnable {

    DefaultListModel<String> modelo = new DefaultListModel<>();
    JList<String> lista = new JList<>(modelo);
    JScrollPane scroll = new JScrollPane(lista);
    JLabel lblFinal = new JLabel("Final");

    int maximo;
    Thread thread;

    public PainelContador() {
        setLayout(null);

        scroll.setBounds(0, 0, 120, 170);
        add(scroll);

        lblFinal.setBounds(0, 180, 100, 20);
        lblFinal.setVisible(false);
        add(lblFinal);
    }

    public void iniciar(int max, int prioridade) {
        limpar();
        maximo = max;
        thread = new Thread(this);
        thread.setPriority(prioridade);
        thread.start();
    }

    public void limpar() {
        if (thread != null && thread.isAlive()) {
            thread.interrupt();
        }
        modelo.clear();
        lblFinal.setVisible(false);
    }

    public void run() {
        for (int i = 0; i < maximo; i++) {
            if (Thread.currentThread().isInterrupted()) {
                return;
            }
            final String numero = String.valueOf(i);
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    modelo.addElement(numero);
                    lista.ensureIndexIsVisible(modelo.getSize() - 1);
                }
            });
            try {
                Thread.sleep(2);
            } catch (InterruptedException e) {
                return;
            }
        }
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                lblFinal.setVisible(true);
            }
        });
    }
}
