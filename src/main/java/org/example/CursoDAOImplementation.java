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
            System.out.println("Driver Carregado...");
            con = DriverManager.getConnection(DB_URI, DB_USER, DB_PASS);
            System.out.println("Conectado no banco de dados...");
            criarTabela();
        } catch (ClassNotFoundException e) { 
            System.out.println("Erro ao carregar o Driver");
            e.printStackTrace();
        } catch (SQLException e) { 
            System.out.println("Erro ao conectar no banco de dados");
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
            System.out.println("Tabela curso verificada/criada com sucesso.");
        } catch (SQLException e) {
            System.out.println("Erro ao criar a tabela curso");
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
            System.out.println("Curso inserido com sucesso");
        } catch (SQLException e) { 
            System.out.println("Erro ao inserir curso no banco de dados");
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
            System.out.println("Curso apagado com sucesso");
        } catch (SQLException e) { 
            System.out.println("Erro ao apagar curso no banco de dados");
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
            System.out.println("Curso atualizado com sucesso");
        } catch (SQLException e) { 
            System.out.println("Erro ao atualizar curso no banco de dados");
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
            System.out.println("Cursos selecionados com sucesso");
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
            System.out.println("Erro ao pesquisar cursos no banco de dados");
            e.printStackTrace();
        }
        return lista;
    }
}
