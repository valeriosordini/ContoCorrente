import java.io.FileWriter;
import java.io.IOException;

public class Conto {
    private int saldo;
    private String movimenti;

    public Conto(int saldoIniziale) {
        this.saldo = saldoIniziale;
        this.movimenti = "Saldo iniziale: " + saldoIniziale + " euro\n";
    }

    // synchronized garantisce la mutua esclusione

    public synchronized void preleva(String nomeCorrentista, int importo) {
        System.out.println(nomeCorrentista + " vuole prelevare " + importo +
                " euro. (Saldo attuale: " + saldo + ")");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.err.println("Errore durante il prelievo: " + e.getMessage());
        }

        if (saldo >= importo) {
            saldo = saldo - importo;
            String frase = nomeCorrentista + " ha prelevato " + importo + " euro. Saldo rimanente: " + saldo;
            System.out.println("-> " + frase);
            movimenti = movimenti + frase + "\n";
        } else {
            String frase = "Saldo insufficiente per " + nomeCorrentista + " (richiesti " + importo + " euro). Prelievo annullato";
            System.out.println("-> " + frase);
            movimenti = movimenti + frase + "\n";
        }
    }

    public synchronized void versa(String nomeCorrentista, int importo) {
        System.out.println(nomeCorrentista + " sta versando " + importo + " euro");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.err.println("Errore durante il versamento: " + e.getMessage());
        }

        saldo = saldo + importo;
        String frase = nomeCorrentista + " ha versato " + importo + " euro. Saldo attuale: " + saldo;
        System.out.println("-> " + frase);
        movimenti = movimenti + frase + "\n";
    }

    public synchronized int getSaldo() {
        return saldo;
    }

    public synchronized void stampaMovimenti(String nomeFile) {
        try {
            FileWriter fw = new FileWriter(nomeFile);
            fw.write(movimenti);
            fw.close();
            System.out.println("Storico salvato nel file: " + nomeFile);
        } catch (IOException e) {
            System.err.println("Errore nella scrittura del file: " + e.getMessage());
        }
    }
}