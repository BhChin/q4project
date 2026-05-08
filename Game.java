
public class Game {
	private Human[][] board;
	
	public Game(Human[][] board) {
		this.board=board;
	}
	// places down a new human in the array
	public void place(int row, int col, Human fart) {
		board[row][col]=fart;
	}
	
	//Probably just for girls, moves a human 1 tile to the left (closer to the target)
	public void advance(Human fart) {
		board[fart.getRow()][fart.getCol()-1]=fart; 
		board[fart.getRow()][fart.getCol()]=null;
		fart.setCol(fart.getCol()-1);
	}

}
