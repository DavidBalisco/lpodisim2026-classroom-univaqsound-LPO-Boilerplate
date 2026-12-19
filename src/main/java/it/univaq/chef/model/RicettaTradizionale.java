package it.univaq.chef.model;

import it.univaq.chef.model.enums.CategoriaPiatto;
import it.univaq.chef.model.enums.Difficolta;

public class RicettaTradizionale extends RicettaBase{
    private String regioneOrigine;

    public RicettaTradizionale(String titolo, String descrizione, int tempoPreparazione, int tempoCottura, int porzioni, Difficolta difficolta, CategoriaPiatto categoriaPiatto, String regioneOrigine){
        super(titolo, descrizione, tempoPreparazione, tempoCottura, porzioni, difficolta, categoriaPiatto);
        this.regioneOrigine = regioneOrigine;
    }
    public String getRegioneOrigine() {
        return regioneOrigine;
    }
    public void setRegioneOrigine(String regioneOrigine) {
        this.regioneOrigine = regioneOrigine;
    }
}
