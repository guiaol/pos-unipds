package mx.florinda.relatorio;

public class RelatorioDetalhado extends Relatorio {

    public RelatorioDetalhado() {
        super();
    }

    @Override
    public void gerarCorpo() {
        IO.println("--- Corpo Detalhado ---");
    }
}
