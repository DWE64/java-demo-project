package fr.dwe64.commandes;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class TvaTest {

    @Test
    public void tvaStandard(){
        //montant en centime
        long amount = 10000;

        //taux tva au millième
        int tauxTva = 200;

        long amountTTC = Tva.calculTVA(amount, tauxTva);

        assertThat(amountTTC).isEqualTo(12000);

    }

    @Test
    public void tvaReduite(){
        long amount = 10000;
        int tauxTva = 55;
        long amountTTC = Tva.calculTVA(amount, tauxTva);

        assertThat(amountTTC).isEqualTo(10550);
    }

    @Test
    public void tvaAvecArrondi(){
        long amount = 999;
        int tauxTva = 55;
        long amountTTC = Tva.calculTVA(amount, tauxTva);

        assertThat(amountTTC).isEqualTo(1054);
    }
}