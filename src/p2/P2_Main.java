package p2;
import java.util.Arrays;

public class P2_Main {

    public static int[][] grid = new int[3][3];

    public static void main(String[] args) {

        // Minen setzen (-1)
        grid[0][1] = -1;
        grid[1][2] = -1;
        grid[2][2] = -1;

        // Zahlen berechnen
        fillNumbers();

        // Grid ausgeben
        printGrid();
    }

    // Berechnet für alle 0-Zellen die Anzahl benachbarter Minen
    public static void fillNumbers() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] != -1) {
                    grid[i][j] = countAdjacentMines(i, j);
                }
            }
        }
    }

    // Zählt benachbarte -1-Zellen
    public static int countAdjacentMines(int row, int col) {
        int count = 0;

        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {

                if (i >= 0 && i < 3 && j >= 0 && j < 3) {
                    if (!(i == row && j == col) && grid[i][j] == -1) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    // Gibt das Grid formatiert aus
    public static void printGrid() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}
