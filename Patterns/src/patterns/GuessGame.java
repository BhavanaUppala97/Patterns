package patterns;

import java.util.*;

class Guess{
	int guessNum;
	
	int guessNum(){
		Scanner scan = new Scanner(System.in);
		System.out.println("Guesser kindly guess the number: ");
		guessNum= scan.nextInt();
		return guessNum;
		
	}
}

class Player{
	int guessNum;
	
	int guessNum(){
		Scanner scan = new Scanner(System.in);
		System.out.println("Player kindly guess the number: ");
		guessNum= scan.nextInt();
		return guessNum;
		
	}
}


class Umpire{
	int numFromGuesser;
	int numFromPlayer1;
	int numFromPlayer2;
	int numFromPlayer3;
	
	void collectNumFromGuesser() {
		Guess g = new Guess();
		numFromGuesser  = g.guessNum();
		
	}
	
	void collectNumFromPlayers() {
		Player p1 = new Player();
		Player p2 = new Player();
		Player p3 = new Player();
		numFromPlayer1 = p1.guessNum();
		numFromPlayer2 = p2.guessNum();
		numFromPlayer3 = p3.guessNum();
	}
	void compare()
	{
		if(numFromGuesser == numFromPlayer1) {
			System.out.println("Player 1 won the game.");
		}
		else if(numFromGuesser == numFromPlayer2) {
			System.out.println("Player 2 won the game.");
		}
		else if(numFromGuesser == numFromPlayer3) {
			System.out.println("Player 3 won the game.");
		}
		else {
			System.out.println("Game lost. Try again.");
		}
	}
	

}

public class GuessGame {

	public static void main(String[] args) {
		// we have 3 objects: guesser, player, empire.
		Umpire u = new Umpire();
		u.collectNumFromGuesser();
		u.collectNumFromPlayers();
		u.compare();
	}

}
