/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg006_kuis_pbo_g;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Lab Informatika
 */
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LayananServis[] antrean = new LayananServis[100];
        int jumlahSukses = 0;
        boolean isRunning = true;

        System.out.println("=========================================");
        System.out.println("   SISTEM KASIR BENGKEL OOP");
        System.out.println("=========================================");

        while (isRunning && jumlahSukses < 100) {
            System.out.println("\n--- Input Servis Ke-" + (jumlahSukses + 1) + " ---");

            try {
                System.out.print("Kode Servis (Awali 'SVC')        : ");
                String kodeServis = input.nextLine();

                System.out.print("Nomor Plat Kendaraan             : ");
                String nomorPlat = input.nextLine();

                System.out.print("Merk Kendaraan                   : ");
                String merk = input.nextLine();

                System.out.print("Model Kendaraan                  : ");
                String model = input.nextLine();

                System.out.print("Jam Kerja                        : ");
                int jamKerja = input.nextInt();

                System.out.print("Tipe Servis (1=Ringan, 2=Berat, 3=Darurat): ");
                int tipeServis = input.nextInt();
                input.nextLine();

                Kendaraan kendaraan = new Kendaraan(nomorPlat, merk, model);
                
                if (tipeServis == 1) {
                    antrean[jumlahSukses] = new ServisRingan(kodeServis, kendaraan, jamKerja);
                } else if (tipeServis == 2) {
                    antrean[jumlahSukses] = new ServisBerat(kodeServis, kendaraan, jamKerja);
                } else if (tipeServis == 3) {
                    antrean[jumlahSukses] = new ServisDarurat(kodeServis, kendaraan, jamKerja);
                } else {
                    throw new DataTidakValidException("Tipe servis tidak tersedia.");
                }

                jumlahSukses++;
                System.out.println("[SUKSES] Data servis berhasil dicatat.");

            } catch (DataTidakValidException e) {
                System.out.println("\n[ERROR VALIDASI] " + e.getMessage());
                
            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR SISTEM] Input jam kerja/tipe servis harus berupa angka!");
                input.nextLine(); 
                
            } catch (Exception e) {
                System.out.println("\n[FATAL] Kesalahan sistem tak terduga: " + e.getMessage());
                input.nextLine();
            }

            System.out.print("\nTambah data servis lain? (y/n): ");
            String jawaban = input.nextLine();
            if (jawaban.equalsIgnoreCase("n")) {
                isRunning = false;
            }
        }

        System.out.println("\n=========================================");
        System.out.println("     REKAPITULASI SERVIS BENGKEL       ");
        System.out.println("=========================================");

        if (jumlahSukses == 0) {
            System.out.println("Belum ada data servis yang dicatat.");
        } else {
            for (int i = 0; i < jumlahSukses; i++) {
                LayananServis s = antrean[i];

                System.out.println("Kode Servis      : " + s.getKodeServis());
                System.out.println("Detail Kendaraan : " + s.getKendaraan().getInfoKendaraan());
                System.out.println("Total Biaya      : Rp " + String.format("%,.0f", s.hitungTotalBiaya()));

                if (s instanceof LayananGaransi) {
                    LayananGaransi garansi = (LayananGaransi) s;
                    System.out.println("Benefit Garansi  : " + garansi.getBenefitGaransi());
                }
                System.out.println("-----------------------------------------");
            }
        }
        System.out.println("Sesi kasir diakhiri. Terima kasih!");
        input.close();
    }
}