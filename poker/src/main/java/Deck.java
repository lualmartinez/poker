/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author LMartinez
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {
    
    private final List<Card> cartas;
    private final Random random = new Random();
    
    public Deck() {
        cartas = new ArrayList<>();
        inicializarDeck();
        
    }
    
    private void inicializarDeck() {
        String[] palos = {"Treboles", "Corazones", "Espadas", "Diamantes"};
        String[] colores = {"Negro", "Rojo"};
        String[] valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        
        for (String palo : palos) {
            String color = (palo.equals("Treboles")|| palo.equals("Espadas")) ? colores[0]: colores[1];
            for (String valor : valores) {
                cartas.add(new Card(palo, color, valor));
                
            }
        }
    }
    
    public void shuffle() {
        Collections.shuffle(cartas);
        System.out.println("Se mezclo el Deck.");
    }
    
    public void head() {
        if (cartas.isEmpty()){
            System.out.println("No quedan cartas en el Deck.");
            return;
        }
        Card carta = cartas.remove(0);
        System.out.println(carta);
        System.out.println("Quedan " + cartas.size() + " cartas en deck.");
        
    }
    
    public void pick() {
        if (cartas.isEmpty()) {
            System.out.println("No quedan cartas en el Deck.");
            return;
        }
        int index = random.nextInt(cartas.size());
        Card carta = cartas.remove(index);
        System.out.println(carta);
        System.out.println("Quedan " + cartas.size() + " cartas en deck");
    }
        
    public void hand() {
        if (cartas.size() < 5) {
            System.out.println("No hay suficientes cartas en el Deck.");
            return;
        }
        for (int i = 0; i < 5; i++) {
            Card carta = cartas.remove(0);
            System.out.println(carta);
        }
        System.out.println("Quedan " + cartas.size() + " cartas en deck");
    }    
        
    
}
