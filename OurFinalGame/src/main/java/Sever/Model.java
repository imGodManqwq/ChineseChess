package Sever;

import java.io.Serializable;

public class Model implements Serializable {
      public char[][] ChessBoard;
//    private String WinnerId;
//    private String SurrenderId;

    public Model()
    {
        ChessBoard= new char[][]
                {
                        {'E','D','C','B','A','B','C','D','E'},
                        {'#','#','#','#','#','#','#','#','#'},
                        {'#','F','#','#','#','#','#','F','#'},
                        {'G','#','G','#','G','#','G','#','G'},
                        {'#','#','#','#','#','#','#','#','#'},
                        {'#','#','#','#','#','#','#','#','#'},
                        {'g','#','g','#','g','#','g','#','g'},
                        {'#','f','#','#','#','#','#','f','#'},
                        {'#','#','#','#','#','#','#','#','#'},
                        {'e','d','c','b','a','b','c','d','e'}
                };
//        WinnerId="";
//        SurrenderId="";
    }

//    public char[][] getChessBoard()
//    {
//        return this.ChessBoard;
//    }

//    public String getWinnerId()
//    {
//        return this.WinnerId;
//    }
//
//    public void setWinnerId(String winnerId)
//    {
//        this.WinnerId=winnerId;
//    }
//
//    public String getSurrenderId()
//    {
//        return this.SurrenderId;
//    }
//
//    public void setSurrenderId(String surrenderId)
//    {
//        this.SurrenderId=surrenderId;
//    }


    public void putChess(int posx,int posy,int curx,int cury)
    {
        ChessBoard[curx][cury]=ChessBoard[posx][posy];
        ChessBoard[posx][posy]='#';
    }

    public void paintChess()
    {
        for (int i=0;i<10;i++)
        {
            for (int j=0;j<9;j++)
            {
                System.out.print(ChessBoard[i][j]);
            }
            System.out.println();
        }
    }

}
