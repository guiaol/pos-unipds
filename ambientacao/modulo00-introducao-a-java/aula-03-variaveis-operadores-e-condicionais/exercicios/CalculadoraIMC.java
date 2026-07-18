class CalculadoraIMC {
    public static void main(String[] args) {
        double peso = 78.75;
        double altura = 1.78;
        double imc = peso / (altura * altura);
        IO.println("IMC: " + imc);
    }
}