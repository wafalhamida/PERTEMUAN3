/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan3;

/**
 *
 * @author Zila
 */
public class PBOmain {
    public static void main(String[] args) {
        PBOplayer player1 = new PBOplayer("wafa");
        
        player1.showStatus();
        player1.attack();
        player1.attack();
        player1.attack();
        player1.takeDamage(30);
        player1.showStatus();
        
    }
 
}
