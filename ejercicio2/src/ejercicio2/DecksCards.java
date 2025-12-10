package ejercicio2;

import java.util.ArrayList;

public class DecksCards {

	public static void main(String[] args) {
		
		//Array con los palos de la baraja
		String[] suits = { "Spades", "Diamonds", "Club", "Heart" };
		
		//Array con los valores de las cartas
		String[] values = { "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King" };
		
		//Lista que contendrá la baraja
		ArrayList<Card> deck = new ArrayList<Card>();
		
		//creación de las 52 cartas combinando palos y vaores
		for (int i = 0; i < suits.length; i++) {
			for (int j = 0; j < values.length; j++) {
				Card card = new Card(suits[i], values[j]);//se crea una carta
				deck.add(card);//se añade a la baraja
			}
		}
		
		//Barajamos las cartas
		for (int i = 0; i < deck.size(); i++) {
			int j = (int) Math.floor(Math.random() * i);//posición aleatoria
			Card tmp = deck.get(i);//se guarda la carta actual
			deck.set(i, deck.get(j));// sustituimos la carta actual
			deck.set(j, tmp); //colocación de la carta guardada
		}
		//mostramos las primeras 5 cartas
		for (int i = 0; i < 5; i++) {
			System.out.println(deck.get(i));
		}

	}

}

