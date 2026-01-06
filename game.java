import java.util.*;
public class game{
   public  static void main(String args[]){
    char[][] board=new char[3][3];
    Scanner sc=new Scanner(System.in);
    for(int row=0;row<board.length;row++){
        for(int col=0;col<board.length;col++){
            board[row][col]=' ';
        }
    }
    boolean gameOver=false;
    char player='X';
    while(!gameOver){
        printBoard(board);
        
        System.out.println("player "+player+" move");
        int row=sc.nextInt();
        int col=sc.nextInt();
        //bounds check
        if(row<0 || row>2 || col<0 || col>2 ){
            System.out.println("index out of bounce");
            continue;
        }
        if(board[row][col]==' '){
            board[row][col]=player;
            gameOver=havewon(board,player);
            if(gameOver){
                printBoard(board);
                System.out.println("player "+player+" has won");
            }
            else if(tie(board)){
                    gameOver=true;
                    printBoard(board);
                    System.out.println("game tie");
                }
            else{
                
                player=(player=='X')?'O':'X';
            }

        }
        else{
            System.out.println("invalid move try again!");
        }
        sc.close();
        
        
    }
   }
   public static void printBoard(char[][] board){
    for(int row=0;row<board.length;row++){
        
            
            System.out.print(board[row][0]+"|"+board[row][1]+"|"+board[row][2]);
        }
        System.out.println("--+--+--");
        System.out.println();
    }
   
   public static boolean havewon(char[][] board,char player){
    //for row
    for(int row=0;row<board.length;row++){
        if(board[row][0]==player && board[row][1]==player && board[row][2]==player ){
            return true;
        }
    }
    //for col
    for(int col=0;col<board.length;col++){
        if(board[0][col]==player && board[1][col]==player && board[2][col]==player ){
            return true;
        }
    }
    //for diagonal
    if(board[0][0]==player && board[1][1]==player && board[2][2]==player ){
            return true;
        }
    if(board[0][2]==player && board[1][1]==player && board[2][0]==player ){
            return true;
        }
        return false;
   }
   public static boolean tie(char[][] board){
    for(int row=0;row<board.length;row++){
        for(int col=0;col<board.length;col++){
           if(board[row][col]==' '){
            return false;
           }
        }
    }
    return true;

   }
}