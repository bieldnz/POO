package org.example;

import javafx.beans.property.LongProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AlunoControl {

    private ObservableList<Aluno> lista = FXCollections.observableArrayList();
    private ObservableList<Curso> listaCursos = FXCollections.observableArrayList();

    private LongProperty id = new SimpleLongProperty(0);
    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty matricula = new SimpleStringProperty("");
    private ObjectProperty<Curso> cursoSelecionado = new SimpleObjectProperty<>(null);

    private AlunoDao dao = new AlunoDaoImplementation();
    private CursoDAO cursoDao = new CursoDAOImplementation();

    public AlunoControl() {
        carregar();
        carregarCursos();
    }

    public void carregarCursos() {
        listaCursos.clear();
        listaCursos.addAll(cursoDao.pesquisarPorNome(""));
    }

    public void fromEntity(Aluno a) {
        if (a != null) {
            id.set(a.getId());
            nome.set(a.getNome());
            matricula.set(a.getMatricula());
            
            Curso cursoEncontrado = null;
            for (Curso c : listaCursos) {
                if (c.getId() == a.getCursoId()) {
                    cursoEncontrado = c;
                    break;
                }
            }
            cursoSelecionado.set(cursoEncontrado);
        }
    }

    public Aluno toEntity() {
        Aluno a = new Aluno();
        a.setId(id.get());
        a.setNome(nome.get());
        a.setMatricula(matricula.get());

        Curso c = cursoSelecionado.get();
        if (c != null) {
            a.setCursoId(c.getId());
        } else {
            a.setCursoId(0);
        }
        
        return a;
    }

    public void limparCampos() {
        id.set(0);
        nome.set("");
        matricula.set("");
        cursoSelecionado.set(null);
    }

    public void salvar() {
        Aluno a = toEntity();
        if (id.get() > 0) {
            dao.atualizar(id.get(), a);
        } else {
            dao.cadastrar(a);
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
        Aluno a = lista.get(indice);
        dao.apagar(a);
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

    public StringProperty matriculaProperty() {
        return matricula;
    }

    public ObjectProperty<Curso> cursoSelecionadoProperty() {
        return cursoSelecionado;
    }

    public ObservableList<Aluno> getLista() {
        return lista;
    }

    public ObservableList<Curso> getListaCursos() {
        return listaCursos;
    }
}
