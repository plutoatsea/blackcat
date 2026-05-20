class User{
	private String name; // Name of the Player
	private int chip; //amount of player's chips
	private int chipBet; //amount that player placed a bet
	private DynamicArray[] hands; //A player can have many hands (used for split)
	private int size; //the length of the Card[]
	//Constructor takes user input to define User
	public User(String name){
		this.name = name;
		this.chip = 50;
		this.hands = new DynamicArray[3]; //max split is 3 times
		for(int i = 0; i<3; i++){
			hands[i] = new DynamicArray();
		}
		this.size=1;
	}
	//This overloading constructer is used only to create the dealer User
	public User(){
		this.name = "Dealer";
		this.hands = new DynamicArray[1];
		hands[0] = new DynamicArray();
	}	
	//Adds the size of the length of how many hands does a User have
	public void addHand(){
		this.size++;
	}
	//Resets the Hand length to the original size of 1
	public void resetSize(){
		this.size = 1;
	}
	//Gets the size length of hands[] 
	public int getSize(){
		return this.size;
	}
	//Gets the bet amount from the User
	public int getBet(){
		return this.chipBet;
	}
	//Changes the bet to another value
	public void changeBet(int bet){
		this.chipBet = bet;
	}
	//Resets bet to 0
	public void resetBet(){
		this.chipBet = 0;
	}
	//This retrives only the hand[] depending on what hand index
	public Card[] getHand(int i){
		return this.hands[i].getCard();
	}
	//This retrieves only the hand DynamicArray (same as getHand, but used to access easily the object's method)
	public DynamicArray getArray(int i){
		return this.hands[i];
	}
	//Gets the name of the player
	public String getName(){
		return this.name;
	}
	//Gets the total amount of chips owned by the player
	public int getChip(){
		return this.chip;
	}
	//Changes the total amount of chips owned by the player
	public void changeChip(int chip){
		this.chip = chip;
	}
	//Adds a Card depending on what hand index
	public void addCardToHand(Card card, int index) {
        this.hands[index].add(card);
    }
}