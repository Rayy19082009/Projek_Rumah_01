import java.util.Scanner;

public class While {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String jawab;

        	do {

            	System.out.print("\nMasukan bilangan awal: ");
            	int awal = input.nextInt();
            	System.out.print("\nMasukan bilangan akhir: ");
            	int akhir = input.nextInt();

            	if (awal >= akhir) {
            	System.out.println("\nBilangan awal harus lebih kecil dari bilangan akhir!");
            	} else {
            	while (awal <= akhir) {
            	if (awal % 2 == 0) {

            	System.out.print(awal + " Bilangan Genap");
            	} else {
            	System.out.print(awal + " Bilangan Ganjil");
            	}

           	if (isPrima(awal)) {
           	System.out.println(" dan Prima");
            	} else {
           	System.out.println(" dan Bukan Prima");
            	}

            awal++;
          }
      	  }

            	input.nextLine(); // membersihkan buffer
            	System.out.print("\nApakah Anda ingin mengulanginya (y/n): ");
            	jawab = input.nextLine();

      		} while (jawab.equalsIgnoreCase("y"));
      		input.close();
   	 }

  		public static boolean isPrima(int n) {
        	if (n <= 1) return false;
        	for (int i = 2; i <= Math.sqrt(n); i++) {
            	if (n % i == 0) return false;
        	}
        	return true;
    	}
}