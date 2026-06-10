package org.example;

public class Disciplina {
    private long id;
    private String nome;
    private int cargaHoraria;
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

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public long getCursoId() {
        return cursoId;
    }

    public void setCursoId(long cursoId) {
        this.cursoId = cursoId;
    }

    @Override
    public String toString() {
        return this.nome + " (" + this.cargaHoraria + "h)";
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Disciplina disc) {
            if (disc.getNome() != null && disc.getNome().equals(getNome()) &&
                disc.getCargaHoraria() == getCargaHoraria() &&
                disc.getCursoId() == getCursoId()) {
                return true;
            }
        }
        return false;
    }
}
