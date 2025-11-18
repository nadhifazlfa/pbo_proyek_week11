/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum11;

/**
 *
 * @author ASUS
 */
public class MainKlub {
    public static void main(String[] args) {
        Anggota anggota1 = new Anggota("Fira");
        Anggota anggota2 = new Anggota("Dena");
        Anggota anggota3 = new Anggota("Sasha");
        
        // Membuat objek klub
        Klub klub1 = new Klub("Klub Volley");
        Klub klub2 = new Klub("Klub Basket");
        
        // Menambahkan anggota ke klub basket
        klub1.tambahAnggota(anggota1);
        klub1.tambahAnggota(anggota2);
        
        // Menambahkan anggota ke klub sepak bola
        klub2.tambahAnggota(anggota2); 
        klub2.tambahAnggota(anggota3);
        
        // Tampilkan
        System.out.println("--- Informasi Klub ---");
        klub1.infoKlub();
        System.out.println();
        klub2.infoKlub();
    }
}
