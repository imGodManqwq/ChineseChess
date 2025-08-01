package game.scene;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

import java.io.IOException;

public class RegisterScene extends Scene
{

    //menu_scene 自己维护的布局
    public Pane register_pane;

    RegisterScene()
    {
        //初始化pane
        try
        {
            register_pane = FXMLLoader.load(getClass().getResource("/fxml/register.fxml"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        scene = new javafx.scene.Scene(register_pane);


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
