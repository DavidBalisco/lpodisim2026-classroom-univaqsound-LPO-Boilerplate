package it.univaq.chef.model;

import it.univaq.chef.model.enums.CategoriaMerceologica;
import it.univaq.chef.model.enums.CategoriaPiatto;
import it.univaq.chef.model.enums.Difficolta;

public class RicettaVeloce extends RicettaBase{
    private static final int TEMPOMASSIMO=40;
    public RicettaVeloce(String titolo, String descrizione, int tempoPreparazione, int tempoCottura, int porzioni, Difficolta difficolta, CategoriaPiatto categoriaPiatto) {
        super(titolo, descrizione, tempoPreparazione, tempoCottura, porzioni, difficolta, categoriaPiatto);
    }
    public boolean tempoMassimo(){
        return getTempoPreparazione()<=TEMPOMASSIMO;
    }
    public String suggerimentoSostituzione(Ingrediente ingrediente) { //mi serve per i consigli in base alla categoria
        CategoriaMerceologica categoria = ingrediente.getCategoria();
        if (categoria == CategoriaMerceologica.CEREALI) {
            return "Sostituisci con cereali";
        }else if(categoria==CategoriaMerceologica.CARNE){
            return "Sostituisci con carne";
        } else if (categoria == CategoriaMerceologica.FRUTTA) {
            return "Sostituisci con frutta";
        }else if(categoria==CategoriaMerceologica.PESCE){
            return "Sostituisci con pesce";
        }else if(categoria==CategoriaMerceologica.VERDURA){
            return "Sostituisci con verdura";
        }
        return "Non si può sostituire niente";
    }
    @Override
    public String toString() {
        return "Tempo massimo: "+TEMPOMASSIMO+" minuti";
    }
}
