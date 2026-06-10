package org.example;

import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CursoControl {

    private ObservableList<Curso> lista = FXCollections.observableArrayList();

    private LongProperty id = new SimpleLongProperty(0);
    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty periodo = new SimpleStringProperty("");

    private CursoDAO dao = new CursoDAOImplementation();

    public CursoControl() {
        carregar();
    }

    public void fromEntity(Curso c) {
        if (c != null) {
            id.set(c.getId());
            nome.set(c.getNome());
            periodo.set(c.getPeriodo());
        }
    }

    public Curso toEntity() {
        Curso c = new Curso();
        c.setId(id.get());
        c.setNome(nome.get());
        c.setPeriodo(periodo.get());
        return c;
    }

    public void limparCampos() {
        id.set(0);
        nome.set("");
        periodo.set("");
    }

    public void salvar() {
        Curso c = toEntity();
        System.out.println("ID do Curso ==> " + c.getId());
        if (id.get() > 0) {
            dao.atualizar(id.get(), c);
        } else {
            dao.cadastrar(c);
        }
        limparCampos();
        carregar();
    }

    public void carregar() {
        lista.clear();
        lista.addAll(
            dao.pesquisarPorNome("")
        );
    }

    public void apagar(int indice) {
        Curso c = lista.get(indice);
        dao.apagar(c);
        carregar();
    }

    public void pesquisar() {
        lista.clear();
        lista.addAll(
            dao.pesquisarPorNome(getNome())
        );
    }

    public String getNome() {
        return nome.get();
    }

    public StringProperty nomeProperty() {
        return nome;
    }

    public StringProperty periodoProperty() {
        return periodo;
    }

    public ObservableList<Curso> getLista() {
        return lista;
    }

}
