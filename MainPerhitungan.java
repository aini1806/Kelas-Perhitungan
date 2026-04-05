import java.util.Scanner;

public class MainPerhitungan {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //static
        System.out.print("masukkan nilai 1 : "); 
        int nil1 = in.nextInt();
        System.out.print("masukkan nilai 2 : ");
        int nil2 = in.nextInt();
        Perhitungan.hitungPenjumlahan(nil1, nil2);

        System.out.print("masukkan nilai 1 : ");
        nil1 = in.nextInt();
        System.out.print("masukkan nilai 2 : ");
        nil2 = in.nextInt();
        Perhitungan.hitungPengurangan(nil1, nil2);

        //non static
        Perhitungan a = new Perhitungan();
        System.out.print("masukkan nilai 1 : ");
        int value1 = in.nextInt();
        System.out.print("masukkan nilai 2 : ");
        int value2 = in.nextInt();
        a.hitungPerkalian(value1, value2);

        System.out.print("masukkan nilai 1 : ");
        String str1 = in.next();
        System.out.print("masukkan nilai 2 : ");
        String str2 = in.next();
        a.hitungPembagian(str1, str2);

        System.out.print("masukkan pembilang : ");
        int p = in.nextInt();
        System.out.print("masukkan penyebut : ");
        int q = in.nextInt();
        a.sederhana(p, q);
    }
}
