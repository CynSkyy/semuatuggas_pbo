
package Pertemuan6;

public interface Bangundatar {
    void luas();
    void keliling();
}

class persegi implements Bangundatar{
    private float sisi;

    public void setSisi(float sisi) {
        this.sisi = sisi;
    }

    public float getSisi() {
        return sisi;
    }
    
    
    @Override
    public void luas() {
        float hasilluas = sisi * sisi;
        System.out.println("luas persegi dengan sisi " + sisi + " adalah : " + hasilluas );
    }

    @Override
    public void keliling() {
        float hasilkeliling = 4 * sisi;
        System.out.println("keliling persegi dari sisi " + sisi + " adalah : " + hasilkeliling);
    }

}

class persegipanjang implements Bangundatar{
    private float panjang;
    private float lebar;

    public float getPanjang() {
        return panjang;
    }

    public void setPanjang(float panjang) {
        this.panjang = panjang;
    }

    public float getLebar() {
        return lebar;
    }

    public void setLebar(float lebar) {
        this.lebar = lebar;
    }
    
    @Override
    public void luas() {
        float hasil = panjang * lebar;
        System.out.println("hasil luas persegi panjang dengan panjang " + panjang + " dan lebar " + lebar + " adalah : " + hasil);
    }

    @Override
    public void keliling() {
        float hasil = 2 * (panjang + lebar);
         System.out.println("hasil keliling  persegi panjang dengan panjang " + panjang + " dan lebar " + lebar + " adalah : " + hasil);
    }

}

class segitiga implements Bangundatar{
    private float alas;
    private float tinggi;
    private float a,b,c;

    public float getA() {
        return a;
    }

    public void setA(float a) {
        this.a = a;
    }

    public float getB() {
        return b;
    }

    public void setB(float b) {
        this.b = b;
    }

    public float getC() {
        return c;
    }

    public void setC(float c) {
        this.c = c;
    }
    public float getAlas() {
        return alas;
    }

    public void setAlas(float alas) {
        this.alas = alas;
    }

    public float getTinggi() {
        return tinggi;
    }

    public void setTinggi(float tinggi) {
        this.tinggi = tinggi;
    }
    
    
    @Override
    public void luas() {
       double hasil = 0.5 * alas * tinggi;
        System.out.println("luas segitiga dengan alas " + alas + " dan tinggi " + tinggi + " adalah : " + hasil );
    }

    @Override
    public void keliling() {
        float hasil = a + b + c;
        System.out.println("kelilng segitiga dengan a " + a + " dan b " + b + " dan c " + c + " adalah : " + hasil );
    }

}

class lingkaran implements Bangundatar{
    private float jari;
    double phi = 3.14;

    public float getJari() {
        return jari;
    }

    public void setJari(float jari) {
        this.jari = jari;
    }
    
    @Override
    public void luas() {
        double hasil = phi * (jari * jari);
        System.out.println("luas lingkaran dengan jari " +  jari + "adalah : " + hasil);
    }

    @Override
    public void keliling() {
        double hasil = 2 * phi * jari;
        System.out.println("keliling lingkaran dengan jari " +  jari + "adalah : " + hasil);
    }

}
