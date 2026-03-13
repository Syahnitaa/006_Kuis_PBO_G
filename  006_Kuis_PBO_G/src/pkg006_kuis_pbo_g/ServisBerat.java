/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg006_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
public class ServisBerat extends LayananServis implements LayananGaransi {
    private static final int TARIF_PER_JAM = 300000;

    public ServisBerat(String kodeServis, Kendaraan kendaraan, int jamKerja) throws DataTidakValidException {
        super(kodeServis, kendaraan, jamKerja);
    }

    @Override
    public String getBenefitGaransi() {
        return "Garansi Mesin 3 bulan";
    }

    @Override
    public double hitungTotalBiaya() {
        return jamKerja * TARIF_PER_JAM;
    }
}