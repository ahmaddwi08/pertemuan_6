/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pertemuan6;

/**
 *
 * @author LENOVO
 */
public interface NewInterfaceTransaksiBank {
    void setor(double jumlah);
    void tarik(double jumlah);
    
}
 class rekeningTabungan 
         implements NewInterfaceTransaksiBank {
         private double saldo;
    @Override
    public void setor(double jumlah) {
        saldo += jumlah;
    }@Override
    public void tarik(double jumlah){
            saldo -= jumlah;
    
    }
 }