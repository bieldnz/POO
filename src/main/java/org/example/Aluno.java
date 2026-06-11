package org.example;

public class Aluno {
    private long id;
    private String nome;
    private String matricula;
    private long cursoId;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public long getCursoId() {
        return cursoId;
    }

    public void setCursoId(long cursoId) {
        this.cursoId = cursoId;
    }

    @Override
    public String toString() {
        return this.nome + " (Matrícula: " + this.matricula + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Aluno aluno) {
            if (aluno.getNome() != null && aluno.getNome().equals(getNome()) &&
                aluno.getMatricula() != null && aluno.getMatricula().equals(getMatricula()) &&
                aluno.getCursoId() == getCursoId()) {
                return true;
            }
        }
        return false;
    }
}