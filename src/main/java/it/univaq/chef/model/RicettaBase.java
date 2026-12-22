package it.univaq.chef.model;

import it.univaq.chef.model.enums.CategoriaPiatto;
import it.univaq.chef.model.enums.Difficolta;

import java.util.ArrayList;
import java.util.List;

public abstract class RicettaBase {
    private String titolo;
    private String descrizione;
    private int tempoPreparazione;
    private int tempoCottura;
    private int porzioni;
    private int valutazione;
    private Difficolta difficolta;
    private CategoriaPiatto categoriaPiatto;
    private List<IngredienteRicetta> ingredienti;
    private List<PassoPreparazione> passi;

    public RicettaBase(String titolo, String descrizione, int tempoPreparazione, int tempoCottura, int porzioni, Difficolta difficolta, CategoriaPiatto categoriaPiatto) {
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.tempoPreparazione = tempoPreparazione;
        this.tempoCottura = tempoCottura;
        this.porzioni = porzioni;
        this.difficolta = difficolta;
        this.categoriaPiatto = categoriaPiatto;
        this.ingredienti = new ArrayList<>();
        this.passi = new ArrayList<>();
    }
    public String getTitolo() {
        return titolo;
    }
    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }
    public String getDescrizione() {
        return descrizione;
    }
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }
    public int getTempoPreparazione() {
        return tempoPreparazione;
    }
    public void setTempoPreparazione(int tempoPreparazione) {
        this.tempoPreparazione = tempoPreparazione;
    }
    public int getTempoCottura() {
        return tempoCottura;
    }
    public void setTempoCottura(int tempoCottura) {
        this.tempoCottura = tempoCottura;
    }
    public int getPorzioni() {
        return porzioni;
    }
    public void setPorzioni(int porzioni) {
        this.porzioni = porzioni;
    }
    public int getValutazione() {
        return valutazione;
    }
    public void setValutazione(int valutazione) {
        this.valutazione = valutazione;
    }
    public Difficolta getDifficolta() {
        return difficolta;
    }
    public void setDifficolta(Difficolta difficolta) {
        this.difficolta = difficolta;
    }
    public CategoriaPiatto getCategoriaPiatto() {
        return categoriaPiatto;
    }
    public void setCategoriaPiatto(CategoriaPiatto categoriaPiatto) {
        this.categoriaPiatto = categoriaPiatto;
    }
    public List<IngredienteRicetta> getIngredienti() {
        return ingredienti;
    }
    public List<PassoPreparazione> getPassi() {
        return passi;
    }
    public void aggiungiIngrediente(IngredienteRicetta ingrediente) {
        this.ingredienti.add(ingrediente);
    }
    public void aggiungiPasso(PassoPreparazione passo) {
        this.passi.add(passo);
    }
    public double calcolaCalorie(){
        double totale=0;
        for(IngredienteRicetta ingrediente: ingredienti){
            totale+=ingrediente.calcolaCalorie();
        }
        return totale;
    }
    public List<IngredienteRicetta> scalaQuantita(int quantitaVoluta){
        double rapporto=(double)quantitaVoluta/porzioni; //cast per risolvere problema di prova
        List<IngredienteRicetta> risultato=new ArrayList<>();
        for(IngredienteRicetta ingrediente: ingredienti){
            risultato.add(new IngredienteRicetta(ingrediente.getIngrediente(), ingrediente.getQuantita()*rapporto));
        }
        return risultato;
    }
}
