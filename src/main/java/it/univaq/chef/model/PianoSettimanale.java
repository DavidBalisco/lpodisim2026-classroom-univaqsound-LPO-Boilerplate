package it.univaq.chef.model;

import it.univaq.chef.model.enums.GiornoSettimana;
import it.univaq.chef.model.enums.Pasto;

import java.time.LocalDate;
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
}
