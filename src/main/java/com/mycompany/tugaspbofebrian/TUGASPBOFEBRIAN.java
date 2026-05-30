package com.mycompany.tugaspbofebrian;

public class TUGASPBOFEBRIAN {

    public static void main(String[] args) {
        // Membuat object untuk tiap Constructor yang telah dibuat
        Mahasiswa m1 = new Mahasiswa(); // Constructor 1
        Mahasiswa m2 = new Mahasiswa("2026001", "Febrian"); // Constructor 2
        Mahasiswa m3 = new Mahasiswa("2026002", "Budi", "Informatika"); // Constructor 3
        
        // Menjalankan method CRUD untuk membuktikan program berjalan
        System.out.println("--- Uji Coba Method CRUD ---");
        m3.createData();
        m3.readData();
        m3.updateData();
        m3.deleteData();
        
        System.out.println("----------------------------");
        System.out.println("Tugas selesai dan sukses dijalankan!");
    }
}