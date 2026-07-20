class Mobil {
	String merk;
    	String warna;
    	int tahun;
    	int kecepatan;

        Mobil(String merk, String warna, int tahun) {
        this.merk = merk;
        this.warna = warna;
        this.tahun = tahun;
        this.kecepatan = 0; // default kecepatan awal
    }

       void nyalakanMesin() {
        System.out.println("Mesin mobil " + merk + " dinyalakan.");
    }

    	void gas(int tambahKecepatan) {
        kecepatan += tambahKecepatan;
        System.out.println("Mobil " + merk + " melaju dengan kecepatan " + kecepatan + " km/jam.");
    }

    	void rem(int kurangiKecepatan) {
        kecepatan -= kurangiKecepatan;
        if (kecepatan < 0) kecepatan = 0;
        System.out.println("Mobil " + merk + " melambat, kecepatan sekarang " + kecepatan + " km/jam.");
    }
}

	public class Main {
   	public static void main(String[] args) {
        Mobil mobil1 = new Mobil("Toyota", "Hitam", 2022);

        mobil1.nyalakanMesin();
        mobil1.gas(40);
        mobil1.gas(20);
        mobil1.rem(30);
    	}
}
