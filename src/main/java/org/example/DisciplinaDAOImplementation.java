package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DisciplinaDAOImplementation implements DisciplinaDAO {
    private static final String DB_URI = 
        "jdbc:mariadb://localhost:3306/escola_poo?allowPublicKeyRetrieval=true&useSSL=false&createDatabaseIfNotExist=true";
    private static final String DB_USER = "root";
    private static final String DB_PASS = ""; 

    private Connection con;

    public DisciplinaDAOImplementation() { 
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
            String sql = "CREATE TABLE IF NOT EXISTS disciplina (" +
                         "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                         "nome VARCHAR(255) NOT NULL, " +
                         "carga_horaria INT NOT NULL" +
                         ")";
            Statement stmt = con.createStatement();
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void cadastrar(Disciplina d) {
        try { 
            String sql = "INSERT INTO disciplina (nome, carga_horaria) VALUES (?, ?)";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, d.getNome());
            stm.setInt(2, d.getCargaHoraria());
            stm.executeUpdate();
        } catch (SQLException e) { 
            e.printStackTrace();
        }
    }

    @Override
    public void apagar(Disciplina d) {
        try { 
            String sql = "DELETE FROM disciplina WHERE id = ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setLong(1, d.getId());
            stm.executeUpdate();
        } catch (SQLException e) { 
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar(long id, Disciplina d) {
        try { 
            String sql = "UPDATE disciplina SET nome=?, carga_horaria=? WHERE id = ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, d.getNome());
            stm.setInt(2, d.getCargaHoraria());
            stm.setLong(3, id);
            stm.executeUpdate();
        } catch (SQLException e) { 
            e.printStackTrace();
        }
    }

    @Override
    public List<Disciplina> pesquisarPorNome(String nome) {
        List<Disciplina> lista = new ArrayList<>();
        try { 
            String sql = "SELECT * FROM disciplina WHERE nome LIKE ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, "%" + nome + "%");
            ResultSet rs = stm.executeQuery();
            while (rs.next()) { 
                long id = rs.getLong("id");
                String nomeDisciplina = rs.getString("nome");
                int cargaHoraria = rs.getInt("carga_horaria");
                
                Disciplina d = new Disciplina();
                d.setId(id);
                d.setNome(nomeDisciplina);
                d.setCargaHoraria(cargaHoraria);

                lista.add(d); 
            }
        } catch (SQLException e) { 
            e.printStackTrace();
        }
        return lista;
    }
}
