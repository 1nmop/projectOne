/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monopoly;

/**
 *
 * @author s235067
 */
public class spotsModel {
    private String color;
    private String name;
    private String owner;
    private int price;
    private int num ;
    public spotsModel(String name,String color,int price,int num){
        this.color = color;
        this.num = num;
        this.name = name;
        this.price = price;
        owner = "no owner";
}
    
    public void setOwner(String n){
        owner = n;
    }
    /*
    public void setName(String n){
        name = n;
    }
    public void setColor(String n){
        color = n;
    }
    public void setPrice(int n){
        price = n;
    }
    */
    public String getColor(){
        return color;
    }
    public String getName(){
        return name;
    }
    public String getOwner(){
        return owner;
    }
    public int getPrice(){
        return price;
    }
}
