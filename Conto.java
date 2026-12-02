public class Conto {
    private int saldo;

    public Conto(int saldoIniziale) {
        this.saldo = saldoIniziale;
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
            System.out.println("-> " + nomeCorrentista + " ha prelevato " + importo +
                    " euro. Saldo rimanente: " + saldo);
        } else {
            System.out.println("-> Saldo insufficiente per " + nomeCorrentista + ". Prelievo annullato");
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
        System.out.println("-> Versamento completato da " + nomeCorrentista + ". Saldo attuale: " + saldo);
    }


    public int getSaldo() {
        return saldo;
    }
}