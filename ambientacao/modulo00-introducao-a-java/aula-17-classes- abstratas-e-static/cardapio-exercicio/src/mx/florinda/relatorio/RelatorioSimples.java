package mx.florinda.relatorio;

public class RelatorioSimples extends Relatorio {

    public RelatorioSimples() {
        super();
    }

    @Override
    public void gerarCorpo() {
        IO.println("--- Corpo Simples ---");
    }
}
