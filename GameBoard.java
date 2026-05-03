import com.sun.org.apache.xpath.internal.operations.Bool;
import sun.text.resources.hr.FormatData_hr;
import java.util.ArrayList;

public class GameBoard {
	private int[][] grid;
	int score;

	public GameBoard(int width, int height) {
		grid = new int[height][width];
		score = 0;

		for (int row = 0; row < grid.length; row++) {
			for (int col = 0; col < grid[0].length; col++) {
				grid[row][col] = (int) (Math.random()*5+1);
			}
		}
	}

	public int[][] getGrid() {
		return grid;
	}

	public void move(int startRow, int startCol, int targetRow, int targetCol) {
		if (isInGrid(startRow, startCol) && isInGrid(targetRow, targetCol)) {
			if (targetCol == startCol || targetRow == startRow) {
				if ((targetRow == startRow + 1 || targetRow == startRow - 1) || (targetCol == startCol + 1 || targetCol == startCol - 1)) {
					int startVal = grid[startRow][startCol];
					int targetVal = grid[targetRow][targetCol];

					grid[startRow][startCol] = targetVal;
					grid[targetRow][targetCol] = startVal;

					if (!crushCandyHorizontal(startVal, targetRow, targetCol)) {
						grid[startRow][startCol] = startVal;
						grid[targetRow][targetCol] = targetVal;
					}

					System.out.println("Score: " + score);
				}
			}
		}
	}

	public boolean crushCandyHorizontal(int candyVal, int targetRow, int targetCol) {
		ArrayList<Integer> candyRow = new ArrayList<>();
		candyRow.add(targetCol);

		if (targetCol > 0 && grid[targetRow][targetCol - 1] == candyVal) {
			candyRow.add(targetCol-1);
			for (int col = targetCol - 2; col >= 0; col--) {
				if (grid[targetRow][col] == candyVal) {
					candyRow.add(col);
				} else {
					break;
				}
			}
		}
		if (targetCol < grid[0].length - 1 && grid[targetRow][targetCol + 1] == candyVal) {
			candyRow.add(targetCol+1);
			for (int col = targetCol + 2; col < grid[0].length; col++) {
				if (grid[targetRow][col] == candyVal) {
					candyRow.add(col);
				} else {
					break;
				}
			}
		}

		if (candyRow.size() >= 3) {
			int startingCol = candyRow.get(0);
			for (int i = 0; i < candyRow.size(); i++) {
				if (startingCol > candyRow.get(i)) {
					startingCol = candyRow.get(i);
				}
			}

			for (int row = targetRow; row > 0; row--) {
				for (int col = startingCol; col < candyRow.size() + startingCol; col++) {
					grid[row][col] = grid[row - 1][col];
				}
			}
			for (int col = startingCol; col < candyRow.size() + startingCol; col++) {
				grid[0][col] = (int) (Math.random()*5+1);
			}

			score += candyRow.size() - 2;
			System.out.println("Horizontal score :D");
			return true;
		}
		System.out.println("Checking vertical...");
        return crushCandyVertical(candyVal, targetRow, targetCol);
	}

	public boolean crushCandyVertical(int candyVal, int targetRow, int targetCol) {
		ArrayList<Integer> candyCol = new ArrayList<>();
		candyCol.add(targetRow);

		if (targetRow < grid.length - 1 && grid[targetRow + 1][targetCol] == candyVal) {
			candyCol.add(targetRow+1);
			for (int row = targetRow + 2; row < grid.length; row++) {
				if (grid[row][targetCol] == candyVal) {
					candyCol.add(row);
				} else {
					break;
				}
			}
		}
		if (targetRow > 0 && grid[targetRow - 1][targetCol] == candyVal) {
			candyCol.add(targetRow-1);
			for (int row = targetRow - 2; row >= 0; row--) {
				if (grid[row][targetCol] == candyVal) {
					candyCol.add(row);
				} else {
					break;
				}
			}
		}

		if (candyCol.size() >= 3) {
			int endingRow = candyCol.get(0);
			for (int i = 0; i < candyCol.size(); i++) {
				if (endingRow < candyCol.get(i)) {
					endingRow = candyCol.get(i);
				}
			}

			for (int i = endingRow; i >= 0; i--) {
				if (i - candyCol.size() >= 0) {
					grid[i][targetCol] = grid[i - candyCol.size()][targetCol];
				} else {
					grid[i][targetCol] = (int) (Math.random() * 5 + 1); // randomize top row
				}
			}

			score += candyCol.size() - 2;
			System.out.println("Vertical score :D");
			return true;
		}
		System.out.println("Invalid move");
		return false;
	}

	public boolean isGameOver() {

		return false;
	}

	public boolean isInGrid(int row, int col) {
		return row <= grid.length && col <= grid[0].length;
	}
}