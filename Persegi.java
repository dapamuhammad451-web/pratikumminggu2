package com.mycompany.praktikum1.java;
import java.util.Scanner;

// Class Persegi (inner class)
class Persegi {
    private int p;   // panjang atau sisi
    private int l;   // lebar (untuk persegi = sisi juga)
    
    // Constructor untuk Persegi (satu sisi)
    public Persegi(int sisi) {
        this.p = sisi;
        this.l = sisi;
    }
    
    // Constructor untuk Persegi Panjang
    public Persegi(int panjang, int lebar) {
        this.p = panjang;
        this.l = lebar;
    }
    
    public int getP() {
        return p;
    }
    
    public int getL() {
        return l;
    }
    
    public int getLuas() {
        return p * l;
    }
    
    public int getKeliling() {
        return 2 * (p + l);
    }

// Class utama dengan main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan;
        
        do {
            System.out.println("-- MENU --");
            System.out.println("1. Persegi");
            System.out.println("2. Persegi Panjang");
            System.out.println("3. Keluar");
            System.out.print("Pilih : ");
            
            pilihan = scanner.nextInt();
            System.out.println();  // baris kosong setelah pilihan1
            
            switch (pilihan) {
                case 1:
                    // Persegi
                    System.out.print("Masukkan sisi : ");
                    int sisi = scanner.nextInt();
                    
                    Persegi persegi = new Persegi(sisi);
                    
                    System.out.println("Sisi     : " + persegi.getP());
                    System.out.println("Luas     : " + persegi.getLuas());
                    System.out.println("Keliling : " + persegi.getKeliling());
                    System.out.println();
                    break;
                    
                case 2:
                    // Persegi Panjang
                    System.out.print("Masukkan panjang : ");
                    int panjang = scanner.nextInt();
                    
                    System.out.print("Masukkan lebar   : ");
                    int lebar = scanner.nextInt();
                    
                    Persegi pp = new Persegi(panjang, lebar);
                    
                    System.out.println("Panjang  : " + pp.getP());
                    System.out.println("Lebar    : " + pp.getL());
                    System.out.println("Luas     : " + pp.getLuas());
                    System.out.println("Keliling : " + pp.getKeliling());
                    System.out.println();
                    break;
                    
                case 3:
                    System.out.println("Terima kasih");
                    break;
                    
                default:
                    System.out.println("Pilihan salah");
                    System.out.println();
                    break;
            }
            
        } while (pilihan != 3);
        
        scanner.close();
    }
}