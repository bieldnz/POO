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
            String sql = "CREATE TABLE IF NOT EXISTS disciplina (" +
                         "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                         "nome VARCHAR(255) NOT NULL, " +
                         "carga_horaria INT NOT NULL, " +
                         "curso_id BIGINT" +
                         ")";
            Statement stmt = con.createStatement();
            stmt.execute(sql);
            System.out.println("Tabela disciplina verificada/criada com sucesso.");
        } catch (SQLException e) {
            System.out.println("Erro ao criar a tabela disciplina");
            e.printStackTrace();
        }
    }

    @Override
    public void cadastrar(Disciplina d) {
        try { 
            String sql = "INSERT INTO disciplina (nome, carga_horaria, curso_id) VALUES (?, ?, ?)";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, d.getNome());
            stm.setInt(2, d.getCargaHoraria());
            if (d.getCursoId() > 0) {
                stm.setLong(3, d.getCursoId());
            } else {
                stm.setNull(3, java.sql.Types.BIGINT);
            }
            stm.executeUpdate();
            System.out.println("Disciplina inserida com sucesso");
        } catch (SQLException e) { 
            System.out.println("Erro ao inserir disciplina no banco de dados");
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
            System.out.println("Disciplina apagada com sucesso");
        } catch (SQLException e) { 
            System.out.println("Erro ao apagar disciplina no banco de dados");
            e.printStackTrace();
        }
    }

    @Override
    public void atualizar(long id, Disciplina d) {
        try { 
            String sql = "UPDATE disciplina SET nome=?, carga_horaria=?, curso_id=? WHERE id = ?";

            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, d.getNome());
            stm.setInt(2, d.getCargaHoraria());
            if (d.getCursoId() > 0) {
                stm.setLong(3, d.getCursoId());
            } else {
                stm.setNull(3, java.sql.Types.BIGINT);
            }
            stm.setLong(4, id);
            stm.executeUpdate();
            System.out.println("Disciplina atualizada com sucesso");
        } catch (SQLException e) { 
            System.out.println("Erro ao atualizar disciplina no banco de dados");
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
            System.out.println("Disciplinas selecionadas com sucesso");
            while (rs.next()) { 
                long id = rs.getLong("id");
                String nomeDisciplina = rs.getString("nome");
                int cargaHoraria = rs.getInt("carga_horaria");
                long cursoId = rs.getLong("curso_id");
                
                Disciplina d = new Disciplina();
                d.setId(id);
                d.setNome(nomeDisciplina);
                d.setCargaHoraria(cargaHoraria);
                d.setCursoId(cursoId);

                lista.add(d); 
            }
        } catch (SQLException e) { 
            System.out.println("Erro ao pesquisar disciplinas no banco de dados");
            e.printStackTrace();
        }
        return lista;
    }
}
