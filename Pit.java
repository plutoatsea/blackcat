class Pit{
	private User[] users; //BlackJack can have many players
	//The constructor creates the players from user's input
	public Pit(int players){
		User dealer = new User();
		this.users = new User[players+1]; //because the dealer will be included too
		this.users[0] = dealer; //the dealer is in the 0 index
	}
	//Gets the User[] from private field
	public User[] getUsers(){
		return this.users;
	}
	//Method resets all the players and dealer's cards
	public void resetHands(){
		User[] players = this.users;
		for(int i = 1; i<players.length;i++){	
			for(int k = 0; k<players[i].getSize();k++){
				for(int j = 0; j<players[i].getArray(k).getSize()+10; j++){//getSize+10 fixes the issue that a card isint completly reset
					players[i].getHand(k)[j]=null;
				}
				players[i].getArray(k).getSize(); //current size of DynamicArray = 0
			}
			players[i].resetSize(); //size of hand array is 1
		}
		for(int k = 0; k<players[0].getArray(0).getSize()+10;k++){ //getSize+10 fixes the issue that a card isint completly reset
			players[0].getHand(0)[k]=null;
		}
	}
	//Method checks and compares if the user's hand is better than the dealer's
	public boolean checkIfWinning(){
		User[] players = this.users;
		clear();
		//Displays Cards OF DEALER
		System.out.println(players[0].getName()); //prints user's name
		toString(players[0].getHand(0)); //print cards
		for(int i = 1; i<players.length;i++){
			int totalChips = players[i].getChip();
			int betChips = players[i].getBet();
			if(totalChips == 0 && betChips != 0 || totalChips != 0 && betChips == 0 || totalChips != 0 && betChips != 0 ){
				for(int k = 0; k<players[i].getSize();k++){	
					int bet = players[i].getBet();
					int chips = players[i].getChip();				
					int playerSum = getSumHand(this.users[i].getHand(k));
					int dealerSum = getSumHand(this.users[0].getHand(0));
					System.out.println("\033[35m"+players[i].getName()+"\033[0m's \u001B[33m"+(k+1)+"\u001B[0m hand     Total value: "+playerSum); //prints user's name
					if(playerSum<dealerSum && dealerSum>21 && playerSum<=21||playerSum>dealerSum && dealerSum<21 && playerSum<=21){
						players[i].changeChip((bet*2)+chips);
						System.out.println("Won!");
					}else if(playerSum == dealerSum && playerSum <= 21){
						players[i].changeChip(bet+chips);
						System.out.println("Draw!");
					}else{
						System.out.println("Lost!");
					}
				}
				players[i].resetBet();
			}else{
				continue;
			}
		}
		return true;
	}
	//Method is used to decide which player will chose to hit, stand or split their deck
	public boolean userDecision(String input, DynamicArray deck, int player, int handNumber){
		boolean bool = true;
		int sum = getSumHand(this.users[player].getHand(handNumber)); //calculates sum
		if(sum <= 21){ //options can be made if sum <= 21
			if(input.equals("h")){//HIT
				if(sum < 21){ //cannot allow to hit more if sum is more and equal to 21
					this.users[player].addCardToHand(deck.getTop(),handNumber);
					deck.removeTop(); //removes card from the top of the deck
					bool = true;
				}else{
					bool = false;
				}
			}else if(input.equals("s")){//STAND				
				bool = false;
			}else if(input.equals("x")){//SPLIT
				if(this.users[player].getSize() < 3){
					Card[] handSplit = this.users[player].getHand(handNumber);
					if(this.users[player].getChip()>=this.users[player].getBet() && handSplit[1] != null && handSplit[0].getValue() == handSplit[1].getValue() && handSplit[0].getRank().equals(handSplit[1].getRank())){
						this.users[player].changeChip(this.users[player].getChip()-this.users[player].getBet()); //when split, same previous bet is substracted from total player chips.
						this.users[player].addHand();
						this.users[player].addCardToHand(this.users[player].getHand(handNumber)[1],this.users[player].getSize()-1);
						this.users[player].getArray(handNumber).removeTop(); 
						deck.removeTop();
						bool = true;
					}else{
						System.out.println("Cannot split this hand");
						bool = true;
					}
				}else{
					System.out.println("The maximum number of hands are reached");
					bool = true;
				}
			}
		}else{
			bool=false;
		}
				return bool;
	}
	//The method determines if the players will play again (if no bets, they can't play and their turn is skipped) or they want to quit or continue game 
	public boolean playingOrNot(String input){
		boolean bool = true;
		if(input.equals("c")){
			int sumChips = 0;
			for(int i = 1; i<this.users.length; i++){
				sumChips+=this.users[i].getChip();
			}
			if(sumChips == 0){
				bool=false;
				clear();
				noBetsLeft();
				end();
			}else{
				bool=true;
			}
		}else if(input.equals("q")){				
			bool = false;
			clear();
			end();
		}
		return bool;
	}
	//A method that sums the values in a hand including changing the ace value
	public int getSumHand(Card[] hand){ 
		int sum = 0;
		int numAces = 0;
		for(int i = 0; i < hand.length && hand[i] != null; i++){
			int cardValue = hand[i].getValue();
			if(cardValue == 1){
				numAces++;
				sum += 11;
			}else if (cardValue > 10){
				sum += 10;
			}else {
				sum += cardValue;
			}
		}
		while(numAces > 0 && sum > 21){
			sum -= 10;
			numAces--;
		}
		return sum;
	}
	//A method that is made for the toString method because it turns the sum int value to a String
	public String stringSumHand(int sum){
		if(sum>=10){
			return ""+sum;
		}else{
			return "0"+sum;
		}
	}
	//Print the entire hand of the user or the dealer
	public void toString(Card[] cards){
		int length = 0;
		for(int k = 0; k < cards.length; k++){
			if(cards[k] == null){
				length = k;
				break;
			}
		}
		String hand = "      ";
		for(int i = 0; i<length;i++){
			hand+="+---+ ";
		}
		hand+="\n      ";
		for(int j = 0; j<length;j++){ //replace 5 with array length ltr
			hand+="|"+cards[j].getRank()+"  | ";
		}
		hand+="\n  \u001B[33m"+stringSumHand(getSumHand(cards))+"\u001B[0m  ";
		for(int j = 0; j<length;j++){ //replace 5 with array length ltr
			hand+="| "+cards[j].getSuite()+" | ";
		}
		hand+="\n      ";
		for(int j = 0; j<length;j++){ //replace 5 with array length ltr
			hand+="|  "+cards[j].getRank()+"| ";
		}
		hand+="\n      ";
		for(int i = 0; i<length;i++){
			hand+="+---+ ";
		}
		System.out.println(hand);
	}
	//Prints the dealer
	public void printDealer(){
		System.out.println("           ,     ,");
		System.out.println("   	   |\\___/|");
		System.out.println("  	  /       \\");
		System.out.println(" 	 /  _   _  \\");
		System.out.println(" 	 \\==  Y  ==/");
		System.out.println(" 	 /`- _^_ -'\\");
		System.out.println("	/           \\");
		System.out.println("-----------------------------");
	}
	//CLears the screen
	public void clear(){
		String screen = "\u001b[2J\u001b[H";
		System.out.println(screen);
	}
	//Prints "no bets..." in playingOrNot() when all the players dont have any bets left
	public void noBetsLeft(){
		System.out.println("""
		   ,--.            ,--.                      
,--,--,  ,---.     |  |-.  ,---. ,-'  '-. ,---.              
|      \\| .-. |    | .-. '| .-. :'-.  .-'(  .-'              
|  ||  |' '-' '    | `-' |\\   --.  |  |  .-'  `).--..--..--. 
`--''--' `---'      `---'  `----'  `--'  `----' '--''--''--' 
		
		""");
	}
	//Prints "thx for playing!" in playingOrNot() when all the players dont have any bets left and when they decide to quit game
	public void end(){
		System.out.println("""
                                                                                                        ,---. 
,--------.,--.                    ,---.                         ,--.                 ,--.               |   | 
'--.  .--'|  ,---. ,--.  ,--.    /  .-' ,---. ,--.--.     ,---. |  | ,--,--.,--. ,--.`--',--,--,  ,---. |  .' 
   |  |   |  .-.  | \\  `'  /     |  `-,| .-. ||  .--'    | .-. ||  |' ,-.  | \\  '  / ,--.|      \\| .-. ||  |  
   |  |   |  | |  | /  /.  \\     |  .-'' '-' '|  |       | '-' '|  |\\ '-'  |  \\   '  |  ||  ||  |' '-' '`--'  
   `--'   `--' `--''--'  '--'    `--'   `---' `--'       |  |-' `--' `--`--'.-'  /   `--'`--''--'.`-  / .--.  
                                                         `--'               `---'                `---'  '--'  	
		""");
	}
}