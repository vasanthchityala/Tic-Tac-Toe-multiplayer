import java.util.*;

/**
 * TicTacToeTiny
 * --------------
 * A simple 2-player command-line Tic Tac Toe game.
 *
 * Features:
 * - 3x3 board displayed after each move
 * - Two players: X and O (X starts first)
 * - Input validation (ensures valid and empty cell)
 * - Win and draw detection
 *
 * Instructions for Players:
 * --------------------------
 * 1. The board is a 3x3 grid with rows and columns numbered 0, 1, and 2.
 * 2. On your turn, enter your move as two numbers separated by a space.
 *    Example: "0 2" means row 0 and column 2.
 * 3. You can only choose empty cells.
 * 4. The first player to align 3 marks in a row, column, or diagonal wins.
 * 5. If all cells are filled with no winner, the game ends in a draw.
 */

public class TicTacToe {
    // 3x3 character board initialized with spaces
    static char[][] b = new char[3][3];
    // Current player ('X' or 'O')
    static char p = 'X';

    public static void main(String[] a) {
        // Initialize all board cells as empty (' ')
        for (char[] r : b) Arrays.fill(r, ' ');

        Scanner sc = new Scanner(System.in);

        // Display welcome message and instructions
        System.out.println("=====================================");
        System.out.println("        TIC TAC TOE - Java CLI       ");
        System.out.println("=====================================");
        System.out.println("Instructions:");
        System.out.println("- Enter moves as: row col (0..2)");
        System.out.println("- Example: '1 2' means row 1, column 2");
        System.out.println("- Player X starts first!");
        System.out.println("=====================================\n");

        // Main game loop (runs until someone wins or it's a draw)
        while (true) {
            // Show current board
            print();

            int r = -1, c = -1;

            // Input validation loop
            while (true) {
                System.out.print("Player " + p + " > ");
                String[] s = sc.nextLine().trim().split("\\s+");

                if (s.length == 2) {
                    try {
                        r = Integer.parseInt(s[0]);
                        c = Integer.parseInt(s[1]);
                        // Check bounds and empty cell
                        if (r >= 0 && r < 3 && c >= 0 && c < 3 && b[r][c] == ' ') break;
                    } catch (Exception ignored) {}
                }
                System.out.println("❌ Invalid move! Enter two numbers (0..2) for an empty cell.");
            }

            // Place player's symbol on the board
            b[r][c] = p;

            // Check if the current player has won
            if (win(p)) {
                print();
                System.out.println("🎉 Player " + p + " wins! 🎉");
                return;
            }

            // Check if the board is full (draw)
            if (full()) {
                print();
                System.out.println("🤝 It's a draw!");
                return;
            }

            // Switch player turn
            p = (p == 'X') ? 'O' : 'X';
        }
    }

    /**
     * Prints the current Tic Tac Toe board.
     */
    static void print() {
        System.out.println("\n +---+---+---+");
        for (int i = 0; i < 3; i++) {
            System.out.println(" | " + b[i][0] + " | " + b[i][1] + " | " + b[i][2] + " |");
            System.out.println(" +---+---+---+");
        }
    }

    /**
     * Checks if the given player (x) has won.
     * Winning condition: 3 marks in a row, column, or diagonal.
     */
    static boolean win(char x) {
        for (int i = 0; i < 3; i++)
            if ((b[i][0] == x && b[i][1] == x && b[i][2] == x) || // Row win
                (b[0][i] == x && b[1][i] == x && b[2][i] == x))   // Column win
                return true;
        // Diagonals
        return (b[0][0] == x && b[1][1] == x && b[2][2] == x) ||
               (b[0][2] == x && b[1][1] == x && b[2][0] == x);
    }

    /**
     * Checks if the board is completely filled.
     */
    static boolean full() {
        for (char[] r : b)
            for (char v : r)
                if (v == ' ') return false;
        return true;
    }
}