package com.mycompany.tugaspbofebrian;
import java.sql.*;

public class Mahasiswa {
    // Atribut
    private String npm, nama, jurusan;

    // 1. Constructor Kosong
    public Mahasiswa() {
        this.npm = "Belum diset";
        this.nama = "Belum diset";
        this.jurusan = "Belum diset";
    }

    // 2. Constructor 2 Parameter
    public Mahasiswa(String npm, String nama) {
        this.npm = npm;
        this.nama = nama;
        this.jurusan = "Belum diset";
    }

    // 3. Constructor 3 Parameter
    public Mahasiswa(String npm, String nama, String jurusan) {
        this.npm = npm;
        this.nama = nama;
        this.jurusan = jurusan;
    }

    // --- Method CRUD ---
    
    // Method dengan nilai balik (boolean)
    public boolean createData() {
        System.out.println("SQL: INSERT INTO mahasiswa VALUES ('" + npm + "', '" + nama + "', '" + jurusan + "');");
        return true; 
    }

    // Method tanpa nilai balik (void)
    public void readData() { 
        System.out.println("SQL: SELECT * FROM mahasiswa WHERE npm = '" + npm + "';"); 
    }
    
    public void updateData() { 
        System.out.println("SQL: UPDATE mahasiswa SET nama = '" + nama + "' WHERE npm = '" + npm + "';"); 
    }
    
    public void deleteData() { 
        System.out.println("SQL: DELETE FROM mahasiswa WHERE npm = '" + npm + "';"); 
    }
}