class Solution {
    public void solve(char[][] board) {
        Queue<int[]> queue=new LinkedList<>();
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]=='O'){
                    if(i==0||j==0||i==board.length-1||j==board[0].length-1){
                        queue.add(new int[]{i,j});
                    }
                    else{
                        board[i][j]='A';
                    }
                }
            }
        }

        while(!queue.isEmpty()){
            int[] a=queue.poll();
            int x=a[0];
            int y=a[1];

            if(x>0&&board[x-1][y]=='A'){
                queue.add(new int[]{x-1,y});
                board[x-1][y]='O';
            }
            if(x<board.length-1&&board[x+1][y]=='A'){
                queue.add(new int[]{x+1,y});
                board[x+1][y]='O';
            }
            if(y>0&&board[x][y-1]=='A'){
                queue.add(new int[]{x,y-1});
                board[x][y-1]='O';
            }
            if(y<board[0].length-1&&board[x][y+1]=='A'){
                queue.add(new int[]{x,y+1});
                board[x][y+1]='O';
            }
        }

        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]=='A'){
                    board[i][j]='X';
                }
            }
        }


    }
}
