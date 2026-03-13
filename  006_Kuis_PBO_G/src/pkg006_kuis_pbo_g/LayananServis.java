/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg006_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
public abstract class LayananServis {
    protected String kodeServis;
    protected Kendaraan kendaraan;
    protected int jamKerja;

    public LayananServis(String kodeServis, Kendaraan kendaraan, int jamKerja) throws DataTidakValidException {
        // Validasi Aturan 5
        if (jamKerja <= 0) {
            throw new DataTidakValidException("Jam kerja harus lebih dari 0.");
        }
        if (!kodeServis.startsWith("SVC")) {
            throw new DataTidakValidException("Kode servis wajib diawali 'SVC'.");
        }
        
        this.kodeServis = kodeServis;
        this.kendaraan = kendaraan;
        this.jamKerja = jamKerja;
    }

    public abstract double hitungTotalBiaya();

    public String getKodeServis() {
        return kodeServis;
    }
    
    public Kendaraan getKendaraan() {
        return kendaraan;
    }
    
    public int getJamKerja() {
        return jamKerja;
    }
}