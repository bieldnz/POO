package org.example;

public class Professor {
    private long id;
    private String nome;
    private String documento;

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

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    @Override
    public String toString() {
        return this.nome + " (Doc: " + this.documento + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Professor prof) {
            if (prof.getNome() != null && prof.getNome().equals(getNome()) &&
                prof.getDocumento() != null && prof.getDocumento().equals(getDocumento())) {
                return true;
            }
        }
        return false;
    }
}
