/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Sri Dayanti
 */
public class NilaiBeraksi {
    public static void main(String[] args) {
        
        Nilai n = new Nilai();
        
        n.nim = "2510631170014";
        n.nama = "SRI DAYANTI";
        n.absen = 90;
        n.tugas = 89;
        n.uts = 90;
        n.uas = 92;
        
        n.hitungNilai();
        n.CetakNilai();
    }
}
