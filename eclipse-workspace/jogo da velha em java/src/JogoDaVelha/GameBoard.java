package JogoDaVelha;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;



@SuppressWarnings("serial")
public class GameBoard  extends JFrame{

	private JButton[][] button = new JButton [3][3];
	private String [][] board = new String [3][3];
	private JPanel painel = new JPanel();
	private Player currentPlayer;
	
	
	public GameBoard() {
		setTitle("JOGO DA VELHA ");
		setSize(400,400);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new GridLayout(3,3));
		currentPlayer = Player.X;
		iniciarquadro();
		
		setVisible(true);
		
	}

	private void iniciarquadro() {
		
		Font font = new Font("Arial", Font.BOLD, 80);
		
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				board [i][j] = "";
				button[i][j] = new JButton();
				button[i][j].setFont(font);
				button[i][j].setFocusPainted(false);
				button[i][j].setBackground(Color.WHITE);
				button[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK,2));
				
				int row = i, col = j;
				button[i][j].addActionListener(e -> movimento(row, col));
				add(button[i][j]);
			}
		}	
	}
	
	private void movimento(int row, int col) {
		if (!board[row][col].isEmpty()) return; 
		
		String symbol =  currentPlayer.toString();
		board[row] [col] = symbol;
		button[row] [col].setText(symbol);
		
		if(GameLogin. checkwin(board, symbol)) {
			JOptionPane.showMessageDialog(this, " Jogador " + symbol + " venceu!!!");
			resetaGame();
		}else if (GameLogin.checkDraw(board)) {
			JOptionPane.showMessageDialog(this, "Deu velha!!!");
			resetaGame();
		}else {
			currentPlayer = (currentPlayer == Player. X) ? Player.O : Player.X;	
		}

	}
	
	private void resetaGame() {
		currentPlayer = Player.X;
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				board [i][j] = "";
				button [i][j]. setText("");
			}
			
		}
	}
	
}
