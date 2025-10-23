import java.util.ArrayList;

public class Perpustakaan {
    String nama;
    ArrayList<Buku> koleksiBuku;
    ArrayList<String> daftarPeminjaman;
    ArrayList<Anggota> daftarAnggota;

public Perpustakaan(String nama){
    this.nama = nama;
    this.koleksiBuku = new ArrayList<>();
    this.daftarPeminjaman = new ArrayList<>();
    this.daftarAnggota = new ArrayList<>();
}

public void tambahBuku(Buku buku){
    koleksiBuku.add(buku);
}

public  Buku cariBuku(String isbn) {
    for (Buku b : koleksiBuku) {
        if (b.isbn.equals(isbn)) {
            return b;
        }
    }
    return null;
}

public void pinjamBuku(String idAnggota, String isbn) {
    Buku buku = cariBuku(isbn);

    System.out.println("\nProses Peminjaman (Anggota : " + idAnggota +" "+ nama);
      
    if(buku ==  null){
        System.out.println("Buku tidak ditemukan!");
        return;
        }
    if(buku.statusDipinjam){
        System.out.println("Buku" + buku.judul + " sedang dipinjam");
    }
    else{
    buku.statusDipinjam = true;

        String log = idAnggota + " - " + buku.judul;
        daftarPeminjaman.add(log);
        System.out.println("peminjaman Success: " + buku.judul + " oleh Anggota " + idAnggota);
    }
}

public void tampilkanLogPeminjaman(){
    System.out.println("\nLog Peminjaman:");
    if (daftarPeminjaman.isEmpty()){
    System.out.println("- tidak ada log peminjaman.");
    return;}
    for (String log : daftarPeminjaman) {
    System.out.println("- " + log);
    }
}

public void tampilkanKoleksiBuku(){
    System.out.println("Daftar Koleksi Buku: ");
    for (Buku buku : koleksiBuku){
        String status = buku.statusDipinjam ? "Dipinjam" :"Tersedia";
        System.out.println("- " + buku.judul + "(" + buku.isbn + ")- " + status);
    }
}

public void tambahAnggota(Anggota anggota) {
    for (Anggota a : daftarAnggota) {
        if (a.idAnggota.equals(anggota.idAnggota)) {
            System.out.println("ID Anggota " + anggota.idAnggota + " sudah terdaftar!");
            return;
        }
    }
    daftarAnggota.add(anggota);
    System.out.println("Anggota baru ditambahkan: " + anggota.nama);
}

public void tampilkanAnggota() {
    System.out.println("\nDaftar Anggota:");
    for (Anggota a : daftarAnggota) {
        System.out.println("- " + a.idAnggota + " : " + a.nama);
}
}
}
