package game.scene;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

import java.io.IOException;

public class LevelScene extends Scene
{

    //menu_scene 自己维护的布局
    public Pane level_pane;

    LevelScene()
    {
        //初始化pane
        try
        {
            level_pane = FXMLLoader.load(getClass().getResource("/fxml/ai_level.fxml"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        scene = new javafx.scene.Scene(level_pane);


    }

    @Override
    public void on_enter()
    {

    }

    @Override
    public void on_update()
    {

    }

    @Override
    public void on_render()
    {

    }

    @Override
    public void on_exit()
    {

    }


}
