import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class BancoDados {
    private static final String URL = "jdbc:sqlite:academia.db";

    public static void inicializar() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS alunos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT,"
                + "idade INTEGER,"
                + "peso REAL,"
                + "altura REAL,"
                + "objetivo TEXT"
                + ")";

        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public static void incluir(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO alunos (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, aluno.getNome());
            pstmt.setInt(2, aluno.getIdade());
            pstmt.setFloat(3, aluno.getPeso());
            pstmt.setFloat(4, aluno.getAltura());
            pstmt.setString(5, aluno.getObjetivo());
            pstmt.executeUpdate();
        }
    }
}
