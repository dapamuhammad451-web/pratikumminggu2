package com.mycompany.praktikum1.java;

class Rekening {
private String nomorRekening;
    private String namaPemilik;
    private double saldo;

    public Rekening(String nomorRekening, String namaPemilik, double saldo) {
        this.nomorRekening = nomorRekening;
        this.namaPemilik = namaPemilik;
        this.saldo = saldo;
    }

    public String getNomorRekening() {
        return nomorRekening;
    }

    public String getNamaPemilik() {
        return namaPemilik;
    }

    public double getSaldo() {
        return saldo;
    }
    
    public void setNomorRekenig(String nomorRekening) {
        this.nomorRekening = nomorRekening;
    }

    public void setNamaPemilik(String namaPemilik) {
        this.namaPemilik = namaPemilik;
    }

    public void deposit(double jumlah) {
        saldo += jumlah;
        System.out.println("Jumlah deposit sebesar Rp. " + jumlah + 
                           " telah ditambahkan ke dalam saldo anda");
        System.out.println("Sisa saldo anda : Rp. " + saldo);
    }

    public void withdraw(double jumlah) {
        if (saldo >= jumlah) {
            saldo -= jumlah;
            System.out.println("Jumlah withdraw sebesar Rp. " + jumlah + 
                               " telah diambil dari saldo anda");
            System.out.println("Sisa saldo anda : Rp. " + saldo);
        } else {
            System.out.println("Jumlah withdraw sebesar Rp. " + jumlah);
            System.out.println("Saldo tidak mencukupi");
        }
    }
   
    public static void main(String[] args) {
        Rekening r1 = new Rekening("13579", "Naruto", 10000.0);
        Rekening r2 = new Rekening("24680", "Sasuke", 20000.0);

        System.out.println("Rekening 1 Norek : " + r1.getNomorRekening() +
                           " Nama : " + r1.getNamaPemilik() +
                           " Saldo : " + r1.getSaldo());
        System.out.println("Rekening 2 Norek : " + r2.getNomorRekening() +
                           " Nama : " + r2.getNamaPemilik() +
                           " Saldo : " + r2.getSaldo());

        r1.deposit(1000.0);
        r1.withdraw(2000.0);

        r2.deposit(3000.0);
        r2.withdraw(50000.0);
    }
}
