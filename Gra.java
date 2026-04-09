package com.example.grykomputerowe;

public class Gra {
    private String nazwa;
    private int pegi;
    private String platforma;
    private boolean czyPrzemoc;
    private double cena;

    public Gra(String nazwa, int pegi, String platforma, boolean czyPrzemoc, double cena) {
        this.nazwa = nazwa;
        this.pegi = pegi;
        this.platforma = platforma;
        this.czyPrzemoc = czyPrzemoc;
        this.cena = cena;
    }

    @Override
    public String toString() {
        return
                 nazwa +"\n"+
                " od : " + pegi + " lat\n"+
                " platforma: " + platforma +"\n"+
                " przemoc: " + czyPrzemoc +"\n"+
                " cena: " + cena
                ;
    }
    public void zmniejszCene(){
        cena = cena * 0.9;
    }
}
