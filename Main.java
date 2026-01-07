import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        Board board=new Board();
        Player playerX=new Player('X');
        Player playerO=new Player('O');
        Player currentPlayer=playerX;
        boolean gameOver=false;
    
        while(!gameOver){
            board.printBoard();
            
            System.out.println("player "+currentPlayer.getSymbol()+" move");
            int row=sc.nextInt();
            int col=sc.nextInt();
            if(!board.makeMove(row,col,currentPlayer.getSymbol())){
                System.out.println("invalid move try again!");
                continue;
            }
            
                if(board.havewon(currentPlayer.getSymbol())){
                    board.printBoard();
                    System.out.println("player "+currentPlayer.getSymbol()+" has won");
                    gameOver=true;
                }
                else if(board.tie()){
                        gameOver=true;
                        board.printBoard();
                        System.out.println("game tie");
                    }
                else{
                    
                    currentPlayer=(currentPlayer==playerX)?playerO:playerX;
                }

        }
            sc.close();
            
            
        }
}
        
