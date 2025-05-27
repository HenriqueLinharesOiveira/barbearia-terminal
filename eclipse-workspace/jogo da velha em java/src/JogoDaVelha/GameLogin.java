package JogoDaVelha;

import java.util.Iterator;

public class GameLogin {

	public static boolean checkwin(String [][] board, String playerSymbol){
		
		//linha
		for (int i = 0; i < 3; i++) {
			if(playerSymbol.equals(board [i][0])&&
			  playerSymbol.equals(board [i][1])&&
			  playerSymbol.equals(board [i][2])) { return true;
					 
			}
		}
		
		//coluna
	    for (int j = 0; j < 3; j++) {
		if(playerSymbol.equals(board[0][j])&&
		playerSymbol.equals(board[1][j])&&
		playerSymbol.equals(board[2][j])){
			return true;
		}
	    }
	
	    // diagonal principal
	    if(playerSymbol.equals(board[0][0])&&
	    playerSymbol.equals(board[1][1])&&
	    playerSymbol.equals(board[2][2])){
	    	return true;
	    }

	    //diagonal secundaria
	    if(playerSymbol.equals(board[0][2])&&
	    playerSymbol.equals(board[1][1])&&
	    playerSymbol.equals(board[0][2])){
	    	return true;
	    }
	    
	 return false;   
	}
	
	public static boolean checkDraw(String[][] board) {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (board[i][j]. isEmpty()) {
					return	false;
				}
			}
		}
		return true;
	}
}
			
		