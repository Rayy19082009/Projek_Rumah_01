import java.util.Scanner;

public class GajiKaryawan {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String ulangi;

        // Loop utama - program akan diulang jika user menjawab "ya"
        do {
            System.out.print("Masukkan jumlah karyawan: ");
            int n = sc.nextInt();

            // ---------- DEKLARASI ARRAY ----------
            String[] nama      = new String[n];  // array nama karyawan
            char[]   gol       = new char[n];    // array golongan (A/B/C)
            String[] status    = new String[n];  // array status (Menikah/Lajang)
            int[]    jmlAnak   = new int[n];     // array jumlah anak
            double[] gapok     = new double[n];  // array gaji pokok
            double[] tunjIS    = new double[n];  // array tunjangan istri/suami
            double[] tunjAnak  = new double[n];  // array tunjangan anak
            double[] gaber     = new double[n];  // array gaji bersih

            // ---------- INPUT DATA ----------
            for (int i = 0; i < n; i++) {
                sc.nextLine(); // bersihkan buffer
                System.out.println("\n=== Input Karyawan ke-" + (i + 1) + " ===");
                System.out.print("Nama             : "); nama[i]    = sc.nextLine();
                System.out.print("Golongan (A/B/C) : "); gol[i]     = sc.nextLine().toUpperCase().trim().charAt(0);
                System.out.print("Status (Menikah/Lajang): "); status[i] = sc.nextLine().trim();
                System.out.print("Jumlah Anak      : "); jmlAnak[i] = sc.nextInt();
            }

            // ---------- PROSES PERHITUNGAN ----------
            for (int i = 0; i < n; i++) {

                // 1. Tentukan Gapok berdasarkan golongan
                if      (gol[i] == 'A') gapok[i] = 1000000;
                else if (gol[i] == 'B') gapok[i] =  750000;
                else if (gol[i] == 'C') gapok[i] =  500000;
                else                    gapok[i] =       0;

                // 2. Tunjangan Istri/Suami = 10% gapok (hanya jika menikah)
                if (status[i].equalsIgnoreCase("Menikah"))
                    tunjIS[i] = 0.10 * gapok[i];
                else
                    tunjIS[i] = 0;

                // 3. Tunjangan Anak = 5% x gapok x jumlah anak (maksimal 4 anak)
                if (status[i].equalsIgnoreCase("Menikah")) {
                    int anakDiakui = Math.min(jmlAnak[i], 4); // maksimal 4
                    tunjAnak[i] = 0.05 * gapok[i] * anakDiakui;
                } else {
                    tunjAnak[i] = 0;
                }

                // 4. GABER = Gapok + Tunjangan Istri/Suami + Tunjangan Anak
                gaber[i] = gapok[i] + tunjIS[i] + tunjAnak[i];
            }

            // ---------- OUTPUT MENDATAR ----------
            System.out.println("\n============================================================");
            System.out.println("       HASIL DATA GAJI KARYAWAN CV. RPL");
            System.out.println("============================================================");

            // Baris 1 - Nama
            System.out.printf("%-22s", "Nama");
            for (int i = 0; i < n; i++) System.out.printf("%-16s", nama[i]);
            System.out.println();

            // Baris 2 - Golongan
            System.out.printf("%-22s", "Golongan");
            for (int i = 0; i < n; i++) System.out.printf("%-16s", gol[i]);
            System.out.println();

            // Baris 3 - Status
            System.out.printf("%-22s", "Status");
            for (int i = 0; i < n; i++) System.out.printf("%-16s", status[i]);
            System.out.println();

            // Baris 4 - Jumlah Anak
            System.out.printf("%-22s", "Jumlah Anak");
            for (int i = 0; i < n; i++) System.out.printf("%-16d", jmlAnak[i]);
            System.out.println();

            System.out.println("------------------------------------------------------------");

            // Baris 5 - Gapok
            System.out.printf("%-22s", "Gapok (Rp)");
            for (int i = 0; i < n; i++) System.out.printf("%-16.0f", gapok[i]);
            System.out.println();

            // Baris 6 - Tunjangan Istri/Suami
            System.out.printf("%-22s", "Tunj. Istri/Suami (Rp)");
            for (int i = 0; i < n; i++) System.out.printf("%-16.0f", tunjIS[i]);
            System.out.println();

            // Baris 7 - Tunjangan Anak
            System.out.printf("%-22s", "Tunj. Anak (Rp)");
            for (int i = 0; i < n; i++) System.out.printf("%-16.0f", tunjAnak[i]);
            System.out.println();

            System.out.println("------------------------------------------------------------");

            // Baris 8 - GABER
            System.out.printf("%-22s", "GABER (Rp)");
            for (int i = 0; i < n; i++) System.out.printf("%-16.0f", gaber[i]);
            System.out.println();

            System.out.println("============================================================");

            // ---------- PERTANYAAN ULANGI ----------
            sc.nextLine(); // bersihkan buffer
            System.out.print("\nApakah Anda ingin mengulang program? (ya/tidak): ");
            ulangi = sc.nextLine().trim().toLowerCase();

        } while (ulangi.equals("ya")); // ulangi jika jawaban "ya"

        System.out.println("\nProgram selesai. Terima kasih!");
        sc.close();
    }
}