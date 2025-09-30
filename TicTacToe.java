import java.util.Scanner;
import java.util.Random;

public class TicTacToe {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    static char humanPlayer = 'X';
    static char aiPlayer = 'O';

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean gameEnded = false;

        printBoard();

        while (!gameEnded) {
            
            System.out.println("Your move (row and column: 0-2): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            if (row < 0 || col < 0 || row > 2 || col > 2 || board[row][col] != ' ') {
                System.out.println("Invalid move! Try again.");
                continue;
            }

            board[row][col] = humanPlayer;
            printBoard();

            if (checkWinner(humanPlayer)) {
                System.out.println("You win!");
                break;
            }
            if (isBoardFull()) {
                System.out.println("Draw!");
                break;
            }


            System.out.println("AI's move:");
            int[] aiMove = getBestMove();
            board[aiMove[0]][aiMove[1]] = aiPlayer;
            printBoard();

            if (checkWinner(aiPlayer)) {
                System.out.println("AI wins!");
                break;
            }
            if (isBoardFull()) {
                System.out.println("Draw!");
                break;
            }
        }

        scanner.close();
    }

    // Print the board
    public static void printBoard() {
        System.out.println("Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println("--+---+--");
        }
    }

    // Check winner
    public static boolean checkWinner(char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0]==player && board[i][1]==player && board[i][2]==player) return true;
            if (board[0][i]==player && board[1][i]==player && board[2][i]==player) return true;
        }
        if (board[0][0]==player && board[1][1]==player && board[2][2]==player) return true;
        if (board[0][2]==player && board[1][1]==player && board[2][0]==player) return true;
        return false;
    }

    // Check if board is full
    public static boolean isBoardFull() {
        for (int i=0;i<3;i++)
            for (int j=0;j<3;j++)
                if (board[i][j]==' ') return false;
        return true;
    }

    // AI logic
    public static int[] getBestMove() {
        // 1. Check if AI can win
        for (int i=0;i<3;i++) {
            for (int j=0;j<3;j++) {
                if (board[i][j]==' ') {
                    board[i][j] = aiPlayer;
                    if (checkWinner(aiPlayer)) return new int[]{i,j};
                    board[i][j] = ' ';
                }
            }
        }
        // 2. Block human win
        for (int i=0;i<3;i++) {
            for (int j=0;j<3;j++) {
                if (board[i][j]==' ') {
                    board[i][j] = humanPlayer;
                    if (checkWinner(humanPlayer)) {
                        board[i][j]=' ';
                        return new int[]{i,j};
                    }
                    board[i][j]=' ';
                }
            }
        }
        // 3. Otherwise pick random empty spot
        Random rand = new Random();
        int r, c;
        do {
            r = rand.nextInt(3);
            c = rand.nextInt(3);
        } while (board[r][c]!=' ');
        return new int[]{r,c};
    }
}
