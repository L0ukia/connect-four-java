
import java.util.Scanner;

public class Game {
	private int rows,columns;
	private char[][] board;

	public Game() {
		
	}
	public void setDimensions(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        this.board = new char[rows][columns];
    }
	
	public int checkRows(Scanner scanner) {
		int rows;
		
		while (true) {
            System.out.printf("Please enter the number of rows: ");
            rows = scanner.nextInt();
            if (rows <= 4) {
                break;
            }
            System.out.println("Incorrect input. Try again.");
            
        }
        return rows;
    }
	
	
	public int checkColumns(Scanner scanner) {
		int columns;
		 while (true) {
	            System.out.printf("Please enter the number of columns : ");
	            columns = scanner.nextInt();
	            if (columns <= 15) {
	                break;
	            }
	            System.out.println("Incorrect input. Try again.");
	        }
	        return columns;
			
	}
	public void initializeBoard() {
		
		for(int i=0; i<rows; i++)
			for(int j=0; j<columns; j++) {
				board[i][j]='-';
		}
		
	}
	
	public void displayBoard() {
		 for (int i = 0; i < rows; i++) {
	            System.out.print("| ");
	            for (int j = 0; j < columns; j++) {
	                System.out.print(board[i][j] + " ");
	            }
	            System.out.println("|");
	        }
	        System.out.println("-".repeat(columns * 2 + 3));
	        for (int i = 1; i <= columns; i++) {
	            System.out.print(i + " ");
	        }
	        System.out.println();
	    }
	
	
	public boolean placeChip(int column, char chip) {
		
		if (column < 0 || column >= columns) {
            return false;
        }
        for (int row = rows - 1; row >= 0; row--) {
            if (board[row][column] == '-') {
                board[row][column] = chip;
                return true;
            }
        }
		return false;
	}
	
	public boolean checkForWin(char chip) {
		
		for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                if (col <= columns - 4 && checkDirection(row, col, 0, 1, chip)) {
                	return true;}
                if (row <= rows - 4 && checkDirection(row, col, 1, 0, chip)) {
                	return true;}
                if (row <= rows - 4 && col <= columns - 4 && checkDirection(row, col, 1, 1, chip)) {
                	return true;}
                if (row >= 3 && col <= columns - 4 && checkDirection(row, col, -1, 1, chip)) {
                	return true;}
            }
		
		}
		return false;
	}

	
	
	private boolean checkDirection(int row, int col, int rowInc, int colInc, char chip) {
		 for (int i = 0; i < 4; i++) {
	            if (board[row + i * rowInc][col + i * colInc] != chip) {
	                return false;
	            }
	        }
		return false;
		
		}
	
	public boolean isBoardFull() {
		 for (int i = 0; i < columns; i++) {
	            if (board[0][i] == '-') {
	                return false;
	            }
	        }
		return false;
	}
		
}
