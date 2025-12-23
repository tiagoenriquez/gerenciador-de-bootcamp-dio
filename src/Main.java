import models.Plataforma;
import views.LeituraView;
import views.Menu;

public class Main {
    public static void main(String[] args) {
        new Menu().mostrarMenu(new LeituraView(), new Plataforma());
    }
}
