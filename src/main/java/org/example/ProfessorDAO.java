package org.example;

import java.util.List;

public interface ProfessorDAO {
    void cadastrar(Professor p);
    void atualizar(long id, Professor p);
    void apagar(Professor p);
    List<Professor> pesquisarPorNome(String nome);
}
