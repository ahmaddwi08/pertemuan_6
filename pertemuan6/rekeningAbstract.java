/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan6;

/**
 *
 * @author LENOVO
 */
public abstract class rekeningAbstract {   //kerword class abstract
    protected String nama;
    protected double saldo;
    
    //constructor
    public rekeningAbstract(String nama, double saldo) {
        this.nama = nama;
        this.saldo = saldo;
    }
    
    
    //method biasa
    public double getSaldo() { return saldo;}
    
    //Abstract method (tanpa implementasi)
    abstract double hitungBiayaAdmin();
    
    
    // tabahkan main class untuk menampilkan hasil run "biaya admin 500"
    
}
