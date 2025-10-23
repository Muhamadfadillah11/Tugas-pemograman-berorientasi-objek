public class mainPerpustakaan {
    public static void main(String[] args) throws Exception {
    Perpustakaan perpus = new Perpustakaan("Perpustakaan UTB");
    
        perpus.tambahAnggota(new Anggota("F01", "Fadillah"));
        perpus.tambahAnggota(new Anggota("F02", "Ramdan"));
        perpus.tambahAnggota(new Anggota("F01", "Hafid"));
        perpus.tambahAnggota(new Anggota("F03", "bambang"));

        perpus.tambahBuku(new  Buku("101" , " Laskar pendekar cicalengka", " Hafid aliyanto"));
        perpus.tambahBuku(new Buku("102"  , " Sejarah Perkabelan", "Muhamad Ramdan"));
        perpus.tambahBuku(new Buku("103"  , " hasan membangun negeri", "Fadillah"));
        
        perpus.tampilkanAnggota();
        
        perpus.pinjamBuku("F01", "101");
        perpus.pinjamBuku("F02", "106");
        perpus.pinjamBuku("F03", "101");

        perpus.tampilkanKoleksiBuku();
        
        perpus.tampilkanLogPeminjaman();

    }
}
