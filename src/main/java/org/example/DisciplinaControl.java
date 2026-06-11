package org.example;

import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DisciplinaControl {

    private ObservableList<Disciplina> lista = FXCollections.observableArrayList();

    private LongProperty id = new SimpleLongProperty(0);
    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty cargaHoraria = new SimpleStringProperty("");

    private DisciplinaDAO dao = new DisciplinaDAOImplementation();

    public DisciplinaControl() {
        carregar();
    }

    public void fromEntity(Disciplina d) {
        if (d != null) {
            id.set(d.getId());
            nome.set(d.getNome());
            cargaHoraria.set(String.valueOf(d.getCargaHoraria()));
        }
    }

    public Disciplina toEntity() {
        Disciplina d = new Disciplina();
        d.setId(id.get());
        d.setNome(nome.get());
        
        int ch = 0;
        try {
            ch = Integer.parseInt(cargaHoraria.get());
        } catch (NumberFormatException e) {
            // Se for inválido, mantém 0
        }
        d.setCargaHoraria(ch);
        
        return d;
    }

    public void limparCampos() {
        id.set(0);
        nome.set("");
        cargaHoraria.set("");
    }

    public void salvar() {
        Disciplina d = toEntity();
        if (id.get() > 0) {
            dao.atualizar(id.get(), d);
        } else {
            dao.cadastrar(d);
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
        Disciplina d = lista.get(indice);
        dao.apagar(d);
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

    public StringProperty cargaHorariaProperty() {
        return cargaHoraria;
    }

    public ObservableList<Disciplina> getLista() {
        return lista;
    }
}
