public class Tabel2 {
    public static void main(String[] args) {
        int x = 1;
        while (x <= 4) {
            int y = 12;
            while (y >= 3) {
                System.out.println(x + " x " + y + " = " + (x * y));
                y -= 3;
            }
            x++;
        }
    }
}