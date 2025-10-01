/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LMartinez
 */
public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();
        
        deck.shuffle();
        deck.head();
        deck.pick();
        deck.hand();
    }
    
}
