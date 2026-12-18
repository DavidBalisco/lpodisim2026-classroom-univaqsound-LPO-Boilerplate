package it.univaq.chef.model;

public class IngredienteRicetta {
    private Ingrediente ingrediente;
    private double quantita;
// ingrediente di una ricetta con la realtiva quantità
    public  IngredienteRicetta(Ingrediente ingrediente, double quantita){
        this.ingrediente = ingrediente;
        this.quantita = quantita;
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
    public double calcolaCalorie(){
        return ingrediente.calcolaCalorie(quantita);
    }
}
