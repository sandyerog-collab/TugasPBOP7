
package tugas7;

public class Soal2 {
    int panjang;
    int lebar;
    
    public void keliling(){
        int hasil = 2 * (panjang + lebar);
        System.out.println("keliling persegi panjang dari panjang : " + panjang + " dan lebar : " + lebar + " adalah : " + hasil);
    }
}