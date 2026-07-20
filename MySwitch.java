import java.util.Scanner;

public class MySwitch
{
    public static void main(String[] z)
    {
        Scanner input = new Scanner(System.in);
	System.out.println("Masukan Nilai Kamu: ");
	int nilai = input.nextInt(); 
        String predikat;
	switch (nilai / 20)
        {
	case 5:
		if (nilai > 100) {
            		predikat = "Input salah";
            		break;
        	}
       case 4:
             	predikat = "Sangat Memuaskan";
                break;

        case 3:
                predikat = "Memuaskan";
                break;

        case 2:
                predikat = "Cukup Memuaskan";
                break;

        case 1:
                predikat = "Kurang Memuaskan";
                break;

        case  0:
                predikat = "Gagal";
                break;

            default :
                predikat = "Nilai Kamu Salah";
                break;
        }

        System.out.println(predikat);
    }
}