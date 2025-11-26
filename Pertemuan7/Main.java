
package Pertemuan7;

public class Main {
    public static void main(String[] args) {
        pemilik p = new pemilik();
        
        p.setNama("agus");
        p.setAlamat("cianjur");
        p.setJumlahmobil(2);

        for (int i = 0; i < p.getJumlahmobil() ; i++) {
            p.belimobil();
        }
        
        p.pemilik();
        p.tampildaftar();
        p.jualmobil();

    }
}
