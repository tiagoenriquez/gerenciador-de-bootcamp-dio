package views;

import java.util.function.BiConsumer;

import models.Plataforma;

public class Comando {
    private int codigo;
    private String descricao;
    private BiConsumer<LeituraView, Plataforma> acao;

    public Comando(int codigo, String descricao, BiConsumer<LeituraView, Plataforma> acao) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.acao = acao;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public void executar(LeituraView leituraView, Plataforma  plataforma) {
        this.acao.accept(leituraView, plataforma);
    }
}
