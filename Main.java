import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Inserisci saldo iniziale del conto: ");
        int saldoIniziale = scanner.nextInt();

        Conto c = new Conto(saldoIniziale);

        System.out.print("Inserisci nome primo correntista: ");
        String nome1 = scanner.next();

        System.out.print("Inserisci nome secondo correntista: ");
        String nome2 = scanner.next();

        Correntista c1 = new Correntista(nome1, c);
        Correntista c2 = new Correntista(nome2, c);

        c1.start();
        c2.start();

        try {
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            System.err.println("Errore nell'attesa dei thread: " + e.getMessage());
        }

        System.out.println("\nSaldo finale del conto: " + c.getSaldo() + " euro.");
        scanner.close();
    }
}