package it.univaq.chef.model;

public class PassoPreparazione {
    private int n; //numero del passo della preparazione
    private String descrizione;
    private int tempoStimato;

    public PassoPreparazione(int n, String descrizione, int tempoStimato) {
        this.n = n;
        this.descrizione = descrizione;
    }
    public int getN() {
        return n;
    }
    public void setN(int n) {
        this.n = n;
    }
    public String getDescrizione() {
        return descrizione;
    }
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }
    public int getTempoStimato() {
        return tempoStimato;
    }
    public void setTempoStimato(int tempoStimato) {
        this.tempoStimato = tempoStimato;
    }
}
