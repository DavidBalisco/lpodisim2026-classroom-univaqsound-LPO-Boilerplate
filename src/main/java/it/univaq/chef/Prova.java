package it.univaq.chef;

import it.univaq.chef.model.*;
import it.univaq.chef.model.enums.*;

import java.util.ArrayList;
import java.util.List;

public class Prova {
    public static void main(String[] args) {
        Ingrediente farina=new Ingrediente("Farina", UnitaMisura.GRAMMI, 2.5, CategoriaMerceologica.CEREALI);
        Ingrediente uova=new Ingrediente("Uova", UnitaMisura.UNITA, 100, CategoriaMerceologica.ALTRO);
        RicettaTradizionale torta=new RicettaTradizionale("Torta", "Dolce", 30, 30, 1, Difficolta.FACILE, CategoriaPiatto.DOLCE, "Abruzzo");
        torta.aggiungiIngrediente(new IngredienteRicetta(farina, 100));
        torta.aggiungiIngrediente(new IngredienteRicetta(uova, 1));
        System.out.println(torta.getTitolo());
        System.out.println("Calorie totali:"+torta.calcolaCalorie());
        List<IngredienteRicetta> duePersone=torta.scalaQuantita(2);
        for(IngredienteRicetta ingrediente:duePersone){
            System.out.println(ingrediente.getIngrediente().getNome()+":"+ingrediente.getQuantita());
        }

    }
}
