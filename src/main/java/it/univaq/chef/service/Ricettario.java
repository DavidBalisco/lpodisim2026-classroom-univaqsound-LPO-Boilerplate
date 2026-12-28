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
}
