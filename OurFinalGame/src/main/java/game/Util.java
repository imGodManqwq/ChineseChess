package game;

import game.scene.GameSceneAi;

import java.util.ArrayList;

public class Util
{
    public static final int window_height = 858;
    public static final int window_width = 640;

    public static void clone_array(char[][] src,char[][] dest)
    {
        for (int i = 0; i < src.length; i++)
        {
            for (int j = 0; j < src[i].length; j++)
            {
                dest[i][j] = src[i][j];
            }
        }
    }

    public static int[][] reverse_array_int(int[][] arr)
    {
        int[][] temp = new int[arr.length][arr[0].length];
        for (int i = 0; i < arr.length; i++)
        {
            for (int j = 0; j < arr[i].length; j++)
            {
                int x = arr.length - i - 1;
                int y = arr[i].length - j - 1;
                temp[x][y] = arr[i][j];
            }
        }
        return temp;
    }

    public static boolean is_arraylist_contains_point(ArrayList<Point> list, Point p)
    {
        for(Point q : list)
        {
            if(q.x == p.x && q.y == p.y)
                return true;
        }
        return false;
    }

    public static char[][] reverse_array_char(char[][] arr)
    {
        char[][] temp = new char[arr.length][arr[0].length];
        for (int i = 0; i < arr.length; i++)
        {
            for (int j = 0; j < arr[i].length; j++)
            {
                int x = arr.length - i - 1;
                int y = arr[i].length - j - 1;
                temp[x][y] = arr[i][j];
            }
        }
        return temp;
    }

    public static boolean check_threatened(char[][] map,  char piece)
    {
        for (int i = 0; i < 10; i++)
        {
            for (int j = 0; j < 9; j++)
            {
                switch (piece)
                {
                    case 'A':
                        if(Character.isLowerCase(map[i][j]))
                        {
                            ArrayList<Point> possible_move_pos = GameSceneAi.get_possible_move_pos(new Point(i,j), map);
                            for (Point p : possible_move_pos)
                            {
                                if(map[p.x][p.y] == piece)
                                    return true;
                            }
                        }
                        break;
                    case 'a':
                        if(Character.isUpperCase(map[i][j]))
                        {
                            ArrayList<Point> possible_move_pos = GameSceneAi.get_possible_move_pos(new Point(i,j), map);
                            for (Point p : possible_move_pos)
                            {
                                if(map[p.x][p.y] == piece)
                                    return true;
                            }
                        }
                        break;
                }

            }
        }
        return false;
    }

    public static char[][] stimulate_move(Point original_pos, Point dest_pos, char[][] map_now)
    {
        char[][] temp = new char[10][9];
        Util.clone_array(map_now,temp);
        temp[dest_pos.x][dest_pos.y] = temp[original_pos.x][original_pos.y];
        temp[original_pos.x][original_pos.y] = '#';
        return temp;
    }

    public static boolean check_no_way_to_go(char[][] map, char piece)
    {
        Point pos_A = new Point();
        for(int i = 0; i < map.length; i++)
        {
            for(int j = 0; j < map[i].length; j++)
            {
                if (map[i][j] == 'A')
                {
                    pos_A.setPoint(i,j);
                }
            }
        }

        //遍历自己的棋子
        for(int i = 0; i < map.length; i++)
        {
            for (int j = 0; j < map[i].length; j++)
            {
                switch (piece)
                {
                    case 'A':
                        if(Character.isUpperCase(map[i][j]))
                        {
                            for (Point p : GameSceneAi.get_possible_move_pos(new Point(i,j), map))
                            {
                                char[][] temp = stimulate_move(new Point(i,j),p,map);
                                if (!check_threatened(temp, piece))
                                    return false;
                            }
                        }
                        break;
                    case 'a':
                        if(Character.isLowerCase(map[i][j]))
                        {
                            for (Point p : GameSceneAi.get_possible_move_pos(new Point(i,j), map))
                            {
                                char[][] temp = stimulate_move(new Point(i,j),p,map);
                                if (!check_threatened(temp, piece))
                                    return false;
                            }
                        }
                        break;
                }

            }
        }

        return true;
    }


    public static String convert_map_to_string(char[][] map)
    {
        StringBuffer str = new StringBuffer();
        str.append("{");
        for (int i = 0; i < map.length; i++)
        {
            str.append("{");
            for (int j = 0; j < map[i].length; j++)
            {
                str.append('\'');
                str.append(map[i][j]);
                if (j == map[i].length - 1)
                    str.append("\'");
                else
                    str.append("\',");
            }
            if (i < map.length - 1)
            {
                str.append("}");
                str.append(",\\n");
            }
            else
            {
                str.append("}}\\n");
            }
        }
        return str.toString();
    }

}

