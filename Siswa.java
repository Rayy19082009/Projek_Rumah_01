import java.util.Scanner;

public class Siswa 
{
	public static void main(String[] args)
	{
		Scanner input = new Scanner(System.in);
		System.out.print("Nama : ");
		String nama = input.nextLine();
		System.out.print("NIS : ");
		String nis = input.nextLine();
		System.out.print("Nilai : ");
		int nilai = input.nextInt();

		String predikat;
		{
			if (nilai >=80)
				predikat = "A";
					else if (nilai >=69)
						predikat = "B";
					else if (nilai >=56)
						predikat ="C";
					else if (nilai >=40)
						predikat ="D";
					else		
						predikat ="E";

			System.out.println("\nHasil ");
			System.out.println("Nama : " + nama);
			System.out.println("NIS : " + nis);
			System.out.println("Nilai : " + nilai);
			System.out.println("Predikat : " + predikat);
		}
	}
}
		
		
