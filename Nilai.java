import java.util.Scanner;

public class Nilai {
    public static void main(String[] args) {

	Scanner input = new Scanner(System.in);
	System.out.print("Masukan Nilai Peserta: ");
	double nilai = input.nextDouble();
	{
	if (nilai >=60 && nilai<=100) 
		System.out.println("Nilai = " + nilai +"lulus ujian");
	else if (nilai >=100)
		System.out.println("Nilai = " + nilai + "nilai kamu salah");
	
	else
		System.out.println("Nilai = " + nilai + "Tidak Lulus");
		}
		
	}
}