package it.univaq.chef.service;

import it.univaq.chef.exception.IngredienteNonTrovatoException;
import it.univaq.chef.exception.RicettaNonValidaException;
import it.univaq.chef.model.*;
import org.apache.commons.lang3.StringUtils;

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
    public void aggiungiIngrediente(Ingrediente ingrediente) throws RicettaNonValidaException { //per aggiungere un ingrediente
        eccezioniIngrediente(ingrediente);
        this.ingredienti.add(ingrediente);
    }
    public void eliminaIngrediente(Ingrediente ingrediente) throws IngredienteNonTrovatoException { //per eliminare un ingrediente
        if(!ingredienti.contains(ingrediente)){
            throw new IngredienteNonTrovatoException("ingrediente non presente");
        }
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
    public void aggiungiRicetta(RicettaBase ricetta) throws RicettaNonValidaException { //per aggiungere una ricetta
        eccezioniRicetta(ricetta);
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
    private RicettaBase trovaRicetta(String nome){
        for (RicettaBase ricetta : ricette){
            if (ricetta.getTitolo().equals(nome)){
                return ricetta;
            }
        }
        return null;
    }
    public void valutazioneRicetta(RicettaBase ricetta, int stelle) throws RicettaNonValidaException {
        if(stelle<1||stelle>5){
            throw new RicettaNonValidaException("La valutazione è tra 1 e 5 stelle");
        }
        ricetta.setValutazione(stelle);
    }
    private void eccezioniIngrediente(Ingrediente ingrediente) throws RicettaNonValidaException {
        if(StringUtils.isBlank(ingrediente.getNome())){
            throw new RicettaNonValidaException("Nome nullo");
        }
        if(ingrediente.getCalorieUnita()<=0){
            throw new RicettaNonValidaException("");
        }
        if(ingrediente.getUnitaMisura()==null){
            throw new RicettaNonValidaException("");
        }
        if(ingrediente.getCategoria()==null){
            throw new RicettaNonValidaException("");
        }
    }
    private void eccezioniRicetta(RicettaBase ricetta) throws RicettaNonValidaException {
        if(StringUtils.isBlank(ricetta.getTitolo())){
            throw new RicettaNonValidaException("");
        }
        if(ricetta.getTempoPreparazione()<=0){
            throw new RicettaNonValidaException("");
        }
        if(ricetta.getPorzioni()<=0){
            throw new RicettaNonValidaException("");
        }
        for(IngredienteRicetta ingredienteRicetta : ricetta.getIngredienti()){
            if(ingredienteRicetta.getQuantita()<=0){
                throw new RicettaNonValidaException("No quantità negativa");
            }
        }
        if(ricetta instanceof RicettaVeloce){
            RicettaVeloce rv= (RicettaVeloce) ricetta;
            if(!rv.tempoMassimo()){
                throw new RicettaNonValidaException("Massimo 40 min");
            }
        }
    }
}
