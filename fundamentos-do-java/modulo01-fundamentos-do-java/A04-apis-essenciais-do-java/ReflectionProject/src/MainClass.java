public class MainClass {

    static void main() throws Exception {
        Produto p = new Produto(1, "Computador", 1000.0);
        Cliente c = new Cliente(1, "Guilherme", "037.359.876-99", "arantesbhz@gmail.com");
//        ClassExplorer.exploreMetadata(p);
        ClassExplorer.exploreMetadata(c);


    }

}
