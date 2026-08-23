package mx.florinda.modelo.empresa.rh;

public class Gerente extends Funcionario {

    protected Gerente(double salario) {
        super(salario);
    }

    public double calcularBonusSalario() {
        return this.salario * 0.15;
    }
}
