import java.util.Scanner;

public class Diskon
{
	public static void main(String[] args)
	{
		Scanner input = new Scanner(System.in);
		System.out.print("Masukkan jumlah pembelian Kamu: ");
		int pembelian = input.nextInt();
		{
			if (pembelian >=100)
				System.out.println("Selamat anda mendapatkan diskon sebesar = 20%");
				else
					System.out.println("Selamat anda mendapatkan diskon sebesar = 5%");
		}
	}	
}