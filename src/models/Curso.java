package models;

public class Curso extends Conteudo {
    private int cargaHoraria;

    public Curso(String titulo, String nome, int cargaHoraria) {
        super(titulo, nome);
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public double calcularXP() {
        return XP_PADRAO * this.cargaHoraria;
    }

    public int getCargaHoraria() {
        return this.cargaHoraria;
    }
}
