/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monopoly;

/**
 *
 * @author s235067
 */
public class playerModel {
    private String name;
    private int cash;
    private boolean bankruptcy = false;
    private int pos;
    public playerModel(String n){
        name = n;
        cash = 2000;
        pos = 0;
    }
    public void changeCash(int n){
        cash = cash + n ;
        if(cash<0){
            bankruptcy = true;
        }
    }
    public void changePos(int n){
        pos  = (pos+n)%23;
        if(pos == 0){
            cash+=2000;
        }
    }
    public String getName(){
        return name;
    }
    public int getCash(){
        return cash;
    }
    public int getPos(){
        return pos;
    }
    public boolean isBankruptcy(){
        return bankruptcy;
    }
}
