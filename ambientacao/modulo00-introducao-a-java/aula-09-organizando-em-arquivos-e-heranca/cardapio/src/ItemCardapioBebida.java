public class ItemCardapioBebida extends ItemCardapio {

    public ItemCardapioBebida(long id, String nome, String descricao, double preco, CategoriaCardapio categoria) {
        super(id, nome, descricao, preco, categoria);
    }

    @Override
    public double calculaImposto() {
        return preco * 0.5;
    }
}
