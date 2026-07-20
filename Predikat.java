import java.util.Scanner;

public class Predikat 
{
	public static void main(String[] args) 
	{
		Scanner input = new Scanner(System.in);
		System.out.print("Masukkan Nilai Kamu: ");
		int nilai = input.nextInt();

		String predikat;
		switch(nilai / 20)
		{
		case 5:
     			if (nilai > 100)
			{
            			predikat = "Input salah";
            			break;
        		}
		case 4:
			predikat="A";
			break;
		case 3:
			predikat="B";
			break;
		case 2:
			predikat="C";
			break;
		case 1:
			predikat="D";
			break;
		case 0:
			predikat="E";
			break;
		default:
			predikat="Input salah";
			break;
		}
		System.out.println("Predikat: " + predikat);
	}
}