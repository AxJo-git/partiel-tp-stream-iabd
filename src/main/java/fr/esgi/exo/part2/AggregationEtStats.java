package fr.esgi.exo.part2;

import fr.esgi.models.Category;
import fr.esgi.models.Transaction;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;

public class AggregationEtStats {

    // Modifier ces fonctions pour l'utiliser dans les streams
    private static final Function<Transaction<?>, Category> groupByCategory = transaction -> null;
    private static final ToDoubleFunction<Transaction<?>> getPrice = transaction -> 0;

    public static void run(List<Transaction<?>> transactionList) {
        long start = System.currentTimeMillis();

        Map<Category, List<Transaction<?>>> groupedTransactions = groupTransaction(transactionList);
        Map<Category, Double> averagePricePerCategory = averagePrice(transactionList);
        Map<Category, Long> transactionCountPerCategory = transactionPerCategory(transactionList);

        long end = System.currentTimeMillis();
        System.out.println("Temps partie 2 : " + (end - start) + " ms");
    }


    /**
     * Grouper les transactions par category
     */
    private static Map<Category, List<Transaction<?>>> groupTransaction(List<Transaction<?>> transactionList) {
        // coder ici;
        return Map.of();
    }

    /**
     * Calculer le prix moyen par category
     */
    private static Map<Category, Double> averagePrice(List<Transaction<?>> transactionList) {
        // coder ici
        return Map.of();
    }

    /**
     * Compter le nombre de transaction par category
     */
    private static Map<Category, Long> transactionPerCategory(List<Transaction<?>> transactionList) {
        // coder ici
        return Map.of();
    }
}
