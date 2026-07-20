import java.util.Scanner;

public class InputArray
{
    public static void main(String[] p) 
	{
        	Scanner input = new Scanner (System.in);
		System.out.println("Masukan length Array");
		int length = input.nextInt();

        	int[] angka = new int [length];
        	for (int x = 0; x < angka.length; x++) {
       	 	System.out.println("Masukan nilai untuk angka[" + x + "]: ");
		angka[x] = input.nextInt();

		}

		System.out.println("\nIsi array:");
		for (int x = 0; x < angka.length; x++) {
		System.out.println("angka[" + x + "]: " + angka[x]);	
		
        	}
    	}
	
}