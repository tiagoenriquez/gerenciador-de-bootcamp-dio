package views;

import java.util.Arrays;
import java.util.List;

import models.Plataforma;

public class Menu {
    public void mostrarMenu(LeituraView leituraView, Plataforma plataforma) {
        List<Comando> comandos = Arrays.asList(
            new Comando(
                1,
                "cadastrar bootcamp",
                new BootcampView()::cadastrar
            ),
            new Comando(
                2,
                "cadastrar estudante",
                new EstudanteView()::cadastrar
            ),
            new Comando(
                3,
                "matricular estudante em bootcamp",
                new MatriculaView()::cadastrar
            ),
            new Comando(
                4,
                "registrar progressão de estudante em bootcamp",
                new MatriculaView()::progredir
            ),
            new Comando(
                5,
                "listar conteúdos inscritos",
                new MatriculaView()::listarConteudosInscritos
            ),
            new Comando(
                6,
                "listar conteúdos finalizados",
                new MatriculaView()::listarConteudosFinalizados
            ),
            new Comando(
                7,
                "calcular XP",
                new MatriculaView()::mostrarXP
            ),
            new Comando(
                8,
                "sair",
                (lv, p) -> System.out.println("\n\nEncerrando aplicação\n\n"))
        );
        try {
            System.out.println("\n\n*** Menu ***\n\nDigite:\n");
            for (Comando comando : comandos) {
                System.out.println(comando.getCodigo() + ": para " + comando.getDescricao());
            }
            int opcao = leituraView.lerOpcao("", 1, comandos.size());
            comandos
                .stream()
                .filter(comando -> comando.getCodigo() == opcao)
                .findFirst()
                .orElseThrow(() -> new Exception("Opção inválida"))
                .executar(leituraView, plataforma);
        } catch (Exception exception) {
            new ErroView().mostrarErro(leituraView, plataforma, exception);
        }
    }
}
