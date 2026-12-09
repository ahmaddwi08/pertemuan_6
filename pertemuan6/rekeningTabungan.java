/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan6;

/**
 *
 * @author LENOVO
 */
public class rekeningTabungan extends rekeningAbstract {
    public rekeningTabungan (String nama, double saldo){
        super(nama, saldo);
    }
    
    //implementasi abstract method
    @Override
    double hitungBiayaAdmin() {
        return 5000;
    }
    
}
