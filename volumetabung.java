import java.util.Scanner;

public class volumetabung {

    // Fungsi untuk menghitung volume tabung
    static double hitungVolume(double r, double t) {
        double volume = Math.PI * r * r * t; // rumus: π × r² × t
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Menghitung Volume Tabung ===");

        System.out.print("Masukkan jari-jari tabung (cm): ");
        double jariJari = input.nextDouble();

        System.out.print("Masukkan tinggi tabung (cm): ");
        double tinggi = input.nextDouble();

        // Memanggil fungsi hitungVolume dan menyimpan hasilnya
        double volume = hitungVolume(jariJari, tinggi);

        System.out.println("Volume tabung adalah: " + volume + " cm³");

        input.close();
    }
}
