package game;

import java.util.ArrayList;

public class Map
{
    public Map()
    {
        map_history.add(map_clone(map_initial));
    }

    public char[][] map_initial = {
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

    public ArrayList<char[][]> map_history = new ArrayList<>();

    public char[][] map_now = map_clone(map_initial);

    public static char[][] map_clone(char[][] map_in)
    {
        char[][] map = new char[map_in.length][map_in[0].length];
        for (int i = 0; i < map_in.length; i++)
        {
            for (int j = 0; j < map_in[0].length; j++)
            {
                map[i][j] = map_in[i][j];
            }
        }
        return map;
    }

    public static void reverse_map_now(char[][] arr)
    {

    }


}