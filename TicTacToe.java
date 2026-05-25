import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
            {'1','2','3'},
            {'4','5','6'},
            {'7','8','9'}
    };

    static Scanner sc = new Scanner(System.in);

    static void printBoard() {

        System.out.println();

        for(int i=0;i<3;i++) {

            System.out.println(
                    board[i][0] + " | " +
                    board[i][1] + " | " +
                    board[i][2]
            );

            if(i<2)
                System.out.println("--|---|--");
        }

        System.out.println();
    }

    static boolean placeMove(int pos, char player) {

        int row = (pos-1)/3;
        int col = (pos-1)%3;

        if(board[row][col]=='X' ||
                board[row][col]=='O') {
            return false;
        }

        board[row][col]=player;

        return true;
    }

    static boolean checkWinner(char player){

        for(int i=0;i<3;i++){

            if(board[i][0]==player &&
                    board[i][1]==player &&
                    board[i][2]==player)
                return true;

            if(board[0][i]==player &&
                    board[1][i]==player &&
                    board[2][i]==player)
                return true;
        }

        if(board[0][0]==player &&
                board[1][1]==player &&
                board[2][2]==player)
            return true;

        if(board[0][2]==player &&
                board[1][1]==player &&
                board[2][0]==player)
            return true;

        return false;
    }

    static boolean draw() {

        for(int i=0;i<3;i++){

            for(int j=0;j<3;j++){

                if(board[i][j]!='X'
                        && board[i][j]!='O'){

                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        char player='X';

        while(true){

            printBoard();

            System.out.print(
                    "Player "
                    + player
                    + " enter position: "
            );

            int pos=sc.nextInt();

            if(pos<1 || pos>9){

                System.out.println(
                        "Invalid move"
                );

                continue;
            }

            if(!placeMove(pos,player)){

                System.out.println(
                        "Already occupied"
                );

                continue;
            }

            if(checkWinner(player)){

                printBoard();

                System.out.println(
                        player + " wins!"
                );

                break;
            }

            if(draw()){

                printBoard();

                System.out.println(
                        "Game Draw"
                );

                break;
            }

            player =
                    (player=='X')
                            ? 'O'
                            : 'X';
        }
    }
}