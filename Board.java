
public class Board {
	boolean[][] skib= new boolean[5][8];
	
	public Board() {
		for(int i = 0; i<5;i++) {
			for(int k = 0; k<8;k++) {
				skib[i][k] = false;
			}
		}
	}
	public boolean isVacant(int row, int col) {
		if(skib[row][col]==false) {
			return true;
		}
		else {
			return false;
		}
	}
	public void add(int row, int col) {
		skib[row][col]=true;
	}

}
