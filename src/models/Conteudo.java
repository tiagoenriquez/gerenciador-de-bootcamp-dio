package models;

public abstract class Conteudo {
    private String titulo;
    private String descricao;
    protected static final double XP_PADRAO = 10d;

    protected Conteudo(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public abstract double calcularXP();
}
