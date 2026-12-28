package it.univaq.chef.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ListaSpesa {
    private List<VoceSpesa> voci;
    private LocalDate settimana;
    public LocalDate dataCreazione;

    public ListaSpesa(LocalDate settimana){
        this.settimana = settimana;
        this.dataCreazione = LocalDate.now();
        this.voci = new ArrayList<>();
    }
    public List<VoceSpesa> getVoci() {
        return voci;
    }
    public void setVoci(List<VoceSpesa> voci) {
        this.voci = voci;
    }
    public LocalDate getSettimana() {
        return settimana;
    }
    public void setSettimana(LocalDate settimana) {
        this.settimana = settimana;
    }
    public LocalDate getDataCreazione() {
        return dataCreazione;
    }
    public void aggiungiVoce(VoceSpesa voce){
        this.voci.add(voce);
    }
}
