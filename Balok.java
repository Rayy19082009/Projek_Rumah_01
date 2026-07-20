
	System.out.print("Masukan Panjang: ");
	double Panjang = input.nextDouble();
	System.out.print("Masukan Lebar: ");
	double Lebar = input.nextDouble();
	System.out.print("Masukan Tinggi: ");
	double Tinggi = input.nextDouble();
	double volume = Panjang * Lebar * Tinggi;
	double luasPermukaan = 2 * (Panjang*Lebar+Panjang*Tinggi+Lebar*Tinggi);
	System.out.println("Volume balok = " + volume);
	System.out.println("Luas Permukaan Balok = " + luasPermukaan);
	 }
}


