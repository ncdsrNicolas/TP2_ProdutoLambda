package br.edu.fatecpg.StreamLambda.view;

import br.edu.fatecpg.StreamLambda.model.Produto;

import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {

        List<Produto> produtos = Arrays.asList(
                new Produto("TV", "Eletronicos", 2500.0),
                new Produto("Celular", "Eletronicos", 1800.0),
                new Produto("Camiseta", "Roupas", 100.0),
                new Produto("Calça", "Roupas", 200.0),
                new Produto("Geladeira", "Eletrodomesticos", 3200.0)
        );

        List<Produto> eletronicos = produtos.stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase("Eletronicos"))
                .toList();
        System.out.println("Eletrônicos:");
        eletronicos.forEach(System.out::println);

        List<Produto> eletronicosComDesconto = eletronicos.stream()
                .map(p -> new Produto(p.getNome(), p.getCategoria(), p.getPreco() * 0.9))
                .sorted(Comparator.comparingDouble(Produto::getPreco))
                .toList();
        System.out.println("\nEletrônicos com desconto (ordenados):");
        eletronicosComDesconto.forEach(System.out::println);

        double totalRoupas = produtos.stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase("Roupas"))
                .map(Produto::getPreco)
                .reduce(0.0, Double::sum);
        System.out.println("\nTotal gasto com roupas: R$ " + totalRoupas);

        Map<String, Double> mediaPorCategoria = produtos.stream()
                .collect(Collectors.groupingBy(
                        Produto::getCategoria,
                        Collectors.averagingDouble(Produto::getPreco)
                ));
        System.out.println("\nMédia de preço por categoria:");
        mediaPorCategoria.forEach((cat, media) ->
                System.out.println(cat + ": R$ " + String.format("%.2f", media))
        );
    }
}

