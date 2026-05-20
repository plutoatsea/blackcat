public enum Symbol{
	A{//Ace
		public String toString(){
			return "A";	
		}
	},
	K{//King
		public String toString(){
			return "K";
		}
	},
	J{//Jack
		public String toString(){
			return "J";
		}
	},
	Q{//Queen
		public String toString(){
			return "Q";
		}
	},
	C{//clubs
		public String toString(){
			return "\033[95mC\033[0m";
		}
	},
	S{//spades
		public String toString(){
			return "\033[94mS\033[0m";
		}
	},
	D{//diamonds
		public String toString(){
			return "\033[31mD\033[0m";
		}
	},
	H{//hearts
		public String toString(){
			return "\033[91mH\033[0m";
		}
	}
}