package com.example;

public class Price {

    private int id;
    private String chefname;
    private String datum;
    private String kategoria;
    private double osszeg;
    private String megjegyzes;

    public Price(int id, String chefname, String datum, String kategoria, double osszeg, String megjegyzes) {
        this.id = id;
        this.chefname = chefname;
        this.datum = datum;
        this.kategoria = kategoria;
        this.osszeg = osszeg;
        this.megjegyzes = megjegyzes;
    }

    public int getId() { return id; }
    public String getChefname() { return chefname; }
    public String getDatum() { return datum; }
    public String getKategoria() { return kategoria; }
    public double getOsszeg() { return osszeg; }
    public String getMegjegyzes() { return megjegyzes; }
}
