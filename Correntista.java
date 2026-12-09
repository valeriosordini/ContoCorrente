public class Correntista extends Thread {
    private String nome;
    private Conto conto;
    private int numeroOperazioni;

    public Correntista(String nome, Conto conto, int numeroOperazioni) {
        this.nome = nome;
        this.conto = conto;
        this.numeroOperazioni = numeroOperazioni;
    }

    @Override
    public void run() {
        for (int i = 0; i < numeroOperazioni; i++) {
            int scelta = (int) (Math.random() * 2);
            int importo = (int) (Math.random() * 91) + 10;

            if (scelta == 0) {
                conto.versa(nome, importo);
            } else {
                conto.preleva(nome, importo);
            }
        }
    }
}