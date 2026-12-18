package fr.dwe64.commandes;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Tva {
    /*public static void main(String[] args) {
        System.out.println("Hello World!");
    }*/

    public static long calculTVA(long amount, int tauxTva){
        BigDecimal ht = BigDecimal.valueOf(amount);

        BigDecimal taux = BigDecimal.valueOf(tauxTva)
            .movePointLeft(3);

        return ht.multiply(BigDecimal.ONE.add(taux))
            .setScale(0, RoundingMode.HALF_UP)
            .longValueExact();
    }
}
