import java.util.Scanner;

public class PenjualanAkunGame {
    static String[] namaAkun = new String[100];
    static int[] levelAkun = new int[100];
    static double[] hargaAkun = new double[100];
    static int[] stokAkun = new int[100];
    static int totalData = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU PENJUALAN AKUN GAME ===");
            System.out.println("1. Input Data");
            System.out.println("2. Tambah Data");
            System.out.println("3. Edit Data");
            System.out.println("4. Hapus Data");
            System.out.println("5. Laporan (Ascending)");
            System.out.println("6. Laporan (Descending)");
            System.out.println("7. Keluar");
            System.out.print("Pilih menu: ");

            try {
                pilihan = input.nextInt();
                switch (pilihan) {
                    case 1: inputData(input); break;
                    case 2: tambahData(input); break;
                    case 3: editData(input); break;
                    case 4: hapusData(input); break;
                    case 5: laporanAscending(); break;
                    case 6: laporanDescending(); break;
                    case 7: System.out.println("Program selesai."); break;
                    default: System.out.println("Pilihan tidak valid!");
                }
            } catch (Exception e) {
                System.out.println("Error: Input harus berupa angka!");
                input.nextLine(); // clear buffer
                pilihan = 0;
            }
        } while (pilihan != 7);
    }

    // Input Data Awal
    static void inputData(Scanner input) {
        System.out.print("Masukkan jumlah data: ");
        int n = input.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nama Akun: ");
            namaAkun[totalData] = input.next();
            System.out.print("Level Akun: ");
            levelAkun[totalData] = input.nextInt();
            System.out.print("Harga Jual: ");
            hargaAkun[totalData] = input.nextDouble();
            System.out.print("Stok Akun: ");
            stokAkun[totalData] = input.nextInt();
            totalData++;
        }
    }

    // Tambah Data
    static void tambahData(Scanner input) {
        System.out.print("Nama Akun: ");
        namaAkun[totalData] = input.next();
        System.out.print("Level Akun: ");
        levelAkun[totalData] = input.nextInt();
        System.out.print("Harga Jual: ");
        hargaAkun[totalData] = input.nextDouble();
        System.out.print("Stok Akun: ");
        stokAkun[totalData] = input.nextInt();
        totalData++;
    }

    // Edit Data
    static void editData(Scanner input) {
        System.out.print("Masukkan index data yang ingin diedit: ");
        int idx = input.nextInt();
        if (idx >= 0 && idx < totalData) {
            System.out.print("Nama Akun baru: ");
            namaAkun[idx] = input.next();
            System.out.print("Level baru: ");
            levelAkun[idx] = input.nextInt();
            System.out.print("Harga baru: ");
            hargaAkun[idx] = input.nextDouble();
            System.out.print("Stok baru: ");
            stokAkun[idx] = input.nextInt();
        } else {
            System.out.println("Data tidak ditemukan!");
        }
    }

    // Hapus Data
    static void hapusData(Scanner input) {
        System.out.print("Masukkan index data yang ingin dihapus: ");
        int idx = input.nextInt();
        if (idx >= 0 && idx < totalData) {
            for (int i = idx; i < totalData - 1; i++) {
                namaAkun[i] = namaAkun[i + 1];
                levelAkun[i] = levelAkun[i + 1];
                hargaAkun[i] = hargaAkun[i + 1];
                stokAkun[i] = stokAkun[i + 1];
            }
            totalData--;
            System.out.println("Data berhasil dihapus.");
        } else {
            System.out.println("Data tidak ditemukan!");
        }
    }

    // Laporan Ascending
    static void laporanAscending() {
        sortData(true);
        tampilkanLaporan();
    }

    // Laporan Descending
    static void laporanDescending() {
        sortData(false);
        tampilkanLaporan();
    }

    // Sorting berdasarkan total nilai penjualan (harga * stok)
    static void sortData(boolean ascending) {
        for (int i = 0; i < totalData - 1; i++) {
            for (int j = i + 1; j < totalData; j++) {
                double totalI = stokAkun[i] * hargaAkun[i];
                double totalJ = stokAkun[j] * hargaAkun[j];
                if ((ascending && totalI > totalJ) || (!ascending && totalI < totalJ)) {
                    // swap
                    String tempNama = namaAkun[i];
                    int tempLevel = levelAkun[i];
                    double tempHarga = hargaAkun[i];
                    int tempStok = stokAkun[i];

                    namaAkun[i] = namaAkun[j];
                    levelAkun[i] = levelAkun[j];
                    hargaAkun[i] = hargaAkun[j];
                    stokAkun[i] = stokAkun[j];

                    namaAkun[j] = tempNama;
                    levelAkun[j] = tempLevel;
                    hargaAkun[j] = tempHarga;
                    stokAkun[j] = tempStok;
                }
            }
        }
    }

    // Tampilkan laporan
    static void tampilkanLaporan() {
        System.out.println("\n=== LAPORAN PENJUALAN AKUN GAME ===");
        System.out.printf("%-10s %-10s %-10s %-10s %-10s\n", "Akun", "Level", "Harga", "Stok", "Total");
        for (int i = 0; i < totalData; i++) {
            double total = stokAkun[i] * hargaAkun[i];
            System.out.printf("%-10s %-10d %-10.2f %-10d %-10.2f\n",
                    namaAkun[i], levelAkun[i], hargaAkun[i], stokAkun[i], total);
        }
    }
}
