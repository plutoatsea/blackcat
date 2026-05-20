class Card{
	private Symbol suite;	//Shows the symbols Clubs,Diamonds....
	private String rank; 	//Only show if it is Q,K,J,A
	private int value; 		//what number is represented
	//Constructor takes input to create a card (will be used in DynamicArray)
	public Card(Symbol suite, Symbol rank, int value){
		this.suite = suite;
		this.rank = rank+"";
		this.value = value;
	}
	//Overloading Constructor
	public Card(Symbol suite, int value){
		//Assigns only cards with values (no J,Q,K,A)
		if(value != 10){
			this.rank = value+"";
			this.value = value;
			this.suite = suite;
		}else{
			this.rank = "X";
			this.value = value;
			this.suite = suite;
		}
	}		
	//Gets value from Card
	public int getValue(){
		return this.value;
	}
	//Gets the suite from Card
	public Symbol getSuite(){
		return this.suite;
	}		
	//Gets rank from Card
	public String getRank(){
		return this.rank;
	}		
	//Changes the value from Card
	public void changeValue(int value){
		this.value = value;
	}
}