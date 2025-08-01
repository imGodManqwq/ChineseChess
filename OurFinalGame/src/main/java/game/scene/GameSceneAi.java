package game.scene;

import game.Map;
import game.Point;
import game.Util;
import game.ai.AiDemo;
import game.ai.AiRz;
import game.org.example.KimiAi;
import game.resources.ResID;
import game.resources.ResourcesManager;
import javafx.scene.Cursor;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.util.ArrayList;

import static game.Util.window_height;
import static game.Util.window_width;
//import static game.scene.SceneManager.bgm_player;

public class GameSceneAi extends Scene
{
    private boolean is_show_hint = false;
    private StringBuffer ai_answer = new StringBuffer();
    private boolean is_my_turn = true;
    private boolean is_game_over = false;
    private boolean piece_selected = false;
    public char current_piece = '#';
    public Point pos_current_piece = new Point(-1,-1);
    public static final int distance = 68;
    public static final int baseX = -6;
    public static final int baseY = -2;
    public int ask_times = 0;
    public static AiMode ai_mode = AiMode.Normal;
    private Canvas canvas;
    private GraphicsContext painter;
    private Pane game_pane;
    private Map map = new Map();
    AiRz ai_rz = new AiRz();
    AiDemo ai_normal = new AiDemo();

    public enum AiMode
    {
        Rz,
        Normal
    }

    public GameSceneAi()
    {
        //初始化屏幕
        game_pane = new Pane();
        canvas = new Canvas(window_width, window_height);
        scene = new javafx.scene.Scene(game_pane);
        painter = canvas.getGraphicsContext2D();
        game_pane.getChildren().add(canvas);

        ai_rz.init();

        //游戏界面事件监听
        scene.setOnKeyPressed(event -> {
            switch (event.getCode())
            {
                case SPACE:
                    if (is_my_turn || ask_times <= 1)
                    {
                        get_ai_answer();
                        is_show_hint = true;
                        ask_times++;
                        break;
                    }
                    else if(ask_times > 1)
                    {
                        is_show_hint = false;
                        ai_answer.delete(0,ai_answer.length());
                        ai_answer.append("使用次数上限");
                    }
            }
        });

        scene.setOnMouseClicked(event -> {
            //获取当前点击位置，并且更新当前棋子以及棋子位置
            if(!is_game_over)
            {
                process_click(event);

            }
            toolbar_click(event);
        });

        scene.setOnMouseMoved(event -> {
            if(!is_game_over)
            {
                process_mouse_move(event);
            }
            toolbar_mouse_move(event);
        });

    }

    @Override
    public void on_enter()
    {
        is_game_over = false;
        //bgm_play();
    }

    @Override
    public void on_update()
    {

    }

    @Override
    public void on_render()
    {
        painter.clearRect(0,0,window_width,window_height);
        render_background();
        render_map(map.map_now);
        render_selected_frame();
        render_possible_move_pos();
        if (is_show_hint)
            render_ai_hint();
    }

    @Override
    public void on_exit()
    {
        is_game_over = true;
        //bgm_play();
    }

