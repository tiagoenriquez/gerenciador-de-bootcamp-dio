package views;

import models.Conteudo;
import models.Curso;
import models.Estudante;
import models.Mentoria;
import models.Plataforma;

public class ConteudoView {
    public Conteudo cadastrar(LeituraView leituraView, Plataforma plataforma) {
        try {
            int opcao = leituraView.lerOpcao(
                "Digite:\n1: para criar curso;\n2: para criar mentoria",
                1,
                2
            );
            String titulo = leituraView.lerTexto("Título");
            String descricao = leituraView.lerTexto("Descrição");
            if (opcao == 1) {
                return new Curso(titulo, descricao, leituraView.lerInteiro("Carga horária"));
            }
            return new Mentoria(titulo, descricao, leituraView.lerData("Data"));
        } catch (Exception exception) {
            new ErroView().mostrarErro(leituraView, plataforma, exception);
            return null;
        }
    }
}
