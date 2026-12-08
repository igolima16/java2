import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class CadastroAluno extends JFrame {
    private JTextField txtNome;
    private JTextField txtIdade;
    private JTextField txtPeso;
    private JTextField txtAltura;
    private JTextField txtObjetivo;

    private JButton btnIncluir;
    private JButton btnLimpar;
    private JButton btnApresentaDados;
    private JButton btnSair;

    public CadastroAluno() {
        super("Cadastro de Aluno - Academia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(460, 290);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        txtNome = new JTextField();
        txtIdade = new JTextField();
        txtPeso = new JTextField();
        txtAltura = new JTextField();
        txtObjetivo = new JTextField();

        painelCampos.add(new JLabel("Nome:"));
        painelCampos.add(txtNome);
        painelCampos.add(new JLabel("Idade:"));
        painelCampos.add(txtIdade);
        painelCampos.add(new JLabel("Peso (kg):"));
        painelCampos.add(txtPeso);
        painelCampos.add(new JLabel("Altura (m):"));
        painelCampos.add(txtAltura);
        painelCampos.add(new JLabel("Objetivo:"));
        painelCampos.add(txtObjetivo);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnIncluir = new JButton("Incluir");
        btnLimpar = new JButton("Limpar");
        btnApresentaDados = new JButton("Apresenta Dados");
        btnSair = new JButton("Sair");

        painelBotoes.add(btnIncluir);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnApresentaDados);
        painelBotoes.add(btnSair);

        setLayout(new BorderLayout());
        add(painelCampos, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnIncluir.addActionListener(e -> incluirAluno());
        btnLimpar.addActionListener(e -> limparCampos());
        btnApresentaDados.addActionListener(e -> apresentarDadosJson());
        btnSair.addActionListener(e -> System.exit(0));
    }

    private Aluno lerDadosDaTela() {
        String nome = txtNome.getText();
        int idade = Integer.parseInt(txtIdade.getText().trim());
        float peso = Float.parseFloat(txtPeso.getText().trim().replace(",", "."));
        float altura = Float.parseFloat(txtAltura.getText().trim().replace(",", "."));
        String objetivo = txtObjetivo.getText();
        return new Aluno(nome, idade, peso, altura, objetivo);
    }

    private void incluirAluno() {
        try {
            Aluno aluno = lerDadosDaTela();
            BancoDados.incluir(aluno);
            JOptionPane.showMessageDialog(
                    this,
                    "Aluno incluído no banco de dados com sucesso!",
                    "Inclusão",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe valores numéricos válidos para Idade, Peso e Altura.",
                    "Erro de conversão",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao salvar no banco de dados: " + ex.getMessage(),
                    "Erro no Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtIdade.setText("");
        txtPeso.setText("");
        txtAltura.setText("");
        txtObjetivo.setText("");
        txtNome.requestFocus();
    }

    private void apresentarDadosJson() {
        try {
            Aluno aluno = lerDadosDaTela();
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            String json = gson.toJson(aluno);
            JOptionPane.showMessageDialog(
                    this,
                    json,
                    "Dados do Aluno (JSON)",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe valores numéricos válidos para Idade, Peso e Altura.",
                    "Erro de conversão",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        try {
            BancoDados.inicializar();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    null,
                    "Erro ao inicializar o banco de dados: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        SwingUtilities.invokeLater(() -> {
            CadastroAluno tela = new CadastroAluno();
            tela.setVisible(true);
        });
    }
}
