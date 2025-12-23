package views;

import java.util.ArrayList;
import java.util.List;

import models.Bootcamp;
import models.Conteudo;
import models.Plataforma;

public class BootcampView {
    public void cadastrar(LeituraView leituraView, Plataforma plataforma) {
        try {
            System.out.println("\n\n*** Cadastro de  Bootcamp ***\n\n");
            String nome = leituraView.lerTexto("Nome");
            String descricao = leituraView.lerTexto("Descrição");
            ConteudoView conteudoView = new ConteudoView();
            List<Conteudo> conteudos = new ArrayList<>();
            boolean proximo = true;
            while (proximo) {
                conteudos.add(conteudoView.cadastrar(leituraView, plataforma));
                int opcao = leituraView.lerOpcao("Mais conteúdo?\n1: Sim\n2: Não", 1, 2);
                if (opcao == 2) {
                    proximo = false;
                }
            }
            plataforma.cadastrarBootcamp(new Bootcamp(nome, descricao, conteudos));
            new Menu().mostrarMenu(leituraView, plataforma);
        } catch (Exception exception) {
            new ErroView().mostrarErro(leituraView, plataforma, exception);
        }
    }

    public void listar(Plataforma plataforma) {
        System.out.println("");
        List<Bootcamp> bootcamps = plataforma.getBootcamps();
        for (int i = 0; i < bootcamps.size(); i++) {
            System.out.println(i + ": " + bootcamps.get(i).getNome());
        }
        System.out.println("");
    }
}
