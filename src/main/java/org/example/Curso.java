package org.example;

public class Curso {
    private long id;
    private String nome;
    private String periodo;

    public void setId(long id) {
        this.id = id;
    }

    public long getId() {
        return this.id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getPeriodo() {
        return this.periodo;
    }

    @Override
    public String toString() {
        return this.periodo + " - " + this.nome;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Curso curso) {
            if (curso.getNome() != null && curso.getNome().equals(getNome()) &&
                curso.getPeriodo() != null && curso.getPeriodo().equals(getPeriodo())) {
                return true;
            }
        }
        return false;
    }
}
