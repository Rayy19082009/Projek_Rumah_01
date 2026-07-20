import java.util.Scanner;

	public class Tabel1 
	{
    		public static void main(String[] args) 
		{
		Scanner input = new Scanner (System.in);
        	for (int x = 1; x <= 4; x++) {
           	for (int y = 3; y <= 12; y += 3) {
                System.out.println(x + " x " + y + " = " + (x * y));
            }
        }
    }
}