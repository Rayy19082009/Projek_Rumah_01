import java.util.Scanner;

public class HitunganGajiKaryawan 
{
	public static void main(String[] args) 
	{
		Scanner input = new Scanner(System.in);

		System.out.print("Masukkan nama karyawan: ");
		String nama = input.nextLine();

		System.out.print("Status (1 = Menikah, 2 = Belum Menikah: ");
		int status = input.nextInt();

		int jumlahAnak = 0;
        	if (status == 1) {
            		System.out.print("Masukkan jumlah anak: ");
            		jumlahAnak = input.nextInt();
       		}
		 double gajiPokok = 1500000;
       		 double tunjanganIstri = 0;
       		 double tunjanganAnak = 0;
		
		if (status == 1) {
            		tunjanganIstri = 0.10 * gajiPokok;
            		int anakDiakui = Math.min(jumlahAnak, 3);
            		tunjanganAnak = anakDiakui * (0.05 * gajiPokok);
       		}

		double gajiBersih = gajiPokok + tunjanganIstri + tunjanganAnak;

			System.out.println("\n=== Data Gaji Karyawan ===");
        		System.out.println("Nama Karyawan   : " + nama);
        		System.out.println("Status          : " + (status == 1 ? "Menikah" : "Belum Menikah"));
       	 		System.out.println("Tunjangan Istri : Rp " + tunjanganIstri);
        		System.out.println("Tunjangan Anak  : Rp " + tunjanganAnak);
        		System.out.println("Gaji Bersih     : Rp " + gajiBersih);

        	input.close();
   	 }
}
