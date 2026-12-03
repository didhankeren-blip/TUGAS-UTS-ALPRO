
public class PembagianUangBulanan {
    public static void main(String[] args) {

        // Deklarasi uang bulanan
        int uangBulanan = 1500000;

        // Pembagian anggaran
        int makan = 600000;
        int transportasi = 200000;
        int kuota = 100000;
        int kebutuhanKuliah = 150000;
        int laundry = 100000;
        int hiburan = 150000;
        int tabungan = 200000;

        // Menghitung total pengeluaran
        int totalPengeluaran = makan + transportasi
                + kuota + kebutuhanKuliah
                + laundry + hiburan + tabungan;

        // Menghitung sisa uang
        int sisaUang = uangBulanan - totalPengeluaran;

        // Menampilkan hasil
        System.out.println("==================================");
        System.out.println("   SISTEM PEMBAGIAN UANG BULANAN");
        System.out.println("==================================");

        System.out.println("Uang Bulanan : Rp" + uangBulanan);

        System.out.println("----------------------------------");
        System.out.println("RINCIAN PEMBAGIAN UANG");
        System.out.println("----------------------------------");

        System.out.println("Makan             : Rp" + makan);
        System.out.println("Transportasi      : Rp" + transportasi);
        System.out.println("Kuota Internet    : Rp" + kuota);
        System.out.println("Kebutuhan Kuliah  : Rp" + kebutuhanKuliah);
        System.out.println("Laundry           : Rp" + laundry);
        System.out.println("Hiburan           : Rp" + hiburan);
        System.out.println("Tabungan          : Rp" + tabungan);

        System.out.println("----------------------------------");
        System.out.println("Total Pengeluaran : Rp" + totalPengeluaran);
        System.out.println("Sisa Uang         : Rp" + sisaUang);

        // Percabangan kondisi keuangan
        if (sisaUang > 0) {
            System.out.println("Status: Anggaran berhasil diatur.");
        } else if (sisaUang == 0) {
            System.out.println("Status: Seluruh uang telah dialokasikan.");
        } else {
            System.out.println("Status: Anggaran melebihi uang bulanan!");
        }

        System.out.println("==================================");
    }
}
