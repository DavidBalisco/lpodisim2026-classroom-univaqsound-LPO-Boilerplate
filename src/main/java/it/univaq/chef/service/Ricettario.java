package it.univaq.chef.service;

import it.univaq.chef.model.Ingrediente;
import it.univaq.chef.model.PianoSettimanale;
import it.univaq.chef.model.ProfiloUtente;
import it.univaq.chef.model.RicettaBase;

import java.util.ArrayList;
import java.util.List;

public class Ricettario {
    private List<Ingrediente> ingredienti;
    private List<RicettaBase> ricette;
    private List<PianoSettimanale> piani;
    private ProfiloUtente profilo;

    public Ricettario(){
        this.ingredienti = new ArrayList<>();
        this.ricette = new ArrayList<>();
        this.piani = new ArrayList<>();
        this.profilo = new ProfiloUtente();
    }
    public List<Ingrediente> getIngredienti() {
        return ingredienti;
    }
    public List<RicettaBase> getRicetta() {
        return ricette;
    }
    public List<PianoSettimanale> getPiani() {
        return piani;
    }
    public ProfiloUtente getProfilo() {
        return profilo;
    }
    public void aggiungiIngrediente(Ingrediente ingrediente){ //per aggiungere un ingrediente
        this.ingredienti.add(ingrediente);
    }
    public void eliminaIngrediente(Ingrediente ingrediente){ //per eliminare un ingrediente
        this.ingredienti.remove(ingrediente);
    }
    public Ingrediente getIngrediente(String nome){ //per trovare un ingrediente
        for (Ingrediente ingrediente : ingredienti){
            if (ingrediente.getNome().equals(nome)){
                return ingrediente;
            }
        }
        return null;
    }
    public void aggiungiRicetta(RicettaBase ricetta){ //per aggiungere una ricetta
        this.ricette.add(ricetta);
    }
    public void eliminaRicetta(RicettaBase ricetta){ //per eliminare una ricetta
        this.ricette.remove(ricetta);
    }
    public RicettaBase getRicetta(String nome){ //per trovare una ricetta
        for (RicettaBase ricetta : ricette){
            if (ricetta.getTitolo().equals(nome)){
                return ricetta;
            }
        }
        return null;
    }
}
