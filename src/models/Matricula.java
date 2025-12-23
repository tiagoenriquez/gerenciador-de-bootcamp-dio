package models;

import java.util.ArrayList;
import java.util.List;

public class Matricula {
    private Bootcamp bootcamp;
    private Estudante estudante;
    private List<Conteudo> conteudosFinalizados;

    public Matricula(Bootcamp bootcamp, Estudante estudante) {
        this.bootcamp = bootcamp;
        this.estudante = estudante;
        this.conteudosFinalizados = new ArrayList<>();
    }

    public void progredir() throws Exception {
        int id = this.conteudosFinalizados.size();
        Conteudo conteudo = this.bootcamp.getConteudos().get(id);
        if (conteudo != null) {
            this.conteudosFinalizados.add(conteudo);
        } else {
            throw new Exception("Você não está matriculado em nenhum conteúdo!");
        }
    }

    public double calcularXP() {
        return this.conteudosFinalizados
            .stream()
            .mapToDouble(Conteudo::calcularXP)
            .sum();
    }

    public Bootcamp getBootcamp() {
        return this.bootcamp;
    }

    public Estudante getEstudante() {
        return this.estudante;
    }

    public List<Conteudo> getConteudosFinalizados() {
        return this.conteudosFinalizados;
    }

    public List<Conteudo> getConteudosInscritos() {
        return this.bootcamp.getConteudos();
    }
}
