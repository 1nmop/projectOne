/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package monopoly;

/**
 *
 * @author s235067
 */
public class MonopolyController {
    private spotsModel[] array = new spotsModel[23] ;
    public void start(){
        array[0] = new spotsModel("GO","39C5BB",2000,0);
        for(int i = 1 ; i <= 22; i++){
            spotsModel s = new spotsModel("name","000000",i*100,i);
            array[i]=s;
        }
        playerModel player1 = new playerModel("A");
        playerModel player2 = new playerModel("B");
        playerModel player3 = new playerModel("C");
        playerModel player4 = new playerModel("D");
    }
}
