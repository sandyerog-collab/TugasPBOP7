
package tugas7;

public class Soal6civitasmhs {
    public static void main(String[] args) {
        Soal6dosen d = new Soal6dosen();
        System.out.println("-------civitas akademika-------");
        d.nama = "yadi";
        System.out.println("nama dosen : " + d.nama);
        d.status = true;
        System.out.print("status : " );
        if(d.status == true){
            System.out.println("dosen aktif");
        }else{
            System.out.println("dosen tidak aktif");
        }
        Soal6mhs m = new Soal6mhs();
        m.nama = "andi";
        System.out.println("nama mahasiswa : " + m.nama);
        m.status = true;
        System.out.print("status : ");
        if(d.status == true){
            System.out.println(m.nama + " adalah mahasiswa aktif");
        }else{
            System.out.println(m.nama + " adalah mahasiswa tidak aktif");
        }
        Soal6staff s = new Soal6staff();
        s.nama = "siti";
        System.out.println("nama staff : " + s.nama);
        s.status = true;
        System.out.print("status : ");
        if(d.status == true){
            System.out.println(s.nama + " adalah staff aktif");
        }else{
            System.out.println(s.nama + " adalah staff tidak aktif");
        }
        
    }
}