public class Perhitungan {
    //static
    public static void hitungPenjumlahan(int a, int b){
        int nilai = a + b;
        System.out.println("nilai penjumlahan adalah : " + nilai);
    }
    public static void hitungPengurangan(int a, int b){
        int nilai = a - b;
        System.out.println("nilai pengurangan adalah : " + nilai);
    }

    //non static
    public void hitungPerkalian(int a, int b){
        int nilai = a * b;
        System.out.println("nilai perkalian adalah : " + nilai);
    }

    public double hitungPembagian(String nil, String nil2) {
        double n1 = Double.parseDouble(nil);
        double n2 = Double.parseDouble(nil2);
        double nilai = n1 / n2;
        System.out.println("nilai pembagian adalah : " + nilai);
        return nilai;
    }

    public void sederhana(int pembilang, int penyebut){
        int a = pembilang;
        int b = penyebut;

        while(b != 0){
            int sisa = a % b;
            a = b;
            b = sisa;
        }
        pembilang /= a;
        penyebut /= a;
        System.out.println("hasil sederhana : " + pembilang + "/" + penyebut);
    }
}
