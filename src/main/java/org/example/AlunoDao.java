package org.example;

import java.util.List;

public interface AlunoDao {
    void cadastrar(Aluno a);
    void atualizar(long id, Aluno a);
    void apagar(Aluno a);
    List<Aluno> pesquisarPorNome(String nome);
}
