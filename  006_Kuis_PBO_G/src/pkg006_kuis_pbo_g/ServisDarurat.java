/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg006_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
public class ServisDarurat extends LayananServis implements LayananGaransi {
    private static final int TARIF_PER_JAM = 500000;

    public ServisDarurat(String kodeServis, Kendaraan kendaraan, int jamKerja) throws DataTidakValidException {
        super(kodeServis, kendaraan, jamKerja);
    }

    @Override
    public String getBenefitGaransi() {
        return "Garansi perbaikan & Towing Gratis 24 jam";
    }

    @Override
    public double hitungTotalBiaya() {
        return jamKerja * TARIF_PER_JAM;
    }
}