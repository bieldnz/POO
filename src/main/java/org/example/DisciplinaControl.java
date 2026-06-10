package org.example;

import javafx.beans.property.LongProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DisciplinaControl {

    private ObservableList<Disciplina> lista = FXCollections.observableArrayList();
    private ObservableList<Curso> listaCursos = FXCollections.observableArrayList();

    private LongProperty id = new SimpleLongProperty(0);
    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty cargaHoraria = new SimpleStringProperty("");
    private ObjectProperty<Curso> cursoSelecionado = new SimpleObjectProperty<>(null);

    private DisciplinaDAO dao = new DisciplinaDAOImplementation();
    private CursoDAO cursoDao = new CursoDAOImplementation();

    public DisciplinaControl() {
        carregar();
        carregarCursos();
    }

    public void carregarCursos() {
        listaCursos.clear();
        listaCursos.addAll(cursoDao.pesquisarPorNome(""));
    }

    public void fromEntity(Disciplina d) {
        if (d != null) {
            id.set(d.getId());
            nome.set(d.getNome());
            cargaHoraria.set(String.valueOf(d.getCargaHoraria()));
            
            // Buscar o curso correspondente na lista de cursos
            Curso cursoEncontrado = null;
            for (Curso c : listaCursos) {
                if (c.getId() == d.getCursoId()) {
                    cursoEncontrado = c;
                    break;
                }
            }
            cursoSelecionado.set(cursoEncontrado);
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

        Curso c = cursoSelecionado.get();
        if (c != null) {
            d.setCursoId(c.getId());
        } else {
            d.setCursoId(0);
        }
        
        return d;
    }

    public void limparCampos() {
        id.set(0);
        nome.set("");
        cargaHoraria.set("");
        cursoSelecionado.set(null);
    }

    public void salvar() {
        Disciplina d = toEntity();
        System.out.println("ID da Disciplina ==> " + d.getId());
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

    public ObjectProperty<Curso> cursoSelecionadoProperty() {
        return cursoSelecionado;
    }

    public ObservableList<Disciplina> getLista() {
        return lista;
    }

    public ObservableList<Curso> getListaCursos() {
        return listaCursos;
    }
}
