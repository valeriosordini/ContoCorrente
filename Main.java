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

        System.out.print("Inserisci nome terzo correntista: ");
        String nome3 = scanner.next();

        System.out.print("\nInserisci saldo iniziale del secondo conto: ");
        int saldoIniziale2 = scanner.nextInt();

        Conto c2Conto = new Conto(saldoIniziale2);

        System.out.print("Inserisci nome primo correntista (secondo conto): ");
        String nome4 = scanner.next();

        System.out.print("Inserisci nome secondo correntista (secondo conto): ");
        String nome5 = scanner.next();

        int numOperazioni = 3;

        Correntista c1 = new Correntista(nome1, c, numOperazioni);
        Correntista c2 = new Correntista(nome2, c, numOperazioni);
        Correntista c3 = new Correntista(nome3, c, numOperazioni);

        Correntista c4 = new Correntista(nome4, c2Conto, numOperazioni);
        Correntista c5 = new Correntista(nome5, c2Conto, numOperazioni);

        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();

        try {
            c1.join();
            c2.join();
            c3.join();
            c4.join();
            c5.join();
        } catch (InterruptedException e) {
            System.err.println("Errore nell'attesa dei thread: " + e.getMessage());
        }

        System.out.println("\nSaldo finale del conto: " + c.getSaldo() + " euro.");
        System.out.println("Saldo finale del secondo conto: " + c2Conto.getSaldo() + " euro.");

        c.stampaMovimenti("movimenti_conto1.txt");
        c2Conto.stampaMovimenti("movimenti_conto2.txt");

        scanner.close();
    }
}