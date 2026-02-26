public class Nilai {
    String nama;
    String nim;
    double Absen;
    double Tugas;
    double UTS;
    double UAS;
    double nilaiAkhir;

    public void Nilai() {
        nilaiAkhir = (Absen * 0.10) + (Tugas * 0.20) + (UTS * 0.30) + (UAS * 0.40);
    }

    public void CetakNilai() {
        System.out.println("Nama : " + nama);
        System.out.println("NIM : " + nim);
        System.out.println("Nilai Absen[10%] : " + Absen);
        System.out.println("Nilai Tugas [20%] : " + Tugas);
        System.out.println("Nilai UTS [30%] : " + UTS);
        System.out.println("Nilai UAS [40%] : " + UAS);
        System.out.println("Nilai Akhir : " + nilaiAkhir);
    }
}
