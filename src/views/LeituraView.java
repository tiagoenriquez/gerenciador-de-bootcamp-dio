package views;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class LeituraView {
    private Scanner scanner;

    public LeituraView() {
        this.scanner = new Scanner(System.in);
    }

    public int lerOpcao(String enunciado, int minimo, int maximo) throws Exception {
        System.out.print(enunciado + "\n");
        String opcaoString = this.scanner.nextLine();
        try {
            int opcao = Integer.parseInt(opcaoString);
            if (opcao > maximo || opcao < minimo) {
                throw new Exception("Opção inválida");
            } else {
                return opcao;
            }
        } catch(Exception exception) {
            throw new Exception("A opção precisa ser um número.");
        }
    }

    public String lerTexto(String propriedade) {
        System.out.print(propriedade + ": ");
        return this.scanner.nextLine();
    }
    
    public int lerInteiro(String propriedade) throws Exception {
        System.out.print(propriedade + ": ");
        try {
            return Integer.parseInt(this.scanner.nextLine());
        } catch (Exception exception) {
            throw new Exception("O valor precisa ser um número.");
        }
    }

    public LocalDate lerData(String propriedade) throws Exception {
        System.out.print(propriedade + " ('dd/mm/aaaa'): ");
        String dataString = this.scanner.nextLine();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            return LocalDate.parse(dataString, formatador);
        } catch (Exception exception) {
            throw new Exception("Formato de data inválido");
        }
    }
}
