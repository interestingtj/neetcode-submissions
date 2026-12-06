class Solution {
    public boolean exist(char[][] board, String word) {
        boolean result=false;
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]==word.charAt(0)){
                    int[][] checked = new int[board.length][board[0].length];
                    checked[i][j]=1;
                    result=result||checkExist(board,word,i,j,0,checked);
                }
            }
        }
        return result;
    }
    //
    public boolean checkExist(char[][] board, String word, int x, int y, int index,int[][] checked){
        char letter = word.charAt(index);
        if(index==word.length()-1){
            if(letter == board[x][y])
                return true;
        }

        
        if(letter != board[x][y]){
            return false;
        }

        boolean result=false;
        
        //left
        if(x>0&&checked[x-1][y]!=1){
            checked[x-1][y]=1;
            result = result||checkExist(board,word,x-1,y,index+1,checked);
            checked[x-1][y]=0;
        }
        
        //right
        if(x<board.length-1&&checked[x+1][y]!=1){
            checked[x+1][y]=1;
            result = result||checkExist(board,word,x+1,y,index+1,checked);
            checked[x+1][y]=0;
        }
        //up
        if(y>0&&checked[x][y-1]!=1){
            checked[x][y-1]=1;
            result = result||checkExist(board,word,x,y-1,index+1,checked);
            checked[x][y-1]=0;         
        }
        //down
        if(y<board[0].length-1&&checked[x][y+1]!=1){
            checked[x][y+1]=1;
            result = result||checkExist(board,word,x,y+1,index+1,checked);
            checked[x][y+1]=0;          
        }
        return result;

    }
}
