package game.scene;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

import java.io.IOException;

public class LoginScene extends Scene
{

    // 自己维护的布局
    public Pane login_pane;

    LoginScene()
    {
        //初始化pane
        try
        {
            login_pane = FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        scene = new javafx.scene.Scene(login_pane);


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
