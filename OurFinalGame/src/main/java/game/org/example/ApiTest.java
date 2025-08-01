package game.org.example;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.FileUtil;
import game.util.Message;
import game.util.MoonshotAiUtils;
import game.util.RoleEnum;
import org.junit.Test;



import java.util.List;

public class ApiTest {

    @Test
    public void getModelList() {
        System.out.println(MoonshotAiUtils.getModelList());
    }

    @Test
    public void uploadFile() {
        System.out.println(MoonshotAiUtils.uploadFile(FileUtil.file("F:\\gal\\Ever17\\script_mod.txt")));
    }

    @Test
    public void getFileList() {
        System.out.println(MoonshotAiUtils.getFileList());
    }

    @Test
    public void deleteFile() {
        System.out.println(MoonshotAiUtils.deleteFile("co17orilnl9coc91noh0"));
        System.out.println(MoonshotAiUtils.getFileList());
    }

    @Test
    public void getFileContent() {
        System.out.println(MoonshotAiUtils.getFileContent("co18sokudu6bc6fqdhhg"));
    }

    @Test
    public void getFileDetail() {
        System.out.println(MoonshotAiUtils.getFileDetail("co18sokudu6bc6fqdhhg"));
    }

    @Test
    public void estimateTokenCount() {
        List<Message> messages = CollUtil.newArrayList(
                new Message(RoleEnum.system.name(), "你是kimi AI"),
                new Message(RoleEnum.user.name(), "hello")
        );
        System.out.println(MoonshotAiUtils.estimateTokenCount("moonshot-v1-8k", messages));
    }

    @Test
    public void chat(){
        List<Message> messages = CollUtil.newArrayList(
                new Message(RoleEnum.system.name(), "你是kimi AI"),
                new Message(RoleEnum.user.name(), "hello")
        );
        MoonshotAiUtils.chat("moonshot-v1-8k",messages);
    }

}