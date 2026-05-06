package fr.esgi.exo.part5;

import fr.esgi.models.Transaction;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class TransactionUtils {

    // BONUS : regrouper toutes les lambdas utilisées dans les exercices ici

    /**
     * Appliquer une reduction de x% (discountAmount) a une transaction
     * Cette fonction peut être transformer en labmda directement
     */
    public static Function<Transaction<?>, Transaction<?>> applyDiscount(int discountAmount) {
        return transaction -> {
            // coder ici
            return new Transaction<>();
        };
    }

    /**
     * Développer le filtre permettant de savoir si une transaction est chère où non (vous décidez de ce que "chère" signifie)
     * Cette fonction peut être transformer en labmda directement
     */
    public static Predicate<Transaction<?>> isExpensive() {
        return transaction ->  false;
    }


    /**
     * Appeler les deux fonctions développée plus haut dans ce stream
     */
    public static List<Transaction<?>> process(List<Transaction<?>> transactionList) {
        return transactionList
                .stream()
                .toList();
    }

}
