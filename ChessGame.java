import javax.swing.*;
import java.awt.*;
import java.util.*;

public class ChessGame {

    JFrame frame = new JFrame("Chess Game");
    JButton[][] squares = new JButton[8][8];

    char[][] board = {
            {'r','n','b','q','k','b','n','r'},
            {'p','p','p','p','p','p','p','p'},
            {'.','.','.','.','.','.','.','.'},
            {'.','.','.','.','.','.','.','.'},
            {'.','.','.','.','.','.','.','.'},
            {'.','.','.','.','.','.','.','.'},
            {'P','P','P','P','P','P','P','P'},
            {'R','N','B','Q','K','B','N','R'}
    };

    int selectedRow = -1;
    int selectedCol = -1;

    boolean whiteTurn = true;

    Random rand = new Random();

    public ChessGame(){

        frame.setSize(600,600);
        frame.setLayout(new GridLayout(8,8));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        for(int r=0;r<8;r++){
            for(int c=0;c<8;c++){

                JButton btn = new JButton();
                btn.setFont(new Font("Arial",Font.BOLD,20));

                squares[r][c] = btn;

                if((r+c)%2==0)
                    btn.setBackground(new Color(240,217,181));
                else
                    btn.setBackground(new Color(181,136,99));

                int row=r;
                int col=c;

                btn.addActionListener(e -> handleClick(row,col));

                frame.add(btn);
            }
        }

        updateBoard();

        frame.setVisible(true);
    }

    void handleClick(int r,int c){

        if(!whiteTurn) return;

        if(selectedRow==-1){

            if(board[r][c]=='.') return;

            if(Character.isLowerCase(board[r][c])) return;

            selectedRow=r;
            selectedCol=c;

        }
        else{

            move(selectedRow,selectedCol,r,c);

            selectedRow=-1;
            selectedCol=-1;

            updateBoard();

            computerMove();

            updateBoard();
        }
    }

    void move(int sr,int sc,int dr,int dc){

        board[dr][dc] = board[sr][sc];
        board[sr][sc] = '.';

        whiteTurn = !whiteTurn;
    }

    void computerMove(){

        java.util.List<int[]> moves = new ArrayList<>();

        for(int r=0;r<8;r++){
            for(int c=0;c<8;c++){

                if(Character.isLowerCase(board[r][c])){

                    for(int r2=0;r2<8;r2++){
                        for(int c2=0;c2<8;c2++){

                            if(board[r2][c2]=='.'){
                                moves.add(new int[]{r,c,r2,c2});
                            }

                        }
                    }

                }

            }
        }

        if(moves.isEmpty()) return;

        int[] m = moves.get(rand.nextInt(moves.size()));

        board[m[2]][m[3]] = board[m[0]][m[1]];
        board[m[0]][m[1]] = '.';

        whiteTurn = true;
    }

    void updateBoard(){

        for(int r=0;r<8;r++){
            for(int c=0;c<8;c++){

                if(board[r][c]=='.')
                    squares[r][c].setText("");
                else
                    squares[r][c].setText(String.valueOf(board[r][c]));

            }
        }
    }

    public static void main(String[] args) {

        new ChessGame();

    }
}