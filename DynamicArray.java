import java.util.Random;

class DynamicArray{
	private Card[] cards;
	private int size;
	//Creates a default array of 100
	public DynamicArray(){
		this.cards = new Card[100];
	}
	//Gets the Card Array
	public Card[] getCard(){ 
		return cards;
	}
	//Has the purpose of adding Card in a Card[]
	public void add(Card card) { 
		int size = this.size;
		this.cards[size] = card;
		this.size = size + 1;
	}
	//Removes Card and the size length of the Card[]
	public void removeTop(){ 
		this.cards[this.size-1] = null;
		size--;
	}			
	//Gets the top of Card in Card[] by using the assigned size
	public Card getTop(){
		return this.cards[this.size-1];
	}
	//Gets the size and updates the current size of the Card[]
	public int getSize(){
		int first = 0;
		int last = this.cards.length-1;
		int mid = 0;
		while(first<=last){
			mid=(first+last)/2;
			if(this.cards[mid]==null && (mid == 0 || this.cards[mid-1] != null)){
				break;
			}else if(this.cards[mid]==null){
				last = mid - 1;
			}else{
				first = mid + 1;
			}
		}
		return this.size=mid;
	}
	//Shuffles the Card[] with the help of Random package
	public void shuffle(){
			Random random = new Random();
			Card[] ar1 = new Card[size];
			for(int i=0; i<size;i++){
					int randNumber;
					do {
						randNumber = random.nextInt(size);
					}
					while (ar1[randNumber] != null);
					ar1[randNumber] = this.cards[i];
			}
			for(int j = 0; j<size; j++){
				this.cards[j] = ar1[j];
			}
	}
}