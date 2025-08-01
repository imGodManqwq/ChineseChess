package game.ai;



import game.Point;

import java.util.ArrayList;

/**
 * 本类用于提供评估当前棋局分数的方法
 * 注意：此方法的估分标准是以黑方为准，黑方希望分数最大，红方希望分数最小
 */

public class Evaluate {

    private static ArrayList<Point> redPaos = new ArrayList<Point>();  // 红方炮
    private static ArrayList<Point> blackPaos = new ArrayList<Point>();
    private static Point jiang;     // 黑方 将
    private static Point shuai;     // 红方 帅
    public static double evaluate(char[][] chessBoard){
        double score = 0;
        score += SingleChessScore(chessBoard);
        score += ShuangPao(chessBoard);
        return score;
    }

    /**
     * 评估当前棋局的分数
     * @param chessBoard 当前棋盘
     * @return 评估后分数
     */
    public static double SingleChessScore(char[][] chessBoard){
        double score  = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 9; j++) {
                char chess = chessBoard[i][j];
                score += SearchScoreTable(chess,i,j);
                // 获取所有炮、将的位置
                if(chess == 'f'){
                    redPaos.add(new Point(i,j));
                }
                if(chess == 'F'){
                    blackPaos.add(new Point(i,j));
                }
                if(chess == 'A'){
                    jiang = new Point(i,j);
                }
                if(chess == 'a'){
                    shuai = new Point(i,j);
                }
            }
        }
        return score;
    }

    public static double SearchScoreTable(char chess, int i, int j) {
        if(chess == '#')    return 0;   // 跳过占位符
        if(chess <= 'G' && chess >= 'A' ){  // 黑方棋子  目的是转换视角，从而正确获取子力表的值
            i = 9 - i;
            j = 8 - j;
        }
        int plus = 1;   // 确定红黑方
        double dd = 1;     // 控制将/帅的权重
        if(chess <='g' && chess >= 'a'){    // 红方
            plus = -1;
            dd = 0.5;
        }
        if(chess == 'A'){
            return plus * Jiang[i][j] * dd;
        }
        if(chess == 'B' || chess == 'C'){
            return plus * ShiXiang[i][j];
        }
        if( chess == 'D'){
            return plus * Ma[i][j];
        }
        if(chess == 'E'){
            return plus * Ju[i][j];
        }
        if(chess == 'F'){
            return plus * Pao[i][j];
        }
        if(chess == 'G'){
            return plus * Bing[i][j];
        }

        return 0;   // 理论上不会执行到这里
    }

    /**
     * 检测当前局面上是否有重炮将军
     * @return 评估分值
     */
    public static double ShuangPao(char[][] chessBoard){
        // 黑方被将(列)
        if(redPaos.size() == 2 && redPaos.get(0).x == redPaos.get(1).x
                && redPaos.get(0).x == jiang.x){
            int count = 0;
            // 遍历这一列，看前方是否有其他棋子
            for (int i = (int)Math.max(redPaos.get(0).y,redPaos.get(1).y); i > jiang.y; i--) {
                if(chessBoard[i][(int) jiang.x] != '#'){
                    count++;
                }
            }
            if(count == 1)  return -1500;
        }

        // 黑方被将(行)
        if(redPaos.size() == 2 && redPaos.get(0).y == redPaos.get(1).y
                && redPaos.get(0).y == jiang.y){
            int count = 0;
            // 遍历这一行，看前方是否有其他棋子
            int tempMax =(int)Math.max(redPaos.get(0).x,redPaos.get(1).x);
            int tempMin =(int)Math.min(redPaos.get(0).x,redPaos.get(1).x);
            // 若夹在两炮之间，则不判定
            if(jiang.x < tempMin){
                for (int i = tempMin; i > jiang.x; i--) {
                    if(chessBoard[i][(int) jiang.x] != '#'){
                        count++;
                    }
                }
            }

            if(jiang.x > tempMax){
                for (int i = tempMax; i < jiang.y; i++) {
                    if(chessBoard[i][(int) jiang.x] != '#'){
                        count++;
                    }
                }
            }
            if(count == 1)  return -1500;
        }

        // 红方被将(列)
        if(blackPaos.size() == 2 && blackPaos.get(0).x == blackPaos.get(1).x
                && blackPaos.get(0).x == shuai.x){
            int count = 0;
            // 遍历这一列，看前方是否有其他棋子
            for (int i = (int)Math.min(blackPaos.get(0).y,blackPaos.get(1).y); i < shuai.y; i++) {
                if(chessBoard[i][(int) shuai.x] != '#'){
                    count++;
                }
            }
            if(count == 1)  return 500;
        }

        // 红方被将(行)
        if(blackPaos.size() == 2 && blackPaos.get(0).y == blackPaos.get(1).y
                && blackPaos.get(0).y == shuai.y){
            int count = 0;
            // 遍历这一行，看前方是否有其他棋子
            int tempMax =(int)Math.max(blackPaos.get(0).x,blackPaos.get(1).x);
            int tempMin =(int)Math.min(blackPaos.get(0).x,blackPaos.get(1).x);
            // 若夹在两炮之间，则不判定
            if(jiang.x < tempMin){
                for (int i = tempMin; i > jiang.x; i--) {
                    if(chessBoard[i][(int) jiang.x] != '#'){
                        count++;
                    }
                }
            }

            if(jiang.x > tempMax){
                for (int i = tempMax; i < jiang.y; i++) {
                    if(chessBoard[i][(int) jiang.x] != '#'){
                        count++;
                    }
                }
            }
            if(count == 1)  return 500;
        }

        return 0;

    }

    // 以下为子力表（以红方视角） 获取自 eleeye
    private static int[][] Bing = {
            {9, 9, 9, 11, 13, 11, 9, 9, 9},
            {19, 24, 34, 42, 44, 42, 34, 24, 19},
            {19, 24, 32, 37, 37, 37, 32, 24, 19},
            {19, 23, 27, 29, 30, 29, 27, 23, 19},
            {14, 18, 20, 27, 29, 27, 20, 18, 14},
            {7, 0, 13, 0, 16, 0, 13, 0, 7},
            {7, 0, 7, 0, 15, 0, 7, 0, 7},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0}
    };

    private static int[][] Jiang = {
            {0, 0, 0, 12000, 12000, 12000, 0, 0, 0},
            {0, 0, 0, 12000, 12000, 12000, 0, 0, 0},
            {0, 0, 0, 12000, 12000, 12000, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 9900, 9900, 9900, 0, 0, 0},
            {0, 0, 0, 9930, 9950, 9930, 0, 0, 0},
            {0, 0, 0, 9950, 10000, 9950, 0, 0, 0}
    };

    private static int[][] ShiXiang = {
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 20, 0, 0, 0, 20, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {18, 0, 0, 20, 23, 20, 0, 0, 18},
            {0, 0, 0, 0, 23, 0, 0, 0, 0},
            {0, 0, 20, 20, 0, 20, 20, 0, 0}
    };

    private static int[][] Ma = {
            {90, 90, 90, 96, 90, 96, 90, 90, 90},
            {90, 96, 103, 97, 94, 97, 103, 96, 90},
            {92, 98, 99, 103, 99, 103, 99, 98, 92},
            {93, 108, 100, 107, 100, 107, 100, 108, 93},
            {90, 100, 99, 103, 104, 103, 99, 100, 90},
            {90, 98, 101, 102, 103, 102, 101, 98, 90},
            {92, 94, 98, 95, 98, 95, 98, 94, 92},
            {90, 92, 95, 95, 92, 95, 95, 92, 90},
            {85, 90, 92, 93, 78, 93, 92, 90, 85},
            {88, 50, 90, 88, 90, 88, 90, 50, 88}
    };

    private static int[][] Ju = {
            {206, 208, 207, 231, 254, 231, 207, 208, 206},
            {206, 212, 209, 221, 233, 221, 209, 212, 206},
            {206, 208, 207, 219, 222, 219, 207, 208, 206},
            {206, 213, 213, 216, 216, 216, 213, 213, 206},
            {208, 211, 211, 214, 215, 214, 211, 211, 208},
            {208, 212, 212, 214, 215, 214, 212, 212, 208},
            {204, 209, 204, 212, 214, 212, 204, 209, 204},
            {198, 208, 204, 212, 212, 212, 204, 208, 198},
            {200, 208, 206, 212, 200, 212, 206, 208, 200},
            {194, 206, 204, 212, 200, 212, 204, 206, 194}
    };

    private static int[][] Pao = {
            {100, 100, 96, 110, 120, 110, 96, 100, 100},
            {98, 98, 96, 92, 110, 116, 110, 98, 98},
            {97, 97, 96, 91, 104, 112, 104, 97, 97},
            {96, 99, 99, 98, 100, 98, 99, 99, 96},
            {96, 96, 96, 96, 100, 96, 96, 96, 96},
            {95, 96, 99, 96, 100, 96, 99, 96, 95},
            {96, 96, 96, 96, 96, 96, 96, 96, 96},
            {97, 96, 100, 99, 101, 99, 100, 96, 97},
            {96, 97, 98, 98, 98, 98, 98, 97, 96},
            {96, 96, 97, 99, 99, 99, 97, 96, 96}
    };
    // 以上为子力表 获取自 eleeye

}
