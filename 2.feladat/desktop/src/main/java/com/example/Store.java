package com.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Store {

    private final ObservableList<Price> lista = FXCollections.observableArrayList();

    public Store() {
        beolvasCSV();
    }

    public ObservableList<Price> getLista() {
        return lista;
    }

    private void beolvasCSV() {
        try {
            InputStream is = getClass().getResourceAsStream("/com/example/chef_koltsegek_2025.csv");
            BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));

            String sor;
            br.readLine(); 

            while ((sor = br.readLine()) != null) {
                String[] m = sor.split(";");
                int id = Integer.parseInt(m[0]);
                String name = m[1];
                String datum = m[2];
                String kat = m[3];
                double osszeg = Double.parseDouble(m[4]);
                String megj = m[5];

                lista.add(new Price(id, name, datum, kat, osszeg, megj));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
