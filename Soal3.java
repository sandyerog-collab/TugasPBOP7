
package tugas7;

public class Soal3 {
    String bulan;
    int tanggal;
    
    public void tampilkan(String bulan,int tanggal){
        this.bulan = bulan;
        this.tanggal = tanggal;
        bulan = bulan.toLowerCase();
        int hasilbulan = 0;
        switch (bulan) {
            case "januari" : {
                hasilbulan = 1;
                break;
            }
            case "februari" : {
                hasilbulan = 2;
                break;
            }
            case "maret" : {
                hasilbulan = 3;
                break;
            }
            case "april" : {
                hasilbulan = 4;
                break;
            }
            case "mei" : {
                hasilbulan = 5;
                break;
            }
            case "juni" : {
                hasilbulan = 6;
                break;
            }
            case "juli" : {
                hasilbulan = 7;
                break;
            }
            case "agustus" : {
                hasilbulan = 8;
                break;
            }
            case "september" : {
                hasilbulan = 9;
                break;
            }
            case "oktober" : {
                hasilbulan = 10;
                break;
            }
            case "november" : {
                hasilbulan = 11;
                break;
            }
            case "desember" : {
                hasilbulan = 12;
                break;
            }
            default : {
                System.out.println("bulan tidak valid!!!!");
                break;
            }
        }
        
        int bulanhasil = hasilbulan * 100 + tanggal;
        System.out.println("hasil tebakan : " + bulanhasil);
    }
}