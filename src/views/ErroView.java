package views;

import models.Plataforma;

public class ErroView {
    public void mostrarErro(LeituraView leituraView, Plataforma plataforma, Exception exception) {
        System.out.println("\n\n*** Erro: ***\n\n" + exception.getMessage() + "\n\n");
        new Menu().mostrarMenu(leituraView, plataforma);
    }
}
