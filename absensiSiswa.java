import java.util.Scanner;
import java.util.Arrays;

public class absensiSiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] namaSiswa = new String[100];
        String[] statusHadir = new String[100];
        int jumlahData = 0;

        int pilihan;
        do {
            System.out.println("\n=== MENU ABSENSI SISWA ===");
            System.out.println("1. Input Data Absensi");
            System.out.println("2. Edit Data Absensi");
            System.out.println("3. Laporan Data Absensi");
            System.out.println("4. Hapus Data Absensi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println(">> Input Data Absensi");
                    System.out.print("Masukkan jumlah siswa: ");
                    int jumlahSiswa = input.nextInt();
                    input.nextLine();

                    for (int i = 0; i < jumlahSiswa; i++) {
                        System.out.print("Nama siswa ke-" + (i+1) + ": ");
                        namaSiswa[jumlahData] = input.nextLine();

                        System.out.print("Status (Hadir/Sakit/Izin/Alpha): ");
                        statusHadir[jumlahData] = input.nextLine();

                        jumlahData++;
                    }
                    System.out.println("Data absensi berhasil disimpan!");
                    break;

                case 2:
                    System.out.println(">> Edit Data Absensi");
                    if (jumlahData == 0) {
                        System.out.println("Belum ada data absensi.");
                    } else {
                        System.out.println("Pilih jenis edit:");
                        System.out.println("1. Edit Nama Siswa");
                        System.out.println("2. Edit Status Absensi");
                        System.out.println("3. Edit Jumlah Siswa (input ulang semua)");
                        System.out.print("Pilihan: ");
                        int editPilihan = input.nextInt();
                        input.nextLine();

                        switch (editPilihan) {
                            case 1:
                                for (int i = 0; i < jumlahData; i++) {
                                    System.out.println((i+1) + ". " + namaSiswa[i] + " - " + statusHadir[i]);
                                }
                                System.out.print("Nomor siswa yang ingin diedit namanya: ");
                                int editNama = input.nextInt();
                                input.nextLine();
                                if (editNama > 0 && editNama <= jumlahData) {
                                    System.out.print("Masukkan nama baru: ");
                                    namaSiswa[editNama - 1] = input.nextLine();
                                    System.out.println("Nama berhasil diperbarui!");
                                }
                                break;

                            case 2:
                                for (int i = 0; i < jumlahData; i++) {
                                    System.out.println((i+1) + ". " + namaSiswa[i] + " - " + statusHadir[i]);
                                }
                                System.out.print("Nomor siswa yang ingin diedit statusnya: ");
                                int editStatus = input.nextInt();
                                input.nextLine();
                                if (editStatus > 0 && editStatus <= jumlahData) {
                                    System.out.print("Masukkan status baru (Hadir/Sakit/Izin/Alpha): ");
                                    statusHadir[editStatus - 1] = input.nextLine();
                                    System.out.println("Status berhasil diperbarui!");
                                }
                                break;

                            case 3:
                                System.out.print("Masukkan jumlah siswa baru: ");
                                jumlahData = 0;
                                int jumlahBaru = input.nextInt();
                                input.nextLine();
                                for (int i = 0; i < jumlahBaru; i++) {
                                    System.out.print("Nama siswa ke-" + (i+1) + ": ");
                                    namaSiswa[jumlahData] = input.nextLine();

                                    System.out.print("Status (Hadir/Sakit/Izin/Alpha): ");
                                    statusHadir[jumlahData] = input.nextLine();

                                    jumlahData++;
                                }
                                System.out.println("Data absensi berhasil diperbarui!");
                                break;
                        }
                    }
                    break;

                case 3:
                    System.out.println(">> Laporan Data Absensi");
                    if (jumlahData == 0) {
                        System.out.println("Belum ada data absensi.");
                    } else {
                        System.out.println("Pilih jenis laporan:");
                        System.out.println("1. Sesuai input");
                        System.out.println("2. Urut Ascending (A-Z)");
                        System.out.println("3. Urut Descending (Z-A)");
                        System.out.print("Pilihan: ");
                        int laporanPilihan = input.nextInt();
                        input.nextLine();

                        String[][] data = new String[jumlahData][2];
                        for (int i = 0; i < jumlahData; i++) {
                            data[i][0] = namaSiswa[i];
                            data[i][1] = statusHadir[i];
                        }

                        if (laporanPilihan == 1) {
                            for (int i = 0; i < jumlahData; i++) {
                                System.out.println((i+1) + ". " + namaSiswa[i] + " - " + statusHadir[i]);
                            }
                        } else {
                            Arrays.sort(data, (a, b) -> a[0].compareToIgnoreCase(b[0]));
                            if (laporanPilihan == 2) {
                                for (int i = 0; i < jumlahData; i++) {
                                    System.out.println((i+1) + ". " + data[i][0] + " - " + data[i][1]);
                                }
                            } else if (laporanPilihan == 3) {
                                for (int i = jumlahData - 1; i >= 0; i--) {
                                    System.out.println((jumlahData - i) + ". " + data[i][0] + " - " + data[i][1]);
                                }
                            }
                        }
                    }
                    break;

                case 4:
                    System.out.println(">> Hapus Data Absensi");
                    if (jumlahData == 0) {
                        System.out.println("Belum ada data.");
                    } else {
                        System.out.println("1. Hapus satu siswa");
                        System.out.println("2. Hapus semua data");
                        System.out.print("Pilihan: ");
                        int hapusPilihan = input.nextInt();
                        input.nextLine();

                        if (hapusPilihan == 1) {
                            for (int i = 0; i < jumlahData; i++) {
                                System.out.println((i+1) + ". " + namaSiswa[i] + " - " + statusHadir[i]);
                            }
                            System.out.print("Nomor siswa yang ingin dihapus: ");
                            int hapusIndex = input.nextInt();
                            input.nextLine();
                            if (hapusIndex > 0 && hapusIndex <= jumlahData) {
                                for (int i = hapusIndex - 1; i < jumlahData - 1; i++) {
                                    namaSiswa[i] = namaSiswa[i+1];
                                    statusHadir[i] = statusHadir[i+1];
                                }
                                jumlahData--;
                                System.out.println("Data siswa berhasil dihapus!");
                            }
                        } else if (hapusPilihan == 2) {
                            jumlahData = 0;
                            System.out.println("Semua data berhasil dihapus!");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
            }
        } while (pilihan != 5);

        input.close();
    }
}