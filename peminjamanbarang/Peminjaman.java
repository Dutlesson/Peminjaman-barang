package peminjamanbarang;

public class Peminjaman {
    private Mahasiswa mahasiswa;
    private Barang barang;
    private int jumlahPinjam;

    public Peminjaman(Mahasiswa mahasiswa, Barang barang, int jumlahPinjam) {
        this.mahasiswa = mahasiswa;
        this.barang = barang;
        this.jumlahPinjam = jumlahPinjam;
    }

    public void prosesPeminjaman() {
        if (barang.kurangiStok(jumlahPinjam)) {
            System.out.println("\n=== Peminjaman Berhasil ===");
            System.out.println("Mahasiswa : " + mahasiswa.getNama() + " (" + mahasiswa.getNim() + ")");
            System.out.println("Barang    : " + barang.getNamaBarang());
            System.out.println("Jumlah    : " + jumlahPinjam);
            System.out.println("Sisa stok : " + barang.getStok());
        } else {
            System.out.println("\n=== Peminjaman Gagal ===");
            System.out.println("Stok " + barang.getNamaBarang() + " tidak mencukupi!");
        }
    }
}