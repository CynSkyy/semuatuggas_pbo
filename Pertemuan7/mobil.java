
package Pertemuan7;

public class mobil {
    private String merek;
    private String noplat;
    private int tahunkeluar;

    public String getMerek() {
        return merek;
    }

    public void setMerek(String merek) {
        this.merek = merek;
    }

    public String getNoplat() {
        return noplat;
    }

    public void setNoplat(String noplat) {
        this.noplat = noplat;
    }

    public int getTahunkeluar() {
        return tahunkeluar;
    }

    public void setTahunkeluar(int tahunkeluar) {
        this.tahunkeluar = tahunkeluar;
    }
    
    public void mobil(){
        System.out.println("====================================");
        System.out.println("merek : " + merek);
        System.out.println("no plat : " + noplat);
        System.out.println("tahun keluar : " + tahunkeluar);
    }
}
