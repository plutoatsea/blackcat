import java.util.Scanner;
import java.util.InputMismatchException;
class BlackJack{
	public static void main(String[] args){
			//CREATING THE PIT AND PLAYERS
			welcome();
			int numPlayers = numPlayers();
			Pit pit = new Pit(numPlayers); //Starts the game by getting names
			User[] players = pit.getUsers(); //gets the whole players object
			pit.clear(); //clears console CHANGE
			userNames(players);
			pit.clear(); //clears console CHANGE
			//pit.printDealer();
			//DECK
			DynamicArray deck = new DynamicArray();
			boolean round = true;
			while(round){
				assignDeck(deck.getCard()); //RESETS DECK
				deck.getSize(); //ASSIGNS THE SIZE OF DECK
				deck.shuffle(); //SHUFFLES DECK
				pit.resetHands();//RESET HANDS
				placeBets(pit);//BETTING
				//RECIEVING CARDS
				drawFirstCards(pit,deck);
				//PLAYER OPTIONS
				turns(pit,deck);
				//DRAW LAST DEALER CARDS
				drawDealer(pit,deck);
				//CHECK IF PLAYERS ARE WINNING
				pit.checkIfWinning();
				//DECIDE IF PLAYERS WANT TO END THE GAME OR NOT.
				round = pit.playingOrNot(decisionFinish());
			}
	}
	//Determines the amount that the User wants to place a bet
	public static void placeBets(Pit pit){
		User[] players = pit.getUsers();
		for(int i = 1; i<players.length;i++){
			int totalChips = players[i].getChip();
			if(totalChips == 0){
				continue;
			}else{
				System.out.println("How many chips will you bet \033[35m"+players[i].getName()+"\033[0m? You have currently: \u001B[32m"+players[i].getChip()+"\u001B[0m");
				Scanner key = new Scanner(System.in);
				int bet = 0;
				while(bet > totalChips || bet <= 0){
					System.out.println("\033[91mHow many?\033[0m");
					try {
						bet = key.nextInt();
					}catch (InputMismatchException e){
						System.out.println("Please enter a \033[91mnumber bigger than zero\033[0m!");
						key.next();
					}
				}
				players[i].changeBet(bet);//places the amount of bet
				players[i].changeChip(players[i].getChip()-bet); //removes from the total of the user's chips
			}
		}
	}
	//After all the players have completed their turns, this method completes the dealer's cards
	public static void drawDealer(Pit pit, DynamicArray deck){
		User[] players = pit.getUsers();
		boolean bool = true;
			while(bool){
				int sum = pit.getSumHand(players[0].getHand(0));
				if(sum<=17){
					bool=pit.userDecision("h", deck, 0, 0);
				}else{
					bool=pit.userDecision("s", deck, 0, 0);
				}
			}
	}
	//The players recieve 2 cards each and the dealer gets 1
	public static void drawFirstCards(Pit pit, DynamicArray deck){
		User[] players = pit.getUsers();
		//Dealer gets 1
			players[0].addCardToHand(deck.getTop(),0); //adds wit .add **0 is the hand
			deck.removeTop(); //removes card from the top of the deck
			//players get 2
			for(int i = 1; i < players.length; i++){ 
				for(int k = 0; k<2; k++){ 
					players[i].addCardToHand(deck.getTop(),0); //adds wit .add **0 is the hand
					deck.removeTop(); //removes card from the top of the deck
				}
			}
	}
	//The method loops through all the players hands and prints them so that they can decide if they want to hit, stand or split
	public static void turns(Pit pit, DynamicArray deck){
		User[] players = pit.getUsers();
		for(int i = 1; i<players.length;i++){	
			for(int k = 0; k<players[i].getSize();k++){	
				int totalChips = players[i].getChip();
				int betChips = players[i].getBet();
				if(totalChips == 0 && betChips != 0 || totalChips != 0 && betChips == 0 || totalChips != 0 && betChips != 0){
					boolean bool = true;
					while(bool){
						System.out.println("\u001b[2J\u001b[H"); //clears screen
						pit.printDealer();
						//Displays Cards OF DEALER
						System.out.println(players[0].getName()); //prints user's name
						pit.toString(players[0].getHand(0)); //print cards
						
						//Displays Cards And Users
						System.out.println("\033[35m"+players[i].getName()+"\033[0m's \u001B[33m"+(k+1)+"\u001B[0m hand and current bet:\u001B[32m"+players[i].getBet()+"\u001B[0m"); //prints user's name
						pit.toString(players[i].getHand(k)); //print cards
						
						//(string, deck object, player#, hand#)
						bool=pit.userDecision(decision(), deck, i, k); 
					}
				}else{
					continue;
				}
			}
		}
	}
	//The method is used only for Scanner Package so that the user inputs the correct input which will return a string that will be used inside the Pit class
	public static String decision(){ //H hit S stand X split
		Scanner key = new Scanner(System.in);
		System.out.print("h (Hit)  s (Stand)  x (Split)\n   Input your option:");
		String returnString = "";
		boolean bool = true;
		while(bool){
			String input = key.next();
			if(input.equals("h")){
				returnString = "h";
				bool = false;
			}else if(input.equals("s")){
				returnString = "s";
				bool = false;
			}else if(input.equals("x")){
				returnString = "x";
				bool = false;
			}else{
				System.out.println("Please put your option correctly \033[91m(h/s/x)\033[0m");
			}
		}
		return returnString;
	}
	//The method is used only for Scanner Package so that the user inputs the correct input which will return a string that will be used inside the Pit class
	public static String decisionFinish(){ //Stay or End Game
		Scanner key = new Scanner(System.in);
		System.out.print("c (Continue Game)  q (Quit)\n   Input your option:");
		String returnString = "";
		boolean bool = true;
		while(bool){
			String input = key.next();
			if(input.equals("q")){
				returnString = "q";
				bool = false;
			}else if(input.equals("c")){
				returnString = "c";
				bool = false;
			}else{
				System.out.println("Please put your option correctly \033[91m(q/c)\033[0m");
			}
		}
		return returnString;
	}
	//The method is used only for Scanner Package so that the user inputs the correct input which will return a int that will be used inside the Pit class to determine the total players
	public static int numPlayers(){ //How many players will be playing
		Scanner key = new Scanner(System.in);
		int player = 0;
		while(player < 1 || player > 7){
			System.out.println("How many players? Input \033[91m1-7\033[0m");
			try {
				player = key.nextInt();
			}catch (InputMismatchException e){
				System.out.println("Please enter a \033[91mnumber\033[0m!");
				key.next();
			}
		}
		return player;
	}
	//The method is used only for Scanner Package so that the user inputs name and creates a User by the help of a constructor
	public static void userNames(User[] players){
		Scanner key = new Scanner(System.in);
		for(int i = 1; i<=players.length-1; i++){
			System.out.println("\u001B[33m["+i+"]\u001B[0m Input Name: ");
			String name = key.next();
			User player = new User(name); 
			players[i] = player;
			}
	}
	//Method used to assign all the necessary cards to form a deck of size 52. It is also used to reset the deck when a round ends
	public static void assignDeck(Card[] cards){
				//creates an array of enums (0-4 is ranks and 4-8 is suites)
		Symbol[] symbols = Symbol.values();
				//loops through all the suites (4)
		for(int j=4, l=0; j<=7; j++){
				//assign only value cards 2-10(No K,Q,J,A)
			for(int i = 2; i <= 10; i++){
				Card card = new Card(symbols[j],i);
				cards[l] = card;
				l++;
			}
				//assigns ranks (K,Q,J,A)
			for(int k = 0; k < 4; k++){
				if(l < cards.length){
					if(k == 0){
					Card card = new Card(symbols[j],symbols[k],1); //was 11 before
					cards[l] = card;
					l++;
					}else{
						Card card = new Card(symbols[j],symbols[k],10);
						cards[l] = card;
						l++;
					}
				}else{
					break;
				}
			}
		}
	}
	//Prints the welcome message
	public static void welcome(){
		String ylw = "\u001B[33m";
		String ble = "\u001B[34m";
		String rest = "\u001B[0m";
		String author = "\nby Chiril Barba";
		String screen = "\u001b[2J\u001b[H";
		String bj = """
						88888                            888888             
						8    8   e     eeeee eeee e   e  8    8 eeeee eeeee 
						8eeee8ee 8     8   8 8  8 8   8  8e     8   8   8   
						88     8 8e    8eee8 8e   8eee8e 88     8eee8   8e  
						88     8 88    88  8 88   88   8 88   e 88  8   88  
						88eeeee8 88eee 88  8 88e8 88   8 88eee8 88  8   88  
						 """;
		System.out.println(screen+ylw+bj+ble+author+rest);
	}
}