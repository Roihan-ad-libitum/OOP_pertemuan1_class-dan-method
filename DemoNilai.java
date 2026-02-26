public class DemoNilai {
    public static void main(String[] args) {
        Nilai mhs = new Nilai();
        
        mhs.nama = "Roihan Fakhri";
        mhs.nim = "2510631170050";
        mhs.Absen = 100;
        mhs.Tugas = 90;
        mhs.UTS = 95;
        mhs.UAS = 92;
        
        mhs.Nilai(); 
        mhs.CetakNilai();
    }
}