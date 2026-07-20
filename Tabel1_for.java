public class Tabel1_for {
    public static void main(String[] args) {
        int angka = 5; // Angka yang ingin dibuat tabelnya

        System.out.println("=============================");
        System.out.println("  Tabel Perkalian " + angka + " (for)");
        System.out.println("=============================");

        for (int i = 1; i <= 10; i++) {
            System.out.println(angka + " x " + i + " = " + (angka * i));
        }

        System.out.println("=============================");
    }
}
