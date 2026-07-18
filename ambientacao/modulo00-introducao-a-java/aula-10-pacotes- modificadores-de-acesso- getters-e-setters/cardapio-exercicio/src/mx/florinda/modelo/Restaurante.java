package mx.florinda.modelo;

public class Restaurante {

    private String nome;
    private String endereco;
    private Cardapio cardapio = new Cardapio();

    public Restaurante(String nome, String endreco) {
        this.nome = nome;
        this.endereco = endreco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Cardapio getCardapio() {
        return cardapio;
    }

    public void setCardapio(Cardapio cardapio) {
        this.cardapio = cardapio;
    }

    @Override
    public String toString() {
        return "Nome: " + this.nome + "\n" +
                "Endereço: " + this.endereco;
    }
}
