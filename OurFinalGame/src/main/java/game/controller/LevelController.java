package game.controller;


import game.scene.GameSceneAi;
import game.scene.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import static game.scene.GameSceneAi.ai_mode;

public class LevelController {

    @FXML
    private ImageView normal_btn;

    @FXML
    private ImageView easy_btn;

    @FXML
    private ImageView back_btn;

    @FXML
    void normal_clicked(MouseEvent event) {
        //调整AI难度为普通
        ai_mode = GameSceneAi.AiMode.Normal;
        SceneManager.getInstance().switch_scene(SceneManager.SceneType.GameSceneAi);
    }

    @FXML
    void normal_entered(MouseEvent event) {
        normal_btn.setOpacity(0.8);
    }

    @FXML
    void normal_exited(MouseEvent event) {
        normal_btn.setOpacity(1.0);
    }

    @FXML
    void easy_clicked(MouseEvent event) {
        //调整AI难度为弱智
        ai_mode = GameSceneAi.AiMode.Rz;
        SceneManager.getInstance().switch_scene(SceneManager.SceneType.GameSceneAi);
    }

    @FXML
    void easy_entered(MouseEvent event) {
        easy_btn.setOpacity(0.8);
    }

    @FXML
    void easy_exited(MouseEvent event) {
        easy_btn.setOpacity(1.0);
    }

    @FXML
    void back_clicked(MouseEvent event) {
        SceneManager.getInstance().switch_scene(SceneManager.SceneType.MenuScene);
    }

    @FXML
    void back_entered(MouseEvent event) {
        back_btn.setOpacity(0.8);
    }

    @FXML
    void back_exited(MouseEvent event) {
        back_btn.setOpacity(1.0);
    }

}
