package it.univaq.chef.model;

import it.univaq.chef.model.enums.Allergene;
import it.univaq.chef.model.enums.CategoriaMerceologica;
import it.univaq.chef.model.enums.UnitaMisura;

import java.util.Set;
import java.util.HashSet;

public class Ingrediente implements Entita{
    private int id;
    private String nome;
    private UnitaMisura unitaMisura;
    private double calorieUnita;
    private CategoriaMerceologica categoria;
    private Set<Allergene> allergeni;

    public Ingrediente(String nome, UnitaMisura unitaMisura, double calorieUnita, CategoriaMerceologica categoria){
        this.nome = nome;
        this.unitaMisura = unitaMisura;
        this.calorieUnita = calorieUnita;
        this.categoria = categoria;
        this.allergeni =new HashSet<>();
    }
    @Override
    public int getId(){
        return id;
    }
    @Override
    public void setId(int id){
        this.id = id;
    }
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public UnitaMisura getUnitaMisura(){
        return unitaMisura;
    }
    public void setUnitaMisura(UnitaMisura unitaMisura){
        this.unitaMisura = unitaMisura;
    }
    public double getCalorieUnita(){
        return calorieUnita;
    }
    public void setCalorieUnita(int calorieUnita){
        this.calorieUnita = calorieUnita;
    }
    public CategoriaMerceologica getCategoria(){
        return categoria;
    }
    public void setCategoria(CategoriaMerceologica categoria){
        this.categoria = categoria;
    }
    public Set<Allergene> getAllergeni(){
        return allergeni;
    }
    public void aggiungiAllergene(Allergene allergene){
        this.allergeni.add(allergene);
    }
    public double calcolaCalorie(double quantita){
        return calorieUnita*quantita;
    }
}
