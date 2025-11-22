
package tugas7;
class tebak{
    
    int guess(int bulan, int tanggal){
        return bulan*100 + tanggal;
    }

}

public class no3 {
    public static void main(String[] args) {
        tebak t = new tebak();
        int hasil = t.guess(1,14);
        System.out.println(hasil);
    }


}
