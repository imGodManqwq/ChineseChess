package game.controller;

import Client.MyClient;
import game.scene.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import static game.controller.MenuController.net_able;

import java.io.File;
import java.io.IOException;

public class LoginController {

    @FXML
    private PasswordField password;

    @FXML
    private ImageView to_register_btn;

    @FXML
    private TextField id;

    @FXML
    private ImageView login_btn;

    @FXML
    private ImageView off_line_btn;

    @FXML
    void login_clicked(MouseEvent event) throws IOException {
        MyClient.getInstance().setId(id.getText());
        MyClient.getInstance().setPassword(password.getText());
        if(MyClient.getInstance().loginVerify(id.getText(),password.getText()))
        {
            SceneManager.getInstance().switch_scene(SceneManager.SceneType.MenuScene);
        }
        else
        {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("提示！");
            alert.setHeaderText("登陆失败，请检查用户ID或密码");
            alert.showAndWait();
        }
    }

    @FXML
    void login_entered(MouseEvent event) {
        login_btn.setOpacity(0.8);
    }

    @FXML
    void login_exited(MouseEvent event) {
        login_btn.setOpacity(1);
    }

    @FXML
    void to_register_clicked(MouseEvent event) {
        SceneManager.getInstance().switch_scene(SceneManager.SceneType.RegisterScene);
    }

    @FXML
    void to_register_entered(MouseEvent event) {
        to_register_btn.setOpacity(0.8);
    }

    @FXML
    void to_register_exited(MouseEvent event) {
        to_register_btn.setOpacity(1);
    }

    @FXML
    void off_line_game(MouseEvent event) {
        net_able = false;
        SceneManager.getInstance().switch_scene(SceneManager.SceneType.MenuScene);
    }

    @FXML
    void off_line_entered(MouseEvent event) {
        off_line_btn.setOpacity(0.8);
    }

    @FXML
    void off_line_exited(MouseEvent event) {
        off_line_btn.setOpacity(1);
    }
}
