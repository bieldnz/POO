package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CursoDAOImplementation implements CursoDAO {
    private static final String DB_URI = 
        "jdbc:mariadb://localhost:3306/escola_poo?allowPublicKeyRetrieval=true&useSSL=false&createDatabaseIfNotExist=true";
    private static final String DB_USER = "root";
    private static final String DB_PASS = ""; 

    private Connection con;

    public CursoDAOImplementation() { 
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
            String sql = "CREATE TABLE IF NOT EXISTS curso (" +
                         "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                         "nome VARCHAR(255) NOT NULL, " +
                         "periodo VARCHAR(255) NOT NULL" +
                         ")";
            Statement stmt = con.createStatement();
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void cadastrar(Curso c) {
        try { 
            String sql = "INSERT INTO curso (nome, periodo) VALUES (?, ?)";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, c.getNome());
            stm.setString(2, c.getPeriodo());
            stm.executeUpdate();
        } catch (SQLException e) { 
            e.printStackTrace();
        }
    }

    @Override
    public void apagar(Curso c) {
        try { 
            String sql = "DELETE FROM curso WHERE id = ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setLong(1, c.getId());
            stm.executeUpdate();
        } catch (SQLException e) { 
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar(long id, Curso c) {
        try { 
            String sql = "UPDATE curso SET nome=?, periodo=? WHERE id = ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, c.getNome());
            stm.setString(2, c.getPeriodo());
            stm.setLong(3, id);
            stm.executeUpdate();
        } catch (SQLException e) { 
            e.printStackTrace();
        }
    }

    @Override
    public List<Curso> pesquisarPorNome(String nome) {
        List<Curso> lista = new ArrayList<>();
        try { 
            String sql = "SELECT * FROM curso WHERE nome LIKE ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, "%" + nome + "%");
            ResultSet rs = stm.executeQuery();
            while (rs.next()) { 
                long id = rs.getLong("id");
                String nomeCurso = rs.getString("nome");
                String periodo = rs.getString("periodo");
                Curso c = new Curso();
                c.setId(id);
                c.setNome(nomeCurso);
                c.setPeriodo(periodo);

                lista.add(c); 
            }
        } catch (SQLException e) { 
            e.printStackTrace();
        }
        return lista;
    }
}
