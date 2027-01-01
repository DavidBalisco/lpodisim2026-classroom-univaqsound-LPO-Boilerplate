package it.univaq.chef;

import it.univaq.chef.model.*;
import it.univaq.chef.model.enums.*;
import it.univaq.chef.service.Ricettario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Prova {
    public static void main(String[] args) {
        //parte per gli ingredienti
        Ingrediente farina=new Ingrediente("Farina", UnitaMisura.GRAMMI, 2.5, CategoriaMerceologica.CEREALI);
        Ingrediente uova=new Ingrediente("Uova", UnitaMisura.UNITA, 100, CategoriaMerceologica.ALTRO);
        Ingrediente pomodori=new Ingrediente("Pomodori", UnitaMisura.UNITA, 10, CategoriaMerceologica.VERDURA);
        Ricettario ricettario=new Ricettario();
        //parte per le ricette e il piano settimanale
        RicettaTradizionale torta=new RicettaTradizionale("Torta", "Dolce", 30, 30, 1, Difficolta.FACILE, CategoriaPiatto.DOLCE, "Abruzzo");
        torta.aggiungiIngrediente(new IngredienteRicetta(farina, 100));
        torta.aggiungiIngrediente(new IngredienteRicetta(uova, 1));
        RicettaVeloce insalata=new RicettaVeloce("insalata con pomodori", "Contorno", 10, 0, 2, Difficolta.FACILE, CategoriaPiatto.CONTORNO);
        insalata.aggiungiIngrediente(new IngredienteRicetta(pomodori, 1));
        PianoSettimanale piano=new PianoSettimanale("prima sett", LocalDate.of(2026, 12, 24));
        piano.aggiungiRicetta(GiornoSettimana.GIOVEDI, Pasto.SPUNTINO, torta);
        //stampa
        System.out.println("Ricette lunedì: "+piano.getRicetta(GiornoSettimana.GIOVEDI, Pasto.SPUNTINO));
        System.out.println("Calorie: "+piano.calcCalGiorno(GiornoSettimana.GIOVEDI));
        System.out.println("Cal. totali"+piano.calcCalPasto(Pasto.SPUNTINO));
    }
}
