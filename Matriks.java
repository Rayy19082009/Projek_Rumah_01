import java.util.Scanner;

public class Matriks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Deklarasi matriks ordo 2
        int[][] A = new int[2][2];
        int[][] B = new int[2][2];
        int[][] C = new int[2][2];

        // Input matriks A
        System.out.println("Masukkan elemen matriks A (2x2):");
        for(int i=0; i<2; i++){
            for(int j=0; j<2; j++){
                A[i][j] = input.nextInt();
            }
        }

        // Input matriks B
        System.out.println("Masukkan elemen matriks B (2x2):");
        for(int i=0; i<2; i++){
            for(int j=0; j<2; j++){
                B[i][j] = input.nextInt();
            }
        }

        // Pilihan operasi
        System.out.println("Pilih operasi:");
        System.out.println("1. Penjumlahan");
        System.out.println("2. Pengurangan");
        System.out.println("3. Perkalian");
        int pilihan = input.nextInt();

        switch(pilihan){
            case 1: // Penjumlahan
                for(int i=0; i<2; i++){
                    for(int j=0; j<2; j++){
                        C[i][j] = A[i][j] + B[i][j];
                    }
                }
                System.out.println("Hasil Penjumlahan:");
                break;

            case 2: // Pengurangan
                for(int i=0; i<2; i++){
                    for(int j=0; j<2; j++){
                        C[i][j] = A[i][j] - B[i][j];
                    }
                }
                System.out.println("Hasil Pengurangan:");
                break;

            case 3: // Perkalian
                for(int i=0; i<2; i++){
                    for(int j=0; j<2; j++){
                        C[i][j] = 0;
                        for(int k=0; k<2; k++){
                            C[i][j] += A[i][k] * B[k][j];
                        }
                    }
                }
                System.out.println("Hasil Perkalian:");
                break;

            default:
                System.out.println("Pilihan tidak valid");
                return;
        }

        // Output hasil
        for(int i=0; i<2; i++){
            for(int j=0; j<2; j++){
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
}