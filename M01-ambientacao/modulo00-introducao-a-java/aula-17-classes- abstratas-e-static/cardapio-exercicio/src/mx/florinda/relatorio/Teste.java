package mx.florinda.relatorio;

public class Teste {

    void main() {
        Relatorio relatorio1 = new RelatorioSimples();
        relatorio1.gerarRelatorio();
        Relatorio.imprimirDataHora();

        IO.println("---");

        Relatorio relatorio2 = new RelatorioDetalhado();
        relatorio2.gerarRelatorio();
        Relatorio.imprimirDataHora();
    }

}
