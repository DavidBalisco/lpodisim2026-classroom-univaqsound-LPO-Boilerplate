package it.univaq.chef.model;

public class IngredienteRicetta {
    private Ingrediente ingrediente;
    private int quantita;
// ingrediente di una ricetta con la realtiva quantità
    public  IngredienteRicetta(Ingrediente ingrediente, int quantita){
        this.ingrediente = ingrediente;
        this.quantita = quantita;
    }
    public Ingrediente getIngrediente() {
        return ingrediente;
    }
    public void setIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
    }
    public int getQuantita() {
        return quantita;
    }
    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }
    public double calcolaCalorie(){
        return ingrediente.calcolaCalorie(quantita);
    }
}
