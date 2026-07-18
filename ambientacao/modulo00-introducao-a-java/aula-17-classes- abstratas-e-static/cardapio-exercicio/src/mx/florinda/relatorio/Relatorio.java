package mx.florinda.relatorio;

import java.time.LocalDateTime;

public abstract class Relatorio {

    public Relatorio() {

    }

    public final void gerarRelatorio() {
        this.gerarCabecalho();
        this.gerarCorpo();
        this.gerarRodape();
    }

    public final void gerarCabecalho() {
        IO.println("--- Cabeçalho --- ");
    }

    public final void gerarRodape() {
        IO.println("--- Rodape --- ");
    }

    public static void imprimirDataHora() {
        IO.println("--- Data/Hora corrente: " + LocalDateTime.now());
    }

    public abstract void gerarCorpo();
}
