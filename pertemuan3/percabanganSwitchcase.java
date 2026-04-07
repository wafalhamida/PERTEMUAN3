/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan3;

/**
 *
 * @author Zila
 */
public class percabanganSwitchcase {
    public static void main(String[] args) {
        
    
    int paket = 3;
    String pesanan;
    switch (paket){
        case 1:
            pesanan = "ayam geprek + teh";
            break;
        case 2 :
            pesanan ="tempe geprek+es jeruk";
            break;
        case 3 :
            pesanan =" ikan gurame+teh";
            break;
        default :
            pesanan ="paket tidak tersedia";
            break;
    }  
        System.out.println("paket" + pesanan);
}    
}
