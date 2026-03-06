package com.mycompany.praktikum1.java;

class Buku {
    // atribut
    private String Judul;
    private String Pengarang;
    private String isbn;

    // constructor
    public Buku(String Judul, String Pengarang, String isbn) {
        this.Judul = Judul;
        this.Pengarang = Pengarang;
        this.isbn = isbn;
    }

    // setter
    public void setJudul(String Judul) {
        this.Judul = Judul;
    }

    public void setPengarang(String Pengarang) {
        this.Pengarang = Pengarang;
    }

    public void setisbn(String isbn) {
        this.isbn = isbn;
    }

    // getter
    public String getJudul() {
        return Judul;
    }

    public String getPengarang() {
        return Pengarang;
    }

    public String getisbn() {
        return isbn;
    }

// class utama untuk menjalankan program
    public static void main(String[] args) {

        // membuat object
        Buku  buku1 = new Buku("Naruto", "Masashi Kisimoto", "12345");

        // memanggil getter
        System.out.println("Judul: " + buku1.getJudul());
        System.out.println("Pengarang: " + buku1.getPengarang());
        System.out.println("isbn: " + buku1.getisbn());

        // menggunakan setter
        buku1.setJudul("Naruto");
        buku1.setPengarang("Masashi Kisimoto");
        buku1.setisbn("12345");

        System.out.println("\nSetelah diubah:");
        System.out.println("Judul: " + buku1.getJudul());
        System.out.println("Pengarang: " + buku1.getPengarang());
        System.out.println("isbn: " + buku1.getisbn());
    }
}