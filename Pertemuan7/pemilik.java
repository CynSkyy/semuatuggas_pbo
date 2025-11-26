
package Pertemuan7;

import java.util.ArrayList;
import java.util.Scanner;

public class pemilik {
    Scanner input =  new Scanner(System.in);
    private String nama;
    private String alamat;
    private int jumlahmobil;
    private String noplatmobil;
    ArrayList<mobil> daftarmobil = new ArrayList<>();
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public int getJumlahmobil() {
        return jumlahmobil;
    }

    public void setJumlahmobil(int jumlahmobil) {
        this.jumlahmobil = jumlahmobil;
    }

    public String getNoplatmobil() {
        return noplatmobil;
    }

    public void setNoplatmobil(String noplatmobil) {
        this.noplatmobil = noplatmobil;
    }
    
    public void pemilik(){
        System.out.println("nama pemilik : " + nama);
        System.out.println("alamat : " + alamat);
    }
    
        mobil m = new mobil();
    public void belimobil(){
        
        System.out.println("beli mobil");
        
        System.out.print("merek : ");
        String merekbaru = input.nextLine();
        m.setMerek(merekbaru);
        
        System.out.print("no plat :");
        String nobaru = input.nextLine();
        m.setNoplat(nobaru);
        
        System.out.print("tahun keluar : ");
        int tahunbaru = input.nextInt();
        m.setTahunkeluar(tahunbaru);
        
        daftarmobil.add(m);
        input.nextLine();
        System.out.println("mobil berhasil di beli");
    }
    
    public void jualmobil(){
        System.out.println("====================================");
        System.out.println("jual mobil");
        System.out.print("masukan nama merek : ");
        String jual = input.nextLine();
        
        mobil target = null;
        for (mobil wadah : daftarmobil) {
            if(m.getMerek().equalsIgnoreCase(jual));
            target = m;
            break;
        }
        
        if(jual !=  null){
            daftarmobil.remove(target);
            System.out.println("mobill : " + jual + " berhasil di jual");
        }else{
            System.out.println("mobil tidak di temukan");
        }
    }
    
    public void tampildaftar(){
        System.out.println("semua daftar mobil : ");
        for (mobil m : daftarmobil) {
            m.mobil();
        }
    }
 
}

