package peminjamanbarang;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data mahasiswa
        System.out.print("Masukkan Nama Mahasiswa : ");
        String nama = input.nextLine();
        System.out.print("Masukkan NIM Mahasiswa  : ");
        String nim = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nama, nim);

        // Buat daftar barang (contoh)
        Barang projector = new Barang("BR001", "Projector", 5);
        Barang terminal = new Barang("BR002", "Terminal", 3);

        // Pilih barang
        System.out.println("\nDaftar Barang:");
        System.out.println("1. " + projector.getNamaBarang() + " (stok: " + projector.getStok() + ")");
        System.out.println("2. " + terminal.getNamaBarang() + " (stok: " + terminal.getStok() + ")");
        System.out.print("Pilih barang (1/2): ");
        int pilihan = input.nextInt();

        Barang barangDipilih;
        if (pilihan == 1) {
            barangDipilih = projector;
        } else {
            barangDipilih = terminal;
        }

        // Input jumlah pinjam
        System.out.print("Jumlah barang yang dipinjam: ");
        int jumlah = input.nextInt();

        // Proses peminjaman
        Peminjaman pem = new Peminjaman(mhs, barangDipilih, jumlah);
        pem.prosesPeminjaman();

        input.close();
    }
}