    public void render_background()
    {
        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.Img_Background),-6,0);
        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.Img_toolbar),-6,698);
        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.tool_btn_exit),510,710);
        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.tool_btn_retry),390,710);
        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.tool_btn_restart),270,710);

        //ai提示背景框
        painter.setFill(Color.color(0.0,0.0,0.0,0.6));
        painter.fillRoundRect(15,710,240,105, 8, 8);

        if(!is_show_hint)
        {
            //ai提示文字
            painter.setFont(Font.font("KaiTi", 25));
            painter.setFill(Color.WHITE);
            ai_answer.delete(0,ai_answer.length());
            ai_answer.append("空格以询问Kimi大模型");
            painter.fillText(ai_answer.toString(),30,770,250);
        }

    }

    public void render_map(char[][] map)
    {


        for(int i = 0; i < 10; i++){
            for(int j = 0; j < 9; j++){
                switch (map[i][j]){
                    case 'E':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.bE),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'e':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.rE),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'D':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.bD),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'd':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.rD),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'C':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.bC),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'c':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.rC),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'B':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.bB),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'b':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.rB),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'A':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.bA),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'a':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.rA),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'G':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.bG),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'g':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.rG),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'F':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.bF),baseX+distance*j,baseY+distance*i);
                        break;
                    case 'f':
                        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.rF),baseX+distance*j,baseY+distance*i);
                        break;
                    case '#':
                        break;
                    default:
                }
            }
        }
    }

    public void render_possible_move_pos()
    {
        if(piece_selected)
        {
            ArrayList<Point> possible_move_pos = get_possible_move_pos(current_piece, get_piece_idx(current_piece), map.map_now);
            for(Point p : possible_move_pos)
            {
                painter.drawImage(ResourcesManager.getInstance().get_image(ResID.reachable_frame),
                        baseX+12+distance* p.y,baseY+8+distance* p.x);
            }
        }
    }

    public void render_selected_frame()
    {
        if (current_piece == '#')
            return;
        painter.drawImage(ResourcesManager.getInstance().get_image(ResID.selected_frame),
                baseX+12+distance* pos_current_piece.y,baseY+8+distance* pos_current_piece.x);
    }

    public void render_ai_hint()
    {

        String answer_up = ai_answer.substring(0,ai_answer.length()/2);
        String answer_down = ai_answer.substring(ai_answer.length()/2);

        painter.setFont(Font.font("KaiTi", 30));
        painter.setFill(Color.WHITE);
        painter.fillText(answer_up,20,750,260);
        painter.fillText(answer_down,20,800,260);
    }

    public void toolbar_click(MouseEvent e){
        double x = e.getX();
        double y = e.getY();
        if(x>510 && x<610 && y>710 && y<810){
            SceneManager.getInstance().switch_scene(SceneManager.SceneType.MenuScene);
            map.map_now = map.map_clone(map.map_initial);
            map.map_history.clear();
            map.map_history.add(map.map_clone(map.map_initial));
            current_piece = '#';
            is_my_turn = true;
            is_game_over = false;
            is_show_hint = false;
        }
        if(x>390 && x<490 && y>710 && y<810 && is_my_turn){
            regret();
        }
        if(x>270 && x<370 && y>710 && y<810){
            map.map_now = map.map_clone(map.map_initial);
            map.map_history.clear();
            map.map_history.add(map.map_clone(map.map_initial));
            current_piece = '#';
            is_game_over = false;
            is_my_turn = true;
            is_show_hint = false;
        }
    }

    public void process_click(MouseEvent e)
    {
        double x = e.getX();
        double y = e.getY();
        int X = (int)((x-10)/distance);
        int Y = (int)((y-8)/distance);
        //点到了 char数组索引为 (Y,X)的位置

        if(X < 0 || X > 8 || Y < 0 || Y > 9 || !is_my_turn)
            return;

        if(Character.isUpperCase(map.map_now[Y][X])  && !is_arraylist_contains_point(get_possible_move_pos(current_piece, get_piece_idx(current_piece), map.map_now),new Point(Y,X)))
            return;

        //如果当前已经选中了棋子
        if(piece_selected)
        {

            //判断是否点击了棋子可以去的地方
            if(is_arraylist_contains_point(get_possible_move_pos(current_piece, get_piece_idx(current_piece), map.map_now),new Point(Y,X)))
            {
                //修改棋盘
                map.map_now[pos_current_piece.x][pos_current_piece.y] = '#';
                map.map_now[Y][X] = current_piece;
                //move_play();
                //将当前棋子设为空，并取消选中，同时进入下个回合
                current_piece = '#';
                piece_selected = false;

                //不再显示ai的提示
                is_show_hint = false;

                check_game_over(map.map_now);
                change_turn();

                process_ai_move();

                map.map_history.add(map.map_clone(map.map_now));

                return;
            }
        }

        char temp = map.map_now[Y][X];
        //如果不是玩家回合，则不修改
        if(!is_my_turn)
            return;

        pos_current_piece.setPoint(Y,X);
        current_piece = temp;

        if(current_piece != '#')
            piece_selected = true;
        else
            piece_selected = false;
    }

    public void toolbar_mouse_move(MouseEvent e)
    {
        double x = e.getX();
        double y = e.getY();
        int Y = (int)((y-8)/distance);
        if((x>510 && x<610 && y>710 && y<810)||(x>390 && x<490 && y>710 && y<810)||(x>270 && x<370 && y>710 && y<810))
        {
            scene.setCursor(Cursor.HAND);
        }else if(Y > 9)
        {
            scene.setCursor(Cursor.DEFAULT);
        }
    }

    private void process_mouse_move(MouseEvent e)
    {
        double x = e.getX();
        double y = e.getY();
        int X = (int)((x-10)/distance);
        int Y = (int)((y-8)/distance);
        //移到了 char数组索引为 (Y,X)的位置

        if(X < 0 || X > 8 || Y < 0 || Y > 9)
        {
            scene.setCursor(Cursor.DEFAULT);
            return;
        }

        if(is_my_turn)
        {
            if(Character.isLowerCase(map.map_now[Y][X]))
                scene.setCursor(Cursor.HAND);
            else if(piece_selected && is_arraylist_contains_point(get_possible_move_pos(current_piece,get_piece_idx(current_piece), map.map_now),new Point(Y,X)))
                scene.setCursor(Cursor.HAND);
            else scene.setCursor(Cursor.DEFAULT);
        }
    }

    public void process_ai_move()
    {
        if(is_my_turn || is_game_over)
            return;

        switch (ai_mode)
        {
            case Normal:
                map.map_now = ai_normal.afterAIMove(map.map_now);
                break;
            case Rz:
                ai_rz.set_map_stimulation(map.map_now);
                map.map_now = ai_rz.ai_move();
                break;
        }
        check_game_over(map.map_now);
        //move_play();
        change_turn();
    }

    //悔棋
    void regret()
    {
        if(map.map_history.size() == 1 || map.map_history.size() == 2)
        {
            map.map_now = map.map_clone(map.map_initial);
            map.map_history.clear();
            map.map_history.add(map.map_clone(map.map_initial));
            return;
        }
        else
        {
            map.map_now = map.map_history.get(map.map_history.size()-2);
            map.map_history.remove(map.map_history.size()-1);
        }
    }

    public void change_turn()
    {
        scene.setCursor(Cursor.DEFAULT);
        if(is_my_turn)
            is_my_turn = false;
        else
            is_my_turn = true;
    }

    public void get_ai_answer()
    {
        KimiAi.set_board(map.map_now, "红");
        ai_answer.delete(0, ai_answer.length());
        ai_answer.append(KimiAi.get_answer());
    }

    public void check_game_over(char[][] map)
    {
        boolean isBAExist = false;
        boolean isRAExist = false;
        //先判断将帅是否存在
        for (int i = 3; i < 6; i++) {
            for (int j = 0; j < 10; j++) {
                switch (map[j][i]) {
                    case 'A':
                        isBAExist = !isBAExist;
                        break;
                    case 'a':
                        isRAExist = !isRAExist;
                        break;
                    default:
                }
            }
        }

        if(!isBAExist){
            is_game_over = true;
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("游戏结束！");
            alert.setHeaderText("黑方将被吃，红方胜！");
            alert.showAndWait();
            scene.setCursor(Cursor.DEFAULT);
            return;
        }else if(!isRAExist){
            is_game_over = true;
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("游戏结束！");
            alert.setHeaderText("红方将被吃，黑方胜！");
            alert.showAndWait();
            scene.setCursor(Cursor.DEFAULT);
            return;
        }

        if(Util.check_no_way_to_go(map, 'a'))
        {
            is_game_over = true;
            //bgm_play();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("绝杀!");
            alert.setHeaderText("红方无路可走，黑方胜!");
            alert.showAndWait();
            scene.setCursor(Cursor.DEFAULT);
            return;
        }

        if(Util.check_no_way_to_go(map, 'A'))
        {
            is_game_over = true;
            //bgm_play();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("绝杀!");
            alert.setHeaderText("黑方无路可走，红方胜!");
            alert.showAndWait();
            scene.setCursor(Cursor.DEFAULT);
            return;
        }
    }


    boolean is_arraylist_contains_point(ArrayList<Point> list,Point p)
    {
        for(Point q : list)
        {
            if(q.x == p.x && q.y == p.y)
                return true;
        }
        return false;
    }




    //获取当前棋子的索引，默认为空
    public Point get_piece_idx(char current_piece)
    {
        if (current_piece == '#')
            return null;

        return pos_current_piece;
    }

    public void move_piece(Point original_pos,Point dest_pos)
    {
        map.map_now[dest_pos.x][dest_pos.y] = current_piece;
        map.map_now[original_pos.x][original_pos.y] = '#';
    }

    public static ArrayList<Point> get_possible_move_pos(char current_piece, Point pos_piece,char[][] map_now_in)
    {
        ArrayList<Point> possible_move_pos = new ArrayList<>();
        char[][] map_now = map_now_in;
        switch (current_piece)
        {
            //红方帅的移动
            case 'a':   //帅
            {

                Point pos_A = new Point();
                Point pos_left = new Point(pos_piece.x,pos_piece.y-1);
                Point pos_right = new Point(pos_piece.x,pos_piece.y+1);
                Point pos_up = new Point(pos_piece.x-1,pos_piece.y);
                Point pos_down = new Point(pos_piece.x+1,pos_piece.y);
                boolean is_able_to_move_left = false;
                boolean is_able_to_move_right = false;

                for(int i = 0;i <= 2;i++)
                {
                    for (int j = 3;j <= 5;j++)
                    {
                        if(map_now[i][j] == 'A')
                        {
                            pos_A.setPoint(i,j);
                        }
                    }
                }

                //判断是否能直接吃对面将
                int x = pos_piece.x;
                int y = pos_piece.y;
                boolean is_able_to_eat_A = true;
                if(pos_piece.y == pos_A.y)
                {
                    while(Point.is_valid(new Point(x-1,y)))
                    {
                        x--;
                        if(map_now[x][y] != '#' && map_now[x][y] != 'A')
                        {
                            is_able_to_eat_A = false;
                            break;
                        }
                        if (map_now[x][y] == 'A')
                            break;
                    }
                }
                else is_able_to_eat_A = false;

                if(is_able_to_eat_A)
                    possible_move_pos.add(pos_A);


                if(pos_left.y < 3)
                    is_able_to_move_left = false;
                else
                {
                    int pos_x = pos_left.x;
                    int pos_y = pos_left.y;

                    while(Point.is_valid(new Point(pos_x - 1,pos_y)))
                    {
                        pos_x--;
                        if (map_now[pos_x][pos_y] == 'A')
                            break;
                        if(map_now[pos_x][pos_y] != '#' || pos_A.y != pos_y)
                        {
                            is_able_to_move_left = true;
                        }
                    }
                }

                if(pos_right.y > 5)
                    is_able_to_move_right = false;
                else
                {
                    int pos_x = pos_right.x;
                    int pos_y = pos_right.y;
                    while(Point.is_valid(new Point(pos_x - 1,pos_y)))
                    {
                        pos_x--;
                        if (map_now[pos_x][pos_y] == 'A')
                            break;
                        if(map_now[pos_x][pos_y] != '#' || pos_A.y != pos_y)
                        {
                            is_able_to_move_right = true;
                        }
                    }
                }

                if(Point.is_valid(pos_up) && !Character.isLowerCase(map_now[pos_up.x][pos_up.y]) && pos_up.x >= 7)
                    possible_move_pos.add(pos_up);

                if(Point.is_valid(pos_down) && !Character.isLowerCase(map_now[pos_down.x][pos_down.y]) && pos_down.x <= 9)
                    possible_move_pos.add(pos_down);

                if(Point.is_valid(pos_left) && !Character.isLowerCase(map_now[pos_left.x][pos_left.y]) && is_able_to_move_left)
                    possible_move_pos.add(pos_left);

                if (Point.is_valid(pos_right) && !Character.isLowerCase(map_now[pos_right.x][pos_right.y]) && is_able_to_move_right)
                    possible_move_pos.add(pos_right);

                break;
            }
            case 'b':   //士
            {
                //遍历九宫格
                for(int i = 7;i <= 9;i++)
                {
                    for(int j = 3;j <= 5;j++)
                    {
                        //如果不是红方棋子(小写),则继续判断
                        if (!Character.isLowerCase(map_now[i][j]))
                        {
                            Point pos = new Point(i,j);
                            boolean is_diagonal = Math.abs(pos.x - pos_piece.x) == 1 && Math.abs(pos.y - pos_piece.y) == 1;
                            if(is_diagonal)
                            {
                                possible_move_pos.add(pos);
                            }
                        }
                    }
                }
                break;
            }
            case 'c':    //相
            {


                Point pos_left_up = new Point(pos_piece.x - 1,pos_piece.y - 1);
                Point pos_right_up = new Point(pos_piece.x - 1,pos_piece.y + 1);
                Point pos_left_down = new Point(pos_piece.x + 1,pos_piece.y - 1);
                Point pos_right_down = new Point(pos_piece.x + 1,pos_piece.y + 1);

                Point pos_left_up_target = new Point(pos_piece.x - 2,pos_piece.y - 2);
                Point pos_left_down_target = new Point(pos_piece.x + 2,pos_piece.y - 2);
                Point pos_right_up_target = new Point(pos_piece.x - 2,pos_piece.y + 2);
                Point pos_right_down_target = new Point(pos_piece.x + 2,pos_piece.y + 2);


                //如果左上方在界内
                if(Point.is_valid(pos_left_up))
                {
                    //左上方没有棋子
                    if(map_now[pos_left_up.x][pos_left_up.y] == '#')
                    {
                        //如果目标位置没出界，并且没有红色棋子，并且在己方场地内
                        if(Point.is_valid(pos_left_up_target) && !Character.isLowerCase(map_now[pos_left_up_target.x][pos_left_up_target.y]) && pos_left_up_target.x >= 5)
                            possible_move_pos.add(pos_left_up_target);
                    }
                }

                if (Point.is_valid(pos_right_up))
                {
                    if(map_now[pos_right_up.x][pos_right_up.y] == '#')
                    {
                        if(Point.is_valid(pos_right_up_target) && !Character.isLowerCase(map_now[pos_right_up_target.x][pos_right_up_target.y]) && pos_right_up_target.x >= 5)
                            possible_move_pos.add(pos_right_up_target);
                    }
                }

                if (Point.is_valid(pos_left_down))
                {
                    if(map_now[pos_left_down.x][pos_left_down.y] == '#')
                    {
                        if(Point.is_valid(pos_left_down_target)
                                && !Character.isLowerCase(map_now[pos_left_down_target.x][pos_left_down_target.y]) && pos_left_down_target.x >= 5)
                            possible_move_pos.add(pos_left_down_target);
                    }
                }

                if (Point.is_valid(pos_right_down))
                {
                    if(map_now[pos_right_down.x][pos_right_down.y] == '#')
                    {
                        if(Point.is_valid(pos_right_down_target) && !Character.isLowerCase(map_now[pos_right_down_target.x][pos_right_down_target.y]) && pos_right_down_target.x >= 5)
                            possible_move_pos.add(pos_right_down_target);
                    }
                }

                break;
            }
            case 'd':
            {
                //point x是行，y是列


                Point pos_left = new Point(pos_piece.x,pos_piece.y - 1);
                Point pos_right = new Point(pos_piece.x,pos_piece.y + 1);
                Point pos_up = new Point(pos_piece.x - 1,pos_piece.y);
                Point pos_down = new Point(pos_piece.x + 1,pos_piece.y);

                Point pos_left_up_target = new Point(pos_piece.x - 1,pos_piece.y - 2);
                Point pos_left_down_target = new Point(pos_piece.x + 1,pos_piece.y - 2);
                Point pos_top_left_target = new Point(pos_piece.x - 2,pos_piece.y - 1);
                Point pos_top_right_target = new Point(pos_piece.x - 2,pos_piece.y + 1);
                Point pos_right_up_target = new Point(pos_piece.x - 1,pos_piece.y + 2);
                Point pos_right_down_target = new Point(pos_piece.x + 1,pos_piece.y + 2);
                Point pos_bottom_left_target = new Point(pos_piece.x + 2,pos_piece.y - 1);
                Point pos_bottom_right_target = new Point(pos_piece.x + 2,pos_piece.y + 1);


                //如果左边不出界
                if(Point.is_valid(pos_left))
                {
                    //如果左边没有棋子
                    if (map_now[pos_left.x][pos_left.y] == '#')
                    {
                        //如果左上角没出界，并且不是红方棋子，则可以为目标位置
                        if (Point.is_valid(pos_left_up_target) && !Character.isLowerCase(map_now[pos_left_up_target.x][pos_left_up_target.y]))
                            possible_move_pos.add(pos_left_up_target);
                        if (Point.is_valid(pos_left_down_target) && !Character.isLowerCase(map_now[pos_left_down_target.x][pos_left_down_target.y]))
                            possible_move_pos.add(pos_left_down_target);
                    }
                }

                if(Point.is_valid(pos_up))
                {
                    if(map_now[pos_up.x][pos_up.y] == '#')
                    {
                        if(Point.is_valid(pos_top_left_target) && !Character.isLowerCase(map_now[pos_top_left_target.x][pos_top_left_target.y]))
                            possible_move_pos.add(pos_top_left_target);
                        if(Point.is_valid(pos_top_right_target) && !Character.isLowerCase(map_now[pos_top_right_target.x][pos_top_right_target.y]))
                            possible_move_pos.add(pos_top_right_target);
                    }
                }

                if(Point.is_valid(pos_right))
                {
                    if(map_now[pos_right.x][pos_right.y] == '#')
                    {
                        if(Point.is_valid(pos_right_up_target) && !Character.isLowerCase(map_now[pos_right_up_target.x][pos_right_up_target.y]))
                            possible_move_pos.add(pos_right_up_target);
                        if(Point.is_valid(pos_right_down_target) && !Character.isLowerCase(map_now[pos_right_down_target.x][pos_right_down_target.y]))
                            possible_move_pos.add(pos_right_down_target);
                    }
                }


                if(Point.is_valid(pos_down))
                {
                    if(map_now[pos_down.x][pos_down.y] == '#')
                    {
                        if(Point.is_valid(pos_bottom_left_target) && !Character.isLowerCase(map_now[pos_bottom_left_target.x][pos_bottom_left_target.y]))
                            possible_move_pos.add(pos_bottom_left_target);
                        if(Point.is_valid(pos_bottom_right_target) && !Character.isLowerCase(map_now[pos_bottom_right_target.x][pos_bottom_right_target.y]))
                            possible_move_pos.add(pos_bottom_right_target);
                    }
                }
                break;
            }

            case 'e':
            {

                int pos_x = pos_piece.x;
                int pox_y = pos_piece.y;
                //向右找
                while(Point.is_valid(new Point(pos_x,pox_y + 1)))
                {
                    pox_y++;
                    //如果是空位置
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    //如果是红方棋子
                    else if(Character.isLowerCase(map_now[pos_x][pox_y]))
                    {
                        break;
                    }
                    //否则就是黑方棋子
                    else
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                        break;
                    }
                }
                //重置坐标
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                //向上找
                while (Point.is_valid(new Point(pos_x - 1,pox_y)))
                {
                    pos_x--;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else if(Character.isLowerCase(map_now[pos_x][pox_y]))
                    {
                        break;
                    }
                    else
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                        break;
                    }
                }
                //重置坐标
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                //向左找
                while (Point.is_valid(new Point(pos_x,pox_y - 1)))
                {
                    pox_y--;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else if(Character.isLowerCase(map_now[pos_x][pox_y]))
                    {
                        break;
                    }
                    else
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                        break;
                    }
                }
                //重置坐标
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                //向下找
                while (Point.is_valid(new Point(pos_x + 1,pox_y)))
                {
                    pos_x++;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else if(Character.isLowerCase(map_now[pos_x][pox_y]))
                    {
                        break;
                    }
                    else
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                        break;
                    }
                }
                break;

            }

            case 'f':
            {

                //横向遍历
                int flag = 0;  //炮越过的棋子数标识
                int pos_x = pos_piece.x;
                int pox_y = pos_piece.y;
                //向左遍历
                while(Point.is_valid(new Point(pos_x,pox_y - 1)))
                {
                    pox_y--;
                    //左边有空的格子且还没有棋子隔着
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        if(flag == 0)
                            possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    //否则就是遇到棋子了
                    else
                    {
                        if(flag == 1 && !Character.isLowerCase(map_now[pos_x][pox_y]))
                        {
                            possible_move_pos.add(new Point(pos_x,pox_y));
                            break; //结束遍历
                        }
                        flag++;
                    }
                }

                //重置
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                flag = 0;
                //向右遍历
                while(Point.is_valid(new Point(pos_x,pox_y + 1)))
                {
                    pox_y++;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        if(flag == 0)
                            possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else
                    {
                        if(flag == 1 && !Character.isLowerCase(map_now[pos_x][pox_y]))
                        {
                            possible_move_pos.add(new Point(pos_x,pox_y));
                            break;
                        }
                        flag++;
                    }
                }

                //重置
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                flag = 0;
                //向上遍历
                while(Point.is_valid(new Point(pos_x - 1,pox_y)))
                {
                    pos_x--;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        if(flag == 0)
                            possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else
                    {
                        if(flag == 1 && !Character.isLowerCase(map_now[pos_x][pox_y]))
                        {
                            possible_move_pos.add(new Point(pos_x,pox_y));
                            break;
                        }
                        flag++;
                    }
                }

                //重置
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                flag = 0;
                //向下遍历
                while(Point.is_valid(new Point(pos_x + 1,pox_y)))
                {
                    pos_x++;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        if(flag == 0)
                            possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else
                    {
                        if(flag == 1 && !Character.isLowerCase(map_now[pos_x][pox_y]))
                        {
                            possible_move_pos.add(new Point(pos_x,pox_y));
                            break;
                        }
                        flag++;
                    }
                }
                break;
            }

            case 'g':
            {
                //没过河，只检查前面能走吗
                if(pos_piece.x >= 5)
                {
                    //!lowercase只要不是小写就是false
                    if(!Character.isLowerCase(map_now[pos_piece.x - 1][pos_piece.y]))
                    {
                        possible_move_pos.add(new Point(pos_piece.x - 1,pos_piece.y));
                    }
                }
                else
                {
                    Point pos_left = new Point(pos_piece.x,pos_piece.y - 1);
                    Point pos_right = new Point(pos_piece.x,pos_piece.y + 1);
                    Point pos_forward = new Point(pos_piece.x - 1,pos_piece.y);

                    if(Point.is_valid(pos_left))
                    {
                        if (!Character.isLowerCase(map_now[pos_left.x][pos_left.y]))
                            possible_move_pos.add(pos_left);
                    }
                    if(Point.is_valid(pos_right))
                    {
                        if (!Character.isLowerCase(map_now[pos_right.x][pos_right.y]))
                            possible_move_pos.add(pos_right);
                    }
                    if(Point.is_valid(pos_forward))
                    {
                        if (!Character.isLowerCase(map_now[pos_forward.x][pos_forward.y]))
                            possible_move_pos.add(pos_forward);
                    }
                }

                break;
            }

            case 'A':   //将
            {
                //遍历九宫格

                Point pos_a = new Point();
                Point pos_left = new Point(pos_piece.x,pos_piece.y-1);
                Point pos_right = new Point(pos_piece.x,pos_piece.y+1);
                Point pos_up = new Point(pos_piece.x-1,pos_piece.y);
                Point pos_down = new Point(pos_piece.x+1,pos_piece.y);
                boolean is_able_to_move_left = false;
                boolean is_able_to_move_right = false;

                for(int i = 7;i <= 9;i++)
                {
                    for (int j = 3;j <= 5;j++)
                    {
                        if(map_now[i][j] == 'a')
                        {
                            pos_a.setPoint(i,j);
                        }
                    }
                }

                //判断是否能直接吃对面将
                int x = pos_piece.x;
                int y = pos_piece.y;
                boolean is_able_to_eat_a = true;
                if(pos_piece.y == pos_a.y)
                {
                    while(Point.is_valid(new Point(x+1,y)))
                    {
                        x++;
                        if(map_now[x][y] != '#' && map_now[x][y] != 'a')
                        {
                            is_able_to_eat_a = false;
                            break;
                        }
                        if (map_now[x][y] == 'a')
                            break;
                    }
                }
                else is_able_to_eat_a = false;

                if(is_able_to_eat_a)
                    possible_move_pos.add(pos_a);


                if(pos_left.y < 3)
                    is_able_to_move_left = false;
                else
                {
                    int pos_x = pos_left.x;
                    int pos_y = pos_left.y;

                    while(Point.is_valid(new Point(pos_x + 1,pos_y)))
                    {
                        pos_x++;
                        if (map_now[pos_x][pos_y] == 'a')
                            break;
                        if(map_now[pos_x][pos_y] != '#'  || pos_a.y != pos_y)
                        {
                            is_able_to_move_left = true;
                        }

                    }
                }

                if(pos_right.y > 5)
                    is_able_to_move_right = false;
                else
                {
                    int pos_x = pos_right.x;
                    int pos_y = pos_right.y;
                    while(Point.is_valid(new Point(pos_x + 1,pos_y)))
                    {
                        pos_x++;
                        if (map_now[pos_x][pos_y] == 'a')
                            break;
                        if(map_now[pos_x][pos_y] != '#' || pos_a.y != pos_y)
                        {
                            is_able_to_move_right = true;
                        }
                    }
                }

                if(Point.is_valid(pos_up) && !Character.isUpperCase(map_now[pos_up.x][pos_up.y]) && pos_up.x >= 0)
                    possible_move_pos.add(pos_up);

                if(Point.is_valid(pos_down) && !Character.isUpperCase(map_now[pos_down.x][pos_down.y]) && pos_down.x <= 2)
                    possible_move_pos.add(pos_down);

                if(!Character.isUpperCase(map_now[pos_left.x][pos_left.y]) && is_able_to_move_left)
                    possible_move_pos.add(pos_left);

                if (!Character.isUpperCase(map_now[pos_right.x][pos_right.y]) && is_able_to_move_right)
                    possible_move_pos.add(pos_right);

                break;
            }

            case 'B':   //士
            {
                //遍历九宫格
                for(int i = 0;i <= 2;i++)
                {
                    for(int j = 3;j <= 5;j++)
                    {
                        //如果不是红方棋子(小写),则继续判断
                        if (!Character.isUpperCase(map_now[i][j]))
                        {
                            Point pos = new Point(i,j);
                            boolean is_diagonal = Math.abs(pos.x - pos_piece.x) == 1 && Math.abs(pos.y - pos_piece.y) == 1;
                            if(is_diagonal)
                            {
                                possible_move_pos.add(pos);
                            }
                        }
                    }
                }
                break;
            }

            case 'C':    //相
            {

                Point pos_left_up = new Point(pos_piece.x - 1,pos_piece.y - 1);
                Point pos_right_up = new Point(pos_piece.x - 1,pos_piece.y + 1);
                Point pos_left_down = new Point(pos_piece.x + 1,pos_piece.y - 1);
                Point pos_right_down = new Point(pos_piece.x + 1,pos_piece.y + 1);

                Point pos_left_up_target = new Point(pos_piece.x - 2,pos_piece.y - 2);
                Point pos_left_down_target = new Point(pos_piece.x + 2,pos_piece.y - 2);
                Point pos_right_up_target = new Point(pos_piece.x - 2,pos_piece.y + 2);
                Point pos_right_down_target = new Point(pos_piece.x + 2,pos_piece.y + 2);


                //如果左上方在界内
                if(Point.is_valid(pos_left_up))
                {
                    //左上方没有棋子
                    if(map_now[pos_left_up.x][pos_left_up.y] == '#')
                    {
                        //如果目标位置没出界，并且没有黑色棋子，并且在己方场地内
                        if(Point.is_valid(pos_left_up_target) && !Character.isUpperCase(map_now[pos_left_up_target.x][pos_left_up_target.y]) && pos_left_up_target.x <= 4)
                            possible_move_pos.add(pos_left_up_target);
                    }
                }

                if (Point.is_valid(pos_right_up))
                {
                    if(map_now[pos_right_up.x][pos_right_up.y] == '#')
                    {
                        if(Point.is_valid(pos_right_up_target) && !Character.isUpperCase(map_now[pos_right_up_target.x][pos_right_up_target.y]) && pos_right_up_target.x <= 4)
                            possible_move_pos.add(pos_right_up_target);
                    }
                }

                if (Point.is_valid(pos_left_down))
                {
                    if(map_now[pos_left_down.x][pos_left_down.y] == '#')
                    {
                        if(Point.is_valid(pos_left_down_target)
                                && !Character.isUpperCase(map_now[pos_left_down_target.x][pos_left_down_target.y]) && pos_left_down_target.x <= 4)
                            possible_move_pos.add(pos_left_down_target);
                    }
                }

                if (Point.is_valid(pos_right_down))
                {
                    if(map_now[pos_right_down.x][pos_right_down.y] == '#')
                    {
                        if(Point.is_valid(pos_right_down_target) && !Character.isUpperCase(map_now[pos_right_down_target.x][pos_right_down_target.y]) && pos_right_down_target.x <= 4)
                            possible_move_pos.add(pos_right_down_target);
                    }
                }
                break;
            }

            case 'D':
            {
                //point x是行，y是列


                Point pos_left = new Point(pos_piece.x,pos_piece.y - 1);
                Point pos_right = new Point(pos_piece.x,pos_piece.y + 1);
                Point pos_up = new Point(pos_piece.x - 1,pos_piece.y);
                Point pos_down = new Point(pos_piece.x + 1,pos_piece.y);

                Point pos_left_up_target = new Point(pos_piece.x - 1,pos_piece.y - 2);
                Point pos_left_down_target = new Point(pos_piece.x + 1,pos_piece.y - 2);
                Point pos_top_left_target = new Point(pos_piece.x - 2,pos_piece.y - 1);
                Point pos_top_right_target = new Point(pos_piece.x - 2,pos_piece.y + 1);
                Point pos_right_up_target = new Point(pos_piece.x - 1,pos_piece.y + 2);
                Point pos_right_down_target = new Point(pos_piece.x + 1,pos_piece.y + 2);
                Point pos_bottom_left_target = new Point(pos_piece.x + 2,pos_piece.y - 1);
                Point pos_bottom_right_target = new Point(pos_piece.x + 2,pos_piece.y + 1);


                //如果左边不出界
                if(Point.is_valid(pos_left))
                {
                    //如果左边没有棋子
                    if (map_now[pos_left.x][pos_left.y] == '#')
                    {
                        //如果左上角没出界，并且不是红方棋子，则可以为目标位置
                        if (Point.is_valid(pos_left_up_target) && !Character.isUpperCase(map_now[pos_left_up_target.x][pos_left_up_target.y]))
                            possible_move_pos.add(pos_left_up_target);
                        if (Point.is_valid(pos_left_down_target) && !Character.isUpperCase(map_now[pos_left_down_target.x][pos_left_down_target.y]))
                            possible_move_pos.add(pos_left_down_target);
                    }
                }

                if(Point.is_valid(pos_up))
                {
                    if(map_now[pos_up.x][pos_up.y] == '#')
                    {
                        if(Point.is_valid(pos_top_left_target) && !Character.isUpperCase(map_now[pos_top_left_target.x][pos_top_left_target.y]))
                            possible_move_pos.add(pos_top_left_target);
                        if(Point.is_valid(pos_top_right_target) && !Character.isUpperCase(map_now[pos_top_right_target.x][pos_top_right_target.y]))
                            possible_move_pos.add(pos_top_right_target);
                    }
                }

                if(Point.is_valid(pos_right))
                {
                    if(map_now[pos_right.x][pos_right.y] == '#')
                    {
                        if(Point.is_valid(pos_right_up_target) && !Character.isUpperCase(map_now[pos_right_up_target.x][pos_right_up_target.y]))
                            possible_move_pos.add(pos_right_up_target);
                        if(Point.is_valid(pos_right_down_target) && !Character.isUpperCase(map_now[pos_right_down_target.x][pos_right_down_target.y]))
                            possible_move_pos.add(pos_right_down_target);
                    }
                }


                if(Point.is_valid(pos_down))
                {
                    if(map_now[pos_down.x][pos_down.y] == '#')
                    {
                        if(Point.is_valid(pos_bottom_left_target) && !Character.isUpperCase(map_now[pos_bottom_left_target.x][pos_bottom_left_target.y]))
                            possible_move_pos.add(pos_bottom_left_target);
                        if(Point.is_valid(pos_bottom_right_target) && !Character.isUpperCase(map_now[pos_bottom_right_target.x][pos_bottom_right_target.y]))
                            possible_move_pos.add(pos_bottom_right_target);
                    }
                }
                break;
            }

            case 'E':
            {

                int pos_x = pos_piece.x;
                int pox_y = pos_piece.y;
                //向右找
                while(Point.is_valid(new Point(pos_x,pox_y + 1)))
                {
                    pox_y++;
                    //如果是空位置
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    //如果是黑方棋子
                    else if(Character.isUpperCase(map_now[pos_x][pox_y]))
                    {
                        break;
                    }
                    //否则就是红方棋子
                    else
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                        break;
                    }
                }
                //重置坐标
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                //向上找
                while (Point.is_valid(new Point(pos_x - 1,pox_y)))
                {
                    pos_x--;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else if(Character.isUpperCase(map_now[pos_x][pox_y]))
                    {
                        break;
                    }
                    else
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                        break;
                    }
                }
                //重置坐标
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                //向左找
                while (Point.is_valid(new Point(pos_x,pox_y - 1)))
                {
                    pox_y--;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else if(Character.isUpperCase(map_now[pos_x][pox_y]))
                    {
                        break;
                    }
                    else
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                        break;
                    }
                }
                //重置坐标
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                //向下找
                while (Point.is_valid(new Point(pos_x + 1,pox_y)))
                {
                    pos_x++;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else if(Character.isUpperCase(map_now[pos_x][pox_y]))
                    {
                        break;
                    }
                    else
                    {
                        possible_move_pos.add(new Point(pos_x,pox_y));
                        break;
                    }
                }
                break;
            }

            case 'F':
            {

                //横向遍历
                int flag = 0;  //炮越过的棋子数标识
                int pos_x = pos_piece.x;
                int pox_y = pos_piece.y;
                //向左遍历
                while(Point.is_valid(new Point(pos_x,pox_y - 1)))
                {
                    pox_y--;
                    //左边有空的格子且还没有棋子隔着
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        if(flag == 0)
                            possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    //否则就是遇到棋子了
                    else
                    {
                        if(flag == 1 && !Character.isUpperCase(map_now[pos_x][pox_y]))
                        {
                            possible_move_pos.add(new Point(pos_x,pox_y));
                            break; //结束遍历
                        }
                        flag++;
                    }
                }

                //重置
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                flag = 0;
                //向右遍历
                while(Point.is_valid(new Point(pos_x,pox_y + 1)))
                {
                    pox_y++;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        if(flag == 0)
                            possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else
                    {
                        if(flag == 1 && !Character.isUpperCase(map_now[pos_x][pox_y]))
                        {
                            possible_move_pos.add(new Point(pos_x,pox_y));
                            break;
                        }
                        flag++;
                    }
                }

                //重置
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                flag = 0;
                //向上遍历
                while(Point.is_valid(new Point(pos_x - 1,pox_y)))
                {
                    pos_x--;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        if(flag == 0)
                            possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else
                    {
                        if(flag == 1 && !Character.isUpperCase(map_now[pos_x][pox_y]))
                        {
                            possible_move_pos.add(new Point(pos_x,pox_y));
                            break;
                        }
                        flag++;
                    }
                }

                //重置
                pos_x = pos_piece.x;
                pox_y = pos_piece.y;
                flag = 0;
                //向下遍历
                while(Point.is_valid(new Point(pos_x + 1,pox_y)))
                {
                    pos_x++;
                    if(map_now[pos_x][pox_y] == '#')
                    {
                        if(flag == 0)
                            possible_move_pos.add(new Point(pos_x,pox_y));
                    }
                    else
                    {
                        if(flag == 1 && !Character.isUpperCase(map_now[pos_x][pox_y]))
                        {
                            possible_move_pos.add(new Point(pos_x,pox_y));
                            break;
                        }
                        flag++;
                    }
                }
                break;
            }

            case 'G':
            {


                //没过河，只检查前面能走吗
                if(pos_piece.x <= 4)
                {
                    if(!Character.isUpperCase(map_now[pos_piece.x + 1][pos_piece.y]))
                    {
                        possible_move_pos.add(new Point(pos_piece.x + 1,pos_piece.y));
                    }
                }
                else
                {
                    Point pos_left = new Point(pos_piece.x,pos_piece.y - 1);
                    Point pos_right = new Point(pos_piece.x,pos_piece.y + 1);
                    Point pos_forward = new Point(pos_piece.x + 1,pos_piece.y);

                    if(Point.is_valid(pos_left))
                    {
                        if (!Character.isUpperCase(map_now[pos_left.x][pos_left.y]))
                            possible_move_pos.add(pos_left);
                    }
                    if(Point.is_valid(pos_right))
                    {
                        if (!Character.isUpperCase(map_now[pos_right.x][pos_right.y]))
                            possible_move_pos.add(pos_right);
                    }
                    if(Point.is_valid(pos_forward))
                    {
                        if (!Character.isUpperCase(map_now[pos_forward.x][pos_forward.y]))
                            possible_move_pos.add(pos_forward);
                    }
                }

                break;
            }

            case '#':

        }

        //返回位置可能性 （可能为空
        return possible_move_pos;
    }

    public static ArrayList<Point> get_possible_move_pos(Point p, char[][] map_now)
    {
        return get_possible_move_pos(map_now[p.x][p.y], p, map_now);
    }
//    public void move_play(){
//        MediaPlayer move_player = new MediaPlayer(ResourcesManager.getInstance().get_media(ResID.sound_piece_move));
//        move_player.play();
//    }
//    public void bgm_play(){
//        if(!is_game_over){
//            bgm_player.setAutoPlay(true);
//            bgm_player.play();
//        }else{
//            bgm_player.stop();
//        }
//    }
}
