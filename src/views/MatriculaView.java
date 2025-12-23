package views;

import java.util.List;

import models.Bootcamp;
import models.Conteudo;
import models.Estudante;
import models.Matricula;
import models.Plataforma;

public class MatriculaView {
    public void cadastrar(LeituraView leituraView, Plataforma plataforma) {
        try {
            System.out.println("\n\n*** Matrícula ***\n\n");
            System.out.println("Estudantes:");
            new EstudanteView().listar(plataforma);
            int estudanteId = leituraView.lerOpcao(
                "Id do estudante:",
                0,
                plataforma.getEstudantes().size() - 1
            );
            System.out.println("Bootcamps:");
            new BootcampView().listar(plataforma);
            int bootcampId = leituraView.lerOpcao(
                "Id do bootcamp:",
                0,
                plataforma.getBootcamps().size() - 1
            );
            Estudante estudante = plataforma.procurarEstudante(estudanteId);
            Bootcamp bootcamp = plataforma.procurarBootcamp(bootcampId);
            plataforma.matricular(estudante, bootcamp);
            new Menu().mostrarMenu(leituraView, plataforma);
        } catch (Exception exception) {
            new ErroView().mostrarErro(leituraView, plataforma, exception);
        }
    }

    public void progredir(LeituraView leituraView, Plataforma plataforma) {
        try {
            System.out.println("\n\n*** Progressão ***\n\n");
            System.out.println("Matrículas:");
            this.listar(plataforma);
            int matriculaId = leituraView.lerOpcao(
                "Id da matrícula",
                0,
                plataforma.getMatriculas().size() - 1
            );
            plataforma.procurarMatricula(matriculaId).progredir();
            new Menu().mostrarMenu(leituraView, plataforma);
        } catch (Exception exception) {
            new ErroView().mostrarErro(leituraView, plataforma, exception);
        }
    }

    public void listarConteudosInscritos(LeituraView leituraView, Plataforma plataforma) {
        try {
            System.out.println("\n\n*** Conteúdos inscritos ***\n\n");
            System.out.println("Matrículas:");
            this.listar(plataforma);
            int matriculaId = leituraView.lerOpcao(
                "Id da matrícula",
                0,
                plataforma.getMatriculas().size() - 1
            );
            this.listarConteudos(
                plataforma.procurarMatricula(matriculaId).getConteudosInscritos()
            );
            new Menu().mostrarMenu(leituraView, plataforma);
        } catch (Exception exception) {
            new ErroView().mostrarErro(leituraView, plataforma, exception);
        }
    }

    public void listarConteudosFinalizados(LeituraView leituraView, Plataforma plataforma) {
        try {
            System.out.println("\n\n*** Conteúdos finalizados ***\n\n");
            System.out.println("Matrículas:");
            this.listar(plataforma);
            int matriculaId = leituraView.lerOpcao(
                "Id da matrícula",
                0,
                plataforma.getMatriculas().size() - 1
            );
            this.listarConteudos(
                plataforma.procurarMatricula(matriculaId).getConteudosFinalizados()
            );
            new Menu().mostrarMenu(leituraView, plataforma);
        } catch (Exception exception) {
            new ErroView().mostrarErro(leituraView, plataforma, exception);
        }
    }

    public void mostrarXP(LeituraView leituraView, Plataforma plataforma) {
        try {
            System.out.println("\n\n*** XP ***\n\n");
            System.out.println("Matrículas:");
            this.listar(plataforma);
            int matriculaId = leituraView.lerOpcao(
                "Id da matrícula",
                0,
                plataforma.getMatriculas().size() - 1
            );
            System.out.println("XP: " + plataforma.procurarMatricula(matriculaId).calcularXP());
            new Menu().mostrarMenu(leituraView, plataforma);
        } catch (Exception exception) {
            new ErroView().mostrarErro(leituraView, plataforma, exception);
        }
    }

    private void listar(Plataforma plataforma) {
        System.out.println("");
        List<Matricula> matriculas = plataforma.getMatriculas();
        for (int i = 0; i < matriculas.size(); i++) {
            Matricula matricula = matriculas.get(i);
            System.out.println(
                i +
                ": Matricula de " +
                matricula.getEstudante().getNome() +
                " em bootcamp " +
                matricula.getBootcamp().getNome() +
                ""
            );
        }
        System.out.println("");
    }

    private void listarConteudos(List<Conteudo> conteudos) {
        for (Conteudo conteudo : conteudos) {
            System.out.println(conteudo.getTitulo());
        }
    }
}
