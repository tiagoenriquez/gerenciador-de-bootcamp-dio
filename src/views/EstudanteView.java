package views;

import java.util.List;

import models.Estudante;
import models.Plataforma;

public class EstudanteView {
    public void cadastrar(LeituraView leituraView, Plataforma plataforma) {
        System.out.println("\n\n*** Cadastro de Estudante ***\n\n");
        plataforma.cadastrarEstudante(new Estudante(leituraView.lerTexto("Nome")));
        new Menu().mostrarMenu(leituraView, plataforma);
    }

    public void listar(Plataforma plataforma) {
        System.out.println("");
        List<Estudante> estudantes = plataforma.getEstudantes();
        for (int i = 0; i < estudantes.size(); i++) {
            System.out.println(i + ": " + estudantes.get(i).getNome());
        }
        System.out.println("");
    }
}
