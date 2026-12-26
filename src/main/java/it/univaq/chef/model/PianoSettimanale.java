package it.univaq.chef.model;

import it.univaq.chef.model.enums.GiornoSettimana;
import it.univaq.chef.model.enums.Pasto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PianoSettimanale {
    private String nome;
    private LocalDate dataInizio;
    private Map<GiornoSettimana, Map<Pasto, List<RicettaBase>>> giorni; // per ogni giorno della settimana e per ogni pasto, una o più ricette

    public PianoSettimanale(String nome, LocalDate dataInizio) {
        this.nome = nome;
        this.dataInizio = dataInizio;
        this.giorni = new HashMap<>();
        for(GiornoSettimana g : GiornoSettimana.values()) {
            Map<Pasto, List<RicettaBase>> pasti = new HashMap<>();
            for(Pasto p : Pasto.values()) {
                pasti.put(p, new ArrayList<>());
            }
            this.giorni.put(g, pasti);
        }
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public LocalDate getDataInizio() {
        return dataInizio;
    }
    public void setDataInizio(LocalDate dataInizio) {
        this.dataInizio = dataInizio;
    }
    public void aggiungiRicetta(GiornoSettimana giorno, Pasto pasto, RicettaBase ricetta){
        giorni.get(giorno).get(pasto).add(ricetta);
    }
    public void rimuoviRicetta(GiornoSettimana giorno, Pasto pasto, RicettaBase ricetta){
        giorni.get(giorno).get(pasto).remove(ricetta);
    }
    public List<RicettaBase> getRicetta(GiornoSettimana giorno, Pasto pasto){
        return giorni.get(giorno).get(pasto);
    }
    public double calcCalPastoGiorno(GiornoSettimana giorno, Pasto pasto){ //per calcolare le calorie di un pasto in un giorno
        double calorie=0;
        for(RicettaBase r : giorni.get(giorno).get(pasto)){
            calorie+=r.calcolaCalorie();
        }
        return calorie;
    }
    public double calcCalGiorno(GiornoSettimana giorno){ //per calcolare le calorie dei pasti in un giorno
        double calorie=0;
        for(Pasto p : Pasto.values()){
            calorie+=calcCalGiorno(giorno, p);
        }
        return calorie;
    }
    public double calcCalPasto(Pasto pasto){ //per calcolare le calorie del pasto nei vari giorni
        double calorie=0;
        for(GiornoSettimana g : GiornoSettimana.values()){
            calorie+=calcCalPastoGiorno(g, pasto);
        }
        return calorie;
    }
}
