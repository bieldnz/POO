package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAOImplementation implements ProfessorDAO {
    private static final String DB_URI = 
        "jdbc:mariadb://localhost:3306/escola_poo?allowPublicKeyRetrieval=true&useSSL=false&createDatabaseIfNotExist=true";
    private static final String DB_USER = "root";
    private static final String DB_PASS = ""; 

    private Connection con;

    public ProfessorDAOImplementation() { 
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
            String sql = "CREATE TABLE IF NOT EXISTS professor (" +
                         "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                         "nome VARCHAR(255) NOT NULL, " +
                         "documento VARCHAR(255) NOT NULL UNIQUE" +
                         ")";
            Statement stmt = con.createStatement();
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void cadastrar(Professor p) {
        try { 
            String sql = "INSERT INTO professor (nome, documento) VALUES (?, ?)";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, p.getNome());
            stm.setString(2, p.getDocumento());
            stm.executeUpdate();
        } catch (SQLException e) { 
            e.printStackTrace();
        }
    }

    @Override
    public void apagar(Professor p) {
        try { 
            String sql = "DELETE FROM professor WHERE id = ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setLong(1, p.getId());
            stm.executeUpdate();
        } catch (SQLException e) { 
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar(long id, Professor p) {
        try { 
            String sql = "UPDATE professor SET nome=?, documento=? WHERE id = ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, p.getNome());
            stm.setString(2, p.getDocumento());
            stm.setLong(3, id);
            stm.executeUpdate();
        } catch (SQLException e) { 
            e.printStackTrace();
        }
    }

    @Override
    public List<Professor> pesquisarPorNome(String nome) {
        List<Professor> lista = new ArrayList<>();
        try { 
            String sql = "SELECT * FROM professor WHERE nome LIKE ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, "%" + nome + "%");
            ResultSet rs = stm.executeQuery();
            while (rs.next()) { 
                long id = rs.getLong("id");
                String nomeProf = rs.getString("nome");
                String doc = rs.getString("documento");
                
                Professor p = new Professor();
                p.setId(id);
                p.setNome(nomeProf);
                p.setDocumento(doc);

                lista.add(p); 
            }
        } catch (SQLException e) { 
            e.printStackTrace();
        }
        return lista;
    }
}
