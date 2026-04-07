/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan3;

/**
 *
 * @author Zila
 */
public class PBOplayer {
 private String name;
 private int health;
 private int level;
 private int experience;
 
 public PBOplayer(String name){
     this.name = name; 
     this.health = 100;
     this.level = 1;
     this.experience = 0;
     
}
 public void showStatus (){
     System.out.println("---Status Player---");
     System.out.println("Nama: "+ name);
     System.out.println("HP: "+ health);
     System.out.println("level: "+level);
     System.out.println("EXP: "+ experience);
     System.out.println("----------------------");
 }     
    public void attack(){
         System.out.println(name + " menyerang musuh!");
         this.experience += 20;
         checkLevelUp();
 }   

    public void takeDamage(int damage){
        this.health -= damage;
        System.out.println(name + " menerima damage"+ damage);
        if (this.health <= 0){
            System.out.println(name +" telah mati!");
        }   
    }
    private void checkLevelUp(){
    if (this.experience >=100){
        this.level++;
        this.experience = 0;
        System.out.println(name+"naik e level"+ level +"!");
    } 
}
    public String getName(){
        return name;
        
    }
}