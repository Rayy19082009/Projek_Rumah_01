import java.util.Scanner;

public class GajiArraySimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ulangi;

        do {
            System.out.print("Masukkan jumlah karyawan: ");
            int n = sc.nextInt();
            sc.nextLine(); 

            String[] nama = new String[n];
            char[] gol = new char[n];
            String[] status = new String[n];
            int[] anak = new int[n];
            double[] gaber = new double[n];

           
            for (int i = 0; i < n; i++) {
                System.out.println("\nKaryawan ke-" + (i+1));
                System.out.print("Nama: ");
                nama[i] = sc.nextLine();
                System.out.print("Golongan (A/B/C): ");
                gol[i] = sc.nextLine().toUpperCase().charAt(0);
                System.out.print("Status (Nikah/Lajang): ");
                status[i] = sc.nextLine();
                System.out.print("Jumlah Anak: ");
                anak[i] = sc.nextInt();
                sc.nextLine(); 
                double gapok = (gol[i]=='A')?1000000:(gol[i]=='B')?750000:(gol[i]=='C')?500000:0;

                double tunjIS = status[i].equalsIgnoreCase("Nikah") ? 0.1*gapok : 0;
                int anakDiakui = status[i].equalsIgnoreCase("Nikah") ? Math.min(anak[i],4) : 0;
                double tunjAnak = 0.05 * gapok * anakDiakui;
                gaber[i] = gapok + tunjIS + tunjAnak;
     		}
	
            	System.out.println("\n==============================================");
            	System.out.printf("%-10s %-8s %-10s %-10s %-12s\n","Nama","Gol","Status","Anak","GABER");
            	System.out.println("----------------------------------------------");
            	for (int i = 0; i < n; i++) {
            	System.out.printf("%-10s %-8s %-10s %-10d Rp%-12.0f\n",
            	nama[i], gol[i], status[i], anak[i], gaber[i]);
            	}
            	System.out.println("==============================================");
            	System.out.print("\nApakah ingin mengulang? (ya/tidak): ");
            	ulangi = sc.nextLine();

        	} while (ulangi.equalsIgnoreCase("ya"));

        	System.out.println("Program selesai. Terima kasih!");
        	sc.close();
    	}
}
