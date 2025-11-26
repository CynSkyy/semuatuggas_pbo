
package Pertemuan3;

public class Main {
    public static void main(String[] args) {
        Mobil m1  = new Mobil("HONDA CIVIC ","SPORT");
        m1.tampilmobil1();
        Mobil m2 = new Mobil("BMW"," SUV ",2009);
        m2.tampilmobil2();
        System.out.println("");
        System.out.println("------------------------------");
        System.out.println("SOAL LINGKARAN");
        LIngkaran l1 = new LIngkaran(-5);
        l1.tampil();
        LIngkaran l2 = new LIngkaran(5);
        l2.tampil();
    }
}
