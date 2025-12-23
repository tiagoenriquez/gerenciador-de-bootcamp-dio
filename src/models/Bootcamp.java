package models;

import java.time.LocalDate;
import java.util.List;

public class Bootcamp {
    private String nome;
    private String descricao;
    private LocalDate inicio;
    private LocalDate prazo;
    private List<Conteudo> conteudos;

    public Bootcamp(String nome, String descricao, List<Conteudo> conteudos) {
        this.nome = nome;
        this.descricao = descricao;
        this.inicio = LocalDate.now();
        this.prazo = inicio.plusDays(45);
        this.conteudos = conteudos;
    }

    public String getNome() {
        return this.nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getInicio() {
        return this.inicio;
    }

    public LocalDate getPrazo() {
        return this.prazo;
    }

    public List<Conteudo> getConteudos() {
        return this.conteudos;
    }
}
