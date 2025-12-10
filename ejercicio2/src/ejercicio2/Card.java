package ejercicio2;

//Clase que representa una carta de una baraja

public class Card {
	
	//atributos de la carta
		
		public String suit; //palo de la carta
		public String value; //valor de la carta
		
		//crea una carta con su palo y su valor
		public Card(String suit, String value) {
			this.suit = suit;
			this.value = value;
		}
		
		//convierte la carta en texto fácil de leer
		public String toString () {
			return (this.suit+"-"+this.value);
		}
	}


