package fr.esgi.exo.part4;

import fr.esgi.models.Category;
import fr.esgi.models.Transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Parallelisme {


    // Modifier ces lambdas pour les utiliser dans les streams
    private static final Function<Transaction<?>, Category> toCategory = transaction -> null;
    private static final Function<Transaction<?>, Double> toPrice = transaction -> null;
    private static final ToDoubleFunction<Transaction<?>> getPrice = transaction -> 0;
    private static final Predicate<Transaction<?>> isExpensive = transaction -> false;

    // cadeau celui là (presque)
    private static final Collector<Transaction<?>, ?, Double> summingDouble = Collectors.summingDouble(getPrice);

    public static void run(List<Transaction<?>> transactionList) {
        long start = System.currentTimeMillis();

        Double sequentialTotalPrice = sequentialTotalPrice(transactionList);
        Map<Category, Double> parallelTotalPrice = parallelTotalPrice(transactionList);
        Map<Category, Long> parallelCountByCategory = parallelCountByCategory(transactionList);
        List<Transaction<?>> expensiveTransaction = expensiveTransactions(transactionList);
        List<String> transformToString = transformToStringWherePriceInf50(transactionList);

        long end = System.currentTimeMillis();
        System.out.println("Temps partie 3 : " + (end - start) + " ms");
    }


    /**
     * Traitement non parallèle
     * Calculer le prix total de manière séquentielle (non parallèle) (reduce)
     */
    private static Double sequentialTotalPrice(List<Transaction<?>> transactionList) {
        // coder ici
        return 0.0;
    }

    /**
     * Traitement parallèle
     * Calculer le prix total des transactions groupées par category
     * nécessaire : utiliser summingPrice
     */
    private static Map<Category, Double> parallelTotalPrice(List<Transaction<?>> transactionList) {
        // coder ici
        return Map.of();
    }

    /**
     * Traitement parallèle
     * Compter le nombre de transaction par category
     * groupingBy() ne va pas marcher ici
     */
    private static Map<Category, Long> parallelCountByCategory(List<Transaction<?>> transactionList) {
        // coder ici;
        return Map.of();
    }

    /**
     * Traitement parallèle
     * Filtrer les transactions supérieures à 100 euros
     */
    private static List<Transaction<?>> expensiveTransactions(List<Transaction<?>> transactionList) {
        // coder ici
        return List.of();
    }

    /**
     * Traitement parallèle
     * Quelque chose ne va pas avec cette fonction
     * Corrigez là pour garder le comportement voulu sans effet de bords
     * Vous devez aussi extraire les lambdas pour les stocker dans une variable
     */
    private static List<String> transformToStringWherePriceInf50(List<Transaction<?>> transactionList) {
        List<String> stringifiedTransactions = new ArrayList<>();

        transactionList
                .parallelStream()
                .filter(t -> t.getItem().getPrice() < 50)
                .map(t -> t.toString())
                .forEach(stringifiedTransactions::add);
        return stringifiedTransactions;
    }
}
