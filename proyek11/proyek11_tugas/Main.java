/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum11_tugas;

/**
 *
 * @author ASUS
 */
public class Main {
    public static void main(String[] args) {
        Pengarang p1 = new Pengarang("Tere Liye");
        Pengarang p2 = new Pengarang("Valerie Patkar");

        Buku b1 = new Buku("Matahari", p1);
        Buku b2 = new Buku("Luka Cita", p2);
        Buku b3 = new Buku("Pemrograman Java", null); // buku tanpa pengarang

        Perpustakaan perpus = new Perpustakaan(5);
        perpus.tambahBuku(b1);
        perpus.tambahBuku(b2);
        perpus.tambahBuku(b3);

        perpus.infoPerpustakaan();
    }
}
