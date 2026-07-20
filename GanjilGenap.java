import java.util.Scanner;

public class GanjilGenap
{
	public static void main(String[] args)
	{
		Scanner input = new Scanner (System.in);

		System.out.print("Masukan bilangan awal: ");
		int awal = input.nextInt();
		System.out.print("masukan bilangan akhir: ");
		int akhir = input.nextInt();

		for (int i = awal; i <=akhir; i++) {
		if (i % 2 == 0) {
		System.out.println(i + " Bilangan Genap");
		}
		else {
		System.out.println(i + " Bilangan Ganjil");
		}
		}
	}	
}
