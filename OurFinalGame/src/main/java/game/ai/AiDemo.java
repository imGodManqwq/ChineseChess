package game.ai;


import game.Point;
import game.Util;
import game.scene.GameSceneAi;

import java.util.ArrayList;

public class AiDemo {
    private static Point nowPoint;
    private static Point resultPoint;

    /**
     * @param map_now 当前棋盘
     * @return ai移动后的棋盘
     */
    public static char[][] afterAIMove(char[][] map_now){
//        nowPoint = new Point(9,8);
//        resultPoint = new Point();
        char[][] chessBoard = new char[10][9];
        Util.clone_array(map_now,chessBoard);
        System.out.println("调用aimove");
        System.out.println("best score:" + alphaBeta(1,-1e9,1e9,map_now));

        System.out.println("nowPoint:"+nowPoint.x + nowPoint.y);
        System.out.println("resultPoint:"+resultPoint.x + resultPoint.y);

        chessBoard[resultPoint.x][resultPoint.y] = chessBoard[nowPoint.x][nowPoint.y];
        chessBoard[nowPoint.x][nowPoint.y] = '#';

        return chessBoard;
    }

    /**
     * 该算法默认走黑方
     * @param depth 思考层数
     * @param alpha 当前ai能获取到的最佳值
     * @param beta  当前对手能获取到的最佳值
     * @param chessBoard  棋盘信息
     * @return  最佳分数
     */
    public static double alphaBeta(int depth,double alpha,double beta,char[][] chessBoard){
        if(depth >= 5)  return Evaluate.evaluate(chessBoard);    // 思考深度为 5 层
        // 遍历棋盘
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 9; j++) {
                if(chessBoard[i][j] != '#' && (depth & 1) == 1 && (chessBoard[i][j] >= 'A' && chessBoard[i][j] <= 'G' )
                        || ((depth & 1) == 0 && chessBoard[i][j] >= 'a' && chessBoard[i][j] <= 'g')){
//                    System.out.println(i+"----"+j);
                    Point tempPoint = new Point(i,j);       // 当前选中的棋子
                    ArrayList<Point> possible = GameSceneAi.get_possible_move_pos(tempPoint, chessBoard);

                    // 遍历可以当前棋子的所有可能 获取最佳分数
                    if(possible.size() != 0){
                        for (Point point : possible) {
                            // 修改局面为落子后的情况
                            char name = chessBoard[point.x][point.y];
//                            System.out.println("name:"+name);
                            chessBoard[point.x][point.y] = chessBoard[tempPoint.x][tempPoint.y];
                            chessBoard[tempPoint.x][tempPoint.y] = '#';

                            double ret = alphaBeta(depth + 1,alpha,beta,chessBoard);   // 得到新的最佳分数
                            if((depth & 1) == 1){
//                                System.out.println(ret);
//                                System.out.println("alpha:" + alpha);
//                                System.out.println((ret > alpha) + " " + depth);
                                if(ret > alpha){
                                    // 在第一层思考中加入随机落子可能性  更新决定落子位置
                                    if(depth == 1){
                                        // 如果新的最好结果只比原来的最好结果大了5分以内，则以30%的概率保持原有结果
                                        if(ret - alpha < 5 && Math.random() > 0.7){
                                            // 撤销上一步，尝试其他的可能性
                                            chessBoard[tempPoint.x][tempPoint.y] = chessBoard[point.x][point.y];
                                            chessBoard[point.x][point.y] = name;
                                            continue;
                                        }
                                        nowPoint = tempPoint;
                                        resultPoint = point;
                                    }
                                    alpha = ret;
                                }
                            }else {
                                beta = Math.min(beta,ret);
                            }
                            // 修改局面为落子前的情况
                            chessBoard[tempPoint.x][tempPoint.y] = chessBoard[point.x][point.y];
                            chessBoard[point.x][point.y] = name;

                            // 剪枝 当前节点下，对手无法提供比alpha更优的可能性 直接终止本次循环 选择下一个棋子进行思考
                            if(beta <= alpha) return ((depth & 1) == 1 ? alpha : beta);
                        }
                    }
                }
            }
        }
        return ((depth & 1) == 1 ? alpha : beta);   // 根据奇偶层数返回 alpha 或 beta
    }

}
