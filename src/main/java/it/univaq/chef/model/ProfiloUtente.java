package it.univaq.chef.model;

import it.univaq.chef.model.enums.Allergene;
import it.univaq.chef.model.enums.TipoDieta;

import java.util.HashSet;
import java.util.Set;

public class ProfiloUtente {
    private Set<Allergene> allergeni;
    private TipoDieta dieta;
    private int numPersone;

    public ProfiloUtente(){
        this.allergeni = new HashSet<>();
        this.dieta = TipoDieta.ONNIVORA;
        this.numPersone = 1;
    }
    public Set<Allergene> getAllergeni() {
        return allergeni;
    }
    public void setAllergeni(Set<Allergene> allergeni) {
        this.allergeni = allergeni;
    }
    public void aggiungiAllergene(Allergene allergene){
        this.allergeni.add(allergene);
    }
    public TipoDieta getDieta() {
        return dieta;
    }
    public void setDieta(TipoDieta dieta) {
        this.dieta = dieta;
    }
    public int getNumPersone() {
        return numPersone;
    }
    public void setNumPersone(int numPersone) {
        this.numPersone = numPersone;
    }
}
