package game.scene;

import game.resources.ResID;
import game.resources.ResourcesManager;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;



public class SceneManager
{
    public static SceneManager getInstance()
    {
        return instance;
    }

    private SceneManager()
    {

    }

    public enum SceneType
    {
        MenuScene,
        GameScene,
        LoginScene,
        RegisterScene,
        GameSceneOnline,
        GameSceneAi,
        LevelScene
    }

    public void on_update()
    {
        current_scene.on_update();
    }

    //将当前场景的内容设置到舞台上
    public void on_render(Stage stage)
    {
        current_scene.on_render();
        if(stage.getScene() != current_scene.scene)
        {
            stage.setScene(current_scene.scene);
        }
    }

    //切换场景
    public void switch_scene(SceneType type)
    {
        //当前场景的亡语
        current_scene.on_exit();
        //切换场景
        switch (type)
        {
            case MenuScene:
                current_scene = menu_scene;
                current_scene_type = SceneType.MenuScene;
                break;
            case GameScene:
                current_scene = game_scene;
                current_scene_type = SceneType.GameScene;
                break;
            case LoginScene:
                current_scene = login_scene;
                current_scene_type = SceneType.LoginScene;
                break;
            case RegisterScene:
                current_scene = register_scene;
                current_scene_type = SceneType.RegisterScene;
                break;
            case GameSceneOnline:
                current_scene = game_oline_scene;
                current_scene_type = SceneType.GameSceneOnline;
                break;
            case GameSceneAi:
                current_scene = game_ai_scene;
                current_scene_type = SceneType.GameSceneAi;
                break;
            case LevelScene:
                current_scene = level_scene;
                current_scene_type = SceneType.LevelScene;
                break;
        }
        //最后执行新场景的进入函数
        current_scene.on_enter();
    }

    public SceneType current_scene_type = SceneType.MenuScene;
    private static final SceneManager instance = new SceneManager();
    //public static MediaPlayer bgm_player = new MediaPlayer(ResourcesManager.getInstance().get_media(ResID.sound_bgm));

    private Scene menu_scene = new MenuScene();
    private Scene game_scene = new GameScene();
    private Scene login_scene = new LoginScene();
    private Scene register_scene = new RegisterScene();
    private Scene game_oline_scene = new GameSceneOnline();
    private Scene game_ai_scene = new GameSceneAi();
    private Scene level_scene = new LevelScene();


    private Scene current_scene = login_scene;
}