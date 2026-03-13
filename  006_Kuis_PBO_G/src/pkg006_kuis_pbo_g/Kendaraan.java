/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg006_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
public class Kendaraan {
    private String nomorPlat;
    private String merk;
    private String model;

    public Kendaraan(String nomorPlat, String merk, String model) {
        this.nomorPlat = nomorPlat;
        this.merk = merk;
        this.model = model;
    }

    public String getInfoKendaraan() {
        return nomorPlat + " - " + merk + " " + model;
    }
    
    public String getNomorPlat() {
        return nomorPlat;
    }
    
    public String getMerk() {
        return merk;
    }
    
    public String getModel() {
        return model;
    }
}