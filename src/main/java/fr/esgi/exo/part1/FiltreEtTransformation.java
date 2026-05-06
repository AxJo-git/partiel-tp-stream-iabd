package fr.esgi.exo.part1;

import fr.esgi.models.Transaction;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class FiltreEtTransformation {

    // Modifier ces fonctions et predicats pour les utiliser dans les streams
    private static final Function<Transaction<?>, Double> toPrice = transaction -> null;
    private static final Function<Transaction<?>, String> toFormattedString = transaction -> "";
    private static final Predicate<Transaction<?>> byCategory = transaction -> false;
    private static final Predicate<Transaction<?>> byPrice = transaction -> true;

    public static void run(List<Transaction<?>> transactionList) {
        long start = System.currentTimeMillis();

        List<Transaction<?>> filteredTransaction = filterByCategoryAndPrice(transactionList);
        List<String> stringifiedTransaction = transformToString(transactionList);
        List<Double> transactionPrice = transformToPrice(transactionList);

        long end = System.currentTimeMillis();
        System.out.println("Temps partie 1 : " + (end - start) + " ms");
    }


    /**
     * Récupérer les transactions de la category TECH
     * Et de prix supérieur à 100;
     * NB : les prédicats peuvent être chainés avec .and()
     */
    private static List<Transaction<?>> filterByCategoryAndPrice(List<Transaction<?>> transactionList) {
        // coder ici
        return List.of();
    }

    /**
     * Transformer les transactions en String
     * résultat attendu : "userID -- productId -- price"
     */
    private static List<String> transformToString(List<Transaction<?>> transactionList) {
        // coder ici
        return List.of();
    }

    /**
     * Transformer les transactions pour les transformer en leur prix
     */
    private static List<Double> transformToPrice(List<Transaction<?>> transactionList) {
        // coder ici
        return List.of();
    }
}
