public class Board{
    private char[][] board;
    public Board(){
            board=new char[3][3];
            for(int row=0;row<board.length;row++){
              for(int col=0;col<board.length;col++){
                board[row][col]=' ';
            }
          }
    }
    public void printBoard(){
         for(int row=0;row<board.length;row++){
        
            System.out.println(board[row][0]+" |"+board[row][1]+" |"+board[row][2]);
        
        System.out.println("--+--+--");
        System.out.println();
    }
}
    public  boolean havewon(char player){
        //for row,col
        for(int row=0;row<board.length;row++){
            if(board[row][0]==player && board[row][1]==player && board[row][2]==player ||
            board[0][row]==player && board[1][row]==player && board[2][row]==player ){
                return true;
            }
        }
        
        //for diagonal
        if(board[0][0]==player && board[1][1]==player && board[2][2]==player ||
        board[0][2]==player && board[1][1]==player && board[2][0]==player ){
                return true;
            }
    
            return false;
   }
    public  boolean tie(){
    for(int row=0;row<board.length;row++){
        for(int col=0;col<board.length;col++){
           if(board[row][col]==' '){
            return false;
           }
        }
    }
    return true;

   }
   public boolean makeMove(int row,int col,char symbol){
        if(row<0 || row>2 || col<0 || col>2 ){
            return false;
        }
        if(board[row][col]==' '){
            board[row][col]=symbol;
            return true;
        }
        return false;
    }
}