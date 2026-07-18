import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MainClass {

    static void main() {
        List<Veiculo> lista = new ArrayList<>() {{
            add(new Veiculo("Chevrolet", "Cinza", 25000, 1998, 160));
            add(new Veiculo("Corola", "Prata", 70000, 2020, 200));
            add(new Veiculo("Corola", "Preto", 100000, 2025, 210));
            add(new Veiculo("X1", "Branco", 250000, 2023, 250));
            add(new Veiculo("GLA200", "Prata", 300000, 2025, 280));
        }};

//        lista.stream().forEach(v -> {IO.println(v);});

        // lista com valores ordenados
        List<Veiculo> ordenada = lista.stream()
                .sorted(Comparator.comparing(Veiculo::getMarca).reversed())
                // .toList(); // gera lista imutável (nao pode add nem remove, apenas alterar o elemento)
                .collect(Collectors.toList()); // gera uma lista mutável
        IO.println(ordenada);

        // filtro so de corolas
        List<Veiculo> corolas = lista.stream()
                .filter(v -> v.getMarca().equalsIgnoreCase("corola"))
                .toList();
        IO.println(corolas);

        double precoMedio = lista.stream()
                .mapToDouble(Veiculo::getPreco)
                .average()
                .orElse(0.0);
        IO.println("Preço Médio = " + precoMedio);
        double maximo = lista.stream()
                .mapToDouble(Veiculo::getPreco)
                .max()
                .orElse(0.0);
        IO.println("Preço Máximo = " + maximo);
        double minimo = lista.stream()
                .mapToDouble(Veiculo::getPreco)
                .min()
                .getAsDouble();
        IO.println("Preço Mínimo = " + minimo);

        // preco medio dos corolas
        double mediaDosCorolas = lista.stream()
                .filter(v -> v.getMarca().equalsIgnoreCase("corola"))
                .mapToDouble(Veiculo::getPreco)
                .average()
                .orElse(0.0);
        IO.println("Média dos Corolas = " + mediaDosCorolas);

        List<Veiculo> listaCorola = lista.stream()
                .filter(v -> v.getMarca().equalsIgnoreCase("corola"))
                .map(v -> converterParaMaiusculo(v))
                .toList();
        IO.println(listaCorola);
    }

    public static Veiculo converterParaMaiusculo(Veiculo v) {
        return new Veiculo(v.getMarca().toUpperCase(),
                v.getCor().toUpperCase(),
                v.getPreco(),
                v.getAno(),
                v.getVelMaxima());
    }

}
