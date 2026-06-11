package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AlunoDaoImplementation implements AlunoDao {
    private static final String DB_URI = "jdbc:mariadb://localhost:3306/escola_poo?allowPublicKeyRetrieval=true&useSSL=false&createDatabaseIfNotExist=true";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";

    private Connection con;

    public AlunoDaoImplementation() {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            con = DriverManager.getConnection(DB_URI, DB_USER, DB_PASS);
            criarTabela();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void criarTabela() {
        try {
            // Garante que a tabela curso existe primeiro, pois aluno depende dela
            String sqlCurso = "CREATE TABLE IF NOT EXISTS curso (" +
                    "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                    "nome VARCHAR(255) NOT NULL, " +
                    "periodo VARCHAR(255) NOT NULL" +
                    ")";
            Statement stmtCurso = con.createStatement();
            stmtCurso.execute(sqlCurso);

            String sql = "CREATE TABLE IF NOT EXISTS aluno (" +
                    "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                    "nome VARCHAR(255) NOT NULL, " +
                    "matricula VARCHAR(255) NOT NULL UNIQUE, " +
                    "curso_id BIGINT NOT NULL, " +
                    "CONSTRAINT fk_aluno_curso FOREIGN KEY (curso_id) REFERENCES curso(id)" +
                    ")";
            Statement stmt = con.createStatement();
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void cadastrar(Aluno a) {
        try {
            String sql = "INSERT INTO aluno (nome, matricula, curso_id) VALUES (?, ?, ?)";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, a.getNome());
            stm.setString(2, a.getMatricula());
            stm.setLong(3, a.getCursoId());
            stm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void apagar(Aluno a) {
        try {
            String sql = "DELETE FROM aluno WHERE id = ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setLong(1, a.getId());
            stm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar(long id, Aluno a) {
        try {
            String sql = "UPDATE aluno SET nome=?, matricula=?, curso_id=? WHERE id = ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, a.getNome());
            stm.setString(2, a.getMatricula());
            stm.setLong(3, a.getCursoId());
            stm.setLong(4, id);
            stm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Aluno> pesquisarPorNome(String nome) {
        List<Aluno> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM aluno WHERE nome LIKE ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, "%" + nome + "%");
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                long id = rs.getLong("id");
                String nomeAluno = rs.getString("nome");
                String matricula = rs.getString("matricula");
                long cursoId = rs.getLong("curso_id");

                Aluno a = new Aluno();
                a.setId(id);
                a.setNome(nomeAluno);
                a.setMatricula(matricula);
                a.setCursoId(cursoId);

                lista.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
