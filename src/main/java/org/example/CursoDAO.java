package org.example;

import java.util.List;

public interface CursoDAO {
    void cadastrar(Curso c);
    void atualizar(long id, Curso c);
    void apagar(Curso c);
    List<Curso> pesquisarPorNome(String nome);
}
