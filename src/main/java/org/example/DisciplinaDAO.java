package org.example;

import java.util.List;

public interface DisciplinaDAO {
    void cadastrar(Disciplina d);
    void atualizar(long id, Disciplina d);
    void apagar(Disciplina d);
    List<Disciplina> pesquisarPorNome(String nome);
}
