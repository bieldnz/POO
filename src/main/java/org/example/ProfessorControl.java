package org.example;

import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ProfessorControl {

    private ObservableList<Professor> lista = FXCollections.observableArrayList();

    private LongProperty id = new SimpleLongProperty(0);
    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty documento = new SimpleStringProperty("");

    private ProfessorDAO dao = new ProfessorDAOImplementation();

    public ProfessorControl() {
        carregar();
    }

    public void fromEntity(Professor p) {
        if (p != null) {
            id.set(p.getId());
            nome.set(p.getNome());
            documento.set(p.getDocumento());
        }
    }

    public Professor toEntity() {
        Professor p = new Professor();
        p.setId(id.get());
        p.setNome(nome.get());
        p.setDocumento(documento.get());
        return p;
    }

    public void limparCampos() {
        id.set(0);
        nome.set("");
        documento.set("");
    }

    public void salvar() {
        Professor p = toEntity();
        if (id.get() > 0) {
            dao.atualizar(id.get(), p);
        } else {
            dao.cadastrar(p);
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
        Professor p = lista.get(indice);
        dao.apagar(p);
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

    public StringProperty documentoProperty() {
        return documento;
    }

    public ObservableList<Professor> getLista() {
        return lista;
    }
}
