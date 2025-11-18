/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum11;

/**
 *
 * @author ASUS
 */
public class Main {
    public static void main(String[] args) {
        // Membuat objek perpustakaan
        Perpustakaan perpustakaan = new Perpustakaan();
        
        // Membuat beberapa objek buku
        Buku buku1 = new Buku("Laskar Pelangi");
        Buku buku2 = new Buku("Negeri Para Bedebah");
        Buku buku3 = new Buku("Ayahku Bukan Pembohong");
        
        // Menambahkan buku ke perpustakaan
        perpustakaan.tambahBuku(buku1);
        perpustakaan.tambahBuku(buku2);
        perpustakaan.tambahBuku(buku3);
        
        // Menampilkan info perpustakaan
        System.out.println("--- Daftar Buku Perpustakaan ---");
        perpustakaan.infoPerpustakaan();
    }
}
    
