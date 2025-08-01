package game.controller;

import Client.MyClient;
import game.scene.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class RegisterController {

    @FXML
    private TextField name_register;

    @FXML
    private TextField password_register;

    @FXML
    private TextField id_register;

    @FXML
    private ImageView register_btn;

    @FXML
    void register_clicked(MouseEvent event) throws IOException {
        //将注册信息传入数据库
        if(MyClient.getInstance().registerVerify(id_register.getText(),password_register.getText(),name_register.getText()))
        {
            SceneManager.getInstance().switch_scene(SceneManager.SceneType.LoginScene);
        }
        else{
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("提示！");
            alert.setHeaderText("注册失败，该ID已被注册");
            alert.showAndWait();
        }
    }

    @FXML
    void register_entered(MouseEvent event) {
        register_btn.setOpacity(0.8);
    }

    @FXML
    void register_exited(MouseEvent event) {
        register_btn.setOpacity(1);
    }

}
