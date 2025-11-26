
package Pertemuan6;

public class Main {
    public static void main(String[] args) {
        persegi p = new persegi();
        p.setSisi(10);
        p.luas();
        p.keliling();
        persegipanjang pp = new persegipanjang();
        System.out.println("---------------------------------");
        pp.setPanjang(5);
        pp.setLebar(20);
        pp.luas();
        pp.keliling();
        System.out.println("----------------------------------");
        segitiga s = new segitiga();
        s.setAlas(10);
        s.setTinggi(20);
        s.luas();
        s.setA(5);
        s.setB(5);
        s.setC(5);
        s.keliling();
        System.out.println("----------------------------------");
        lingkaran l = new lingkaran();
        l.setJari(5);
        l.luas();
        l.keliling();
    }
}
