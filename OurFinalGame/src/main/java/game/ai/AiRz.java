package game.ai;

import game.Point;
import game.Util;
import game.scene.GameSceneAi;

import java.util.ArrayList;

public class AiRz
{
    private char[][] map_stimulation = new char[10][9];

    int[][] Bing = {
            {9,  9, 9, 11, 13, 11, 9, 9, 9},
            {19, 24, 34, 42, 44, 42, 34, 24, 19},
           {19, 24, 32, 37, 37, 37, 32, 24, 19},
           {19, 23, 27, 29, 30, 29, 27, 23, 19},
           {14, 18, 20, 27, 29, 27, 20, 18, 14},
           {7, 0, 13, 0, 16, 0, 13,  0, 7},
           {7, 0, 7, 0, 15, 0,  7, 0, 7},
           {0, 0, 0, 0, 0, 0, 0, 0, 0},
           {0, 0, 0, 0, 0, 0, 0, 0, 0},
           {0, 0, 0, 0, 0, 0, 0, 0, 0}
        };
    
    int[][] Zu;

    int[][] Shuai =  {
             {0,  0,  0,  12000,  12000,  12000,  0,  0,  0},  
             {0,  0,  0,  12000,  12000,  12000,  0,  0,  0},  
             {0,  0,  0,  12000,  12000,  12000,  0,  0,  0},  
             {0,  0,  0,  0,  0,  0,  0,  0,  0},  
             {0,  0,  0,  0,  0,  0,  0,  0,  0},  
             {0,  0,  0,  0,  0,  0,  0,  0,  0},  
             {0,  0,  0,  0,  0,  0,  0,  0,  0},  
             {0,  0,  0,  9900,  9900,  9900,  0,  0,  0},
             {0,  0,  0,  9930,  9950,  9930,  0,  0,  0},
             {0,  0,  0, 9950, 10000, 9950,  0,  0,  0}
        };
    
    int[][] Jiang;

