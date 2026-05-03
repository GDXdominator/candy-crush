import processing.core.*;

public class RunGraphicalGame extends PApplet {
	GameBoard game;
	Display display;
	Location startLocation, targetLocation;
	int clickCounter = 0;
	int startRow, startCol, targetRow, targetCol;

	public void settings() {
		size(640, 550);
	}

	public void setup() {
		game = new GameBoard(6, 6);
		display = new Display(this, 10, 10, 400, 400);


		display.setColor(1, color(255, 55, 55));
		display.setColor(2, color(55, 255, 55));
		display.setColor(3, color(5, 55, 255));
		display.setColor(4, color(255, 255, 55));
		display.setColor(5, color(55, 255, 255));
		display.setColor(0, color(205));


		display.initializeWithGame(game);
	}

	@Override
	public void draw() {
		background(200);
		display.drawGrid(game.getGrid()); // display the game
	}

	public void mouseReleased() {
		clickCounter ++;
		if(clickCounter == 1){
			startLocation = display.gridLocationAt(mouseX, mouseY);
			startRow = startLocation.getRow();
			startCol = startLocation.getCol();
		} else if(clickCounter == 2){
			targetLocation = display.gridLocationAt(mouseX, mouseY);
			targetRow = targetLocation.getRow();
			targetCol = targetLocation.getCol();
			game.move(startRow, startCol, targetRow, targetCol);
			clickCounter = 0;
		}
	}

	public void keyReleased() {
		if (key == 'r') {
			setup();
		}
	}

	public static void main(String[] args) {
		PApplet.main(new String[] {"RunGraphicalGame"});
	}
}