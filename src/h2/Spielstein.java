package h2;

public class Spielstein {
	private int currentRow;
	private int currentCol;
	private Spielbrett brett;

	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.brett = brett;
		currentRow = indexRow;
		currentCol = indexCol;
	}

	public int getCurrentRow() {
		return currentRow;
	}

	public int getCurrentCol() {
		return currentCol;
	}

	private boolean movesOut() {
		char d = brett.getBrett()[currentRow][currentCol].getDirection();
		int dim = brett.getDim();

		return (d == 'U' && currentRow == 0) || (d == 'D' && currentRow == dim - 1) || (d == 'L' && currentCol == 0)
				|| (d == 'R' && currentCol == dim - 1);
	}

	public void go(int n) {
		for (int i = 0; i < n; i++) {
			Feld f = brett.getBrett()[currentRow][currentCol];

			if (f.isBoese() || movesOut()) {
				continue;
			}

			switch (f.getDirection()) {
			case 'U':
				currentRow--;
				break;
			case 'D':		
				currentRow++;
				break;
			case 'L':
				currentCol--;
				break;
			case 'R':
				currentCol++;
				break;
			}
		}
	}
}