    int[][] Shi_Xiang_R = {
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
    
    int[][] Shi_Xiang_B;
    
    int[][] Ma_R = {
          {90, 90, 90, 96, 90, 96, 90, 90, 90},
          {90, 96,103, 97, 94, 97,103, 96, 90},
          {92, 98, 99,103, 99,103, 99, 98, 92},
          {93,108,100,107,100,107,100,108, 93},
          {90,100, 99,103,104,103, 99,100, 90},
          {90, 98,101,102,103,102,101, 98, 90},
          {92, 94, 98, 95, 98, 95, 98, 94, 92},
          {90, 92, 95, 95, 92, 95, 95, 92, 90},
          {85, 90, 92, 93, 78, 93, 92, 90, 85},
          {88, 50, 90, 88, 90, 88, 90, 50, 88}
    };
    
    int[][] Ma_B;

    int[][] Ju_R = {
          {206,208,207,213,214,213,207,208,206}, 
          {206,212,209,216,233,216,209,212,206}, 
          {206,208,207,214,216,214,207,208,206}, 
          {206,213,213,216,216,216,213,213,206}, 
          {208,211,211,214,215,214,211,211,208}, 
          {208,212,212,214,215,214,212,212,208}, 
          {204,209,204,212,214,212,204,209,204}, 
          {198,208,204,212,212,212,204,208,198}, 
          {200,208,206,212,200,212,206,208,200}, 
          {194,206,204,212,200,212,204,206,194}
        };

    int[][] Ju_B;
    
    int[][] Pao_R = {
          {100,100, 96, 91, 90, 91, 96,100,100},
          {98, 98, 96, 92, 89, 92, 96, 98, 98},
          {97, 97, 96, 91, 92, 91, 96, 97, 97},
          {96, 99, 99, 98,100, 98, 99, 99, 96},
          {96, 96, 96, 96,100, 96, 96, 96, 96},
          {95, 96, 99, 96,100, 96, 99, 96, 95},
          {96, 96, 96, 96, 96, 96, 96, 96, 96},
          {97, 96,100, 99,101, 99,100, 96, 97},
          {96, 97, 98, 98, 98, 98, 98, 97, 96},
          {96, 96, 97, 99, 99, 99, 97, 96, 96},
        };
    
    int[][] Pao_B;

    public int threaten_times = 0;

    public void init()
    {
        Zu = Util.reverse_array_int(Bing);
        Jiang = Util.reverse_array_int(Shuai);
        Shi_Xiang_B = Util.reverse_array_int(Shi_Xiang_R);
        Ma_B = Util.reverse_array_int(Ma_R);
        Ju_B = Util.reverse_array_int(Ju_R);
        Pao_B = Util.reverse_array_int(Pao_R);
    }

    public void set_map_stimulation(char[][] map_stimulation)
    {
        Util.clone_array(map_stimulation,this.map_stimulation);
    }

    public char[][] stimulate_move(Point original_pos,Point dest_pos)
    {
        char[][] temp = new char[10][9];
        Util.clone_array(map_stimulation,temp);
        temp[dest_pos.x][dest_pos.y] = temp[original_pos.x][original_pos.y];
        temp[original_pos.x][original_pos.y] = '#';
        return temp;
    }

    public int evaluate_score(char[][] map)
    {
        int score_B = 0;
        int score_R = 0;
        for (int i = 0; i < 10; i++)
        {
            for (int j = 0; j < 9; j++)
            {
                switch (map[i][j])
                {
                    case 'A':
                        score_B += Jiang[i][j];
                        break;
                    case 'B':
                    case 'C':
                        score_B += Shi_Xiang_B[i][j];
                        break;
                    case 'D':
                        score_B += Ma_B[i][j];
                        break;
                    case 'E':
                        score_B += Ju_B[i][j];
                        break;
                    case 'F':
                        score_B += Pao_B[i][j];
                        break;
                    case 'G':
                        score_B += Zu[i][j];
                        break;
                }
            }
        }

        for (int i = 0; i < 10; i++)
        {
            for (int j = 0; j < 9; j++)
            {
                switch (map[i][j])
                {
                    case 'a':
                        score_R += Jiang[i][j];
                        break;
                    case 'b':
                    case 'c':
                        score_R += Shi_Xiang_B[i][j];
                        break;
                    case 'd':
                        score_R += Ma_B[i][j];
                        break;
                    case 'e':
                        score_R += Ju_B[i][j];
                        break;
                    case 'f':
                        score_R += Pao_B[i][j];
                        break;
                    case 'g':
                        score_R += Zu[i][j];
                        break;
                }
            }
        }
        
        return score_B - score_R;
    }

    public char[][] ai_move()
    {
        int max_score = -9999999;
        char[][] best_move = {
                {' ',' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' ',' '},
                {' ',' ',' ',' ',' ',' ',' ',' ',' '}
        };
        for (int i = 0; i < 10; i++)
        {
            for (int j = 0; j < 9; j++)
            {
                //自己模拟一步
                if(Character.isUpperCase(map_stimulation[i][j]))
                {
                    ArrayList<Point> possible_move_pos = GameSceneAi.get_possible_move_pos(new Point(i,j), map_stimulation);
                    for (Point p : possible_move_pos)
                    {
                        //模拟一步
                        char[][] temp = stimulate_move(new Point(i,j),p);

                        //保证炮不被车吃了
                        if(temp[p.x][p.y] == 'F')
                        {
                            if(Util.is_arraylist_contains_point(get_rook_move_pos(temp),p))
                            {
                                continue;
                            }
                        }

                        int score = evaluate_score(temp);
                        if(score > max_score && !Util.check_threatened(temp, 'A'))
                        {
                            max_score = score;
                            best_move = temp;
                        }

                    }
                }
            }
        }

        if(best_move[0][0] == ' ')
        {
            for (int i = 0; i < 10; i++)
            {
                for (int j = 0; j < 9; j++)
                {
                    //自己模拟一步
                    if (Character.isUpperCase(map_stimulation[i][j]))
                    {
                        int number = (int)(Math.random()*100)+1;
                        if(number <= 30)
                            continue;

                        ArrayList<Point> possible_move_pos = GameSceneAi.get_possible_move_pos(new Point(i, j), map_stimulation);
                        int random2 = (int)(Math.random()*possible_move_pos.size());
                        best_move = stimulate_move(new Point(i, j), possible_move_pos.get(random2));

                    }
                }
            }
        }

        return best_move;
    }

    public static ArrayList<Point> get_rook_move_pos(char[][] map)
    {
        ArrayList<Point> array_list = new ArrayList<>();
        for (int i = 0; i < 10; i++)
        {
            for (int j = 0; j < 9; j++)
            {
                if(map[i][j] == 'e')
                {
                    array_list.addAll(GameSceneAi.get_possible_move_pos(new Point(i,j), map));
                }
            }
        }
        return array_list;
    }

    public boolean can_threaten(char[][] map)
    {
        for (int i = 0; i < 10; i++)
        {
            for (int j = 0; j < 9; j++)
            {
                if(Character.isUpperCase(map[i][j]))
                {
                    ArrayList<Point> possible_move_pos = GameSceneAi.get_possible_move_pos(new Point(i,j), map);
                    for (Point p : possible_move_pos)
                    {
                        if(map[p.x][p.y] == 'a')
                            return true;
                    }
                }
            }
        }
        return false;
    }
}
