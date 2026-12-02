import java.util.Scanner;

public class Correntista extends Thread {
    private String nome;
    private Conto conto;

    public Correntista(String nome, Conto conto) {
        this.nome = nome;
        this.conto = conto;
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.print(nome +":\n1) Versa \n2) Preleva");
        int scelta = scanner.nextInt();

        System.out.print("Inserisci importo: ");
        int importo = scanner.nextInt();

        if (scelta == 1) {
            conto.versa(nome, importo);
        } else if (scelta == 2) {
            conto.preleva(nome, importo);
        } else {
            System.out.println("Scelta non valida per " + nome);
        }
    }
}