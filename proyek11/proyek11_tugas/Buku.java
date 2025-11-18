/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum11_tugas;

/**
 *
 * @author ASUS
 */
public class Buku {
    private String judul;
    private Pengarang pengarang;  // agregasi: Buku “memiliki” Pengarang

    public Buku(String judul, Pengarang pengarang) {
        this.judul = judul;
        this.pengarang = pengarang;
    }

    public void infoBuku() {
        System.out.print("Judul Buku: " + judul);
        if (pengarang != null) {
            System.out.print(" | ");
            pengarang.infoPengarang();
        } else {
            System.out.println();
        }
    }
}
