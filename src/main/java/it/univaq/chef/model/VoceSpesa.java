package it.univaq.chef.model;

public class VoceSpesa {
    private Ingrediente ingrediente;
    private double quantita;
    private boolean acquistata;

    public VoceSpesa(Ingrediente ingrediente, double quantita) {
        this.ingrediente = ingrediente;
        this.quantita = quantita;
        this.acquistata = false;
    }
    public Ingrediente getIngrediente() {
        return ingrediente;
    }
    public void setIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
    }
    public double getQuantita() {
        return quantita;
    }
    public void setQuantita(double quantita) {
        this.quantita = quantita;
    }
    public boolean isAcquistata() {
        return acquistata;
    }
    public void setAcquistata(boolean acquistata) {
        this.acquistata = acquistata;
    }
}
