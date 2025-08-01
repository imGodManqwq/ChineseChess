package game.org.example;

import cn.hutool.core.collection.CollUtil;
import game.util.Message;
import game.util.MoonshotAiUtils;
import game.util.RoleEnum;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Message> messages = CollUtil.newArrayList(
                new Message(RoleEnum.system.name(), "你是kimi AI,由 Moonshot AI 提供的人工智能助手，你更擅长中文的对话，是中国象棋高手，你会为用户提供安全、准确、有帮助的回答"),
                new Message(RoleEnum.user.name(),
                        "{{'E','D','C','B','A','B','C','D','E'},\n" +
                                "{'#','#','#','#','#','#','#','#','#'},\n" +
                                "{'#','F','#','#','#','#','#','F','#'},\n" +
                                "{'G','#','G','#','G','#','G','#','G'},\n" +
                                "{'#','#','#','#','#','#','#','#','#'},\n" +
                                "{'#','#','#','#','#','#','#','#','#'},\n" +
                                "{'g','#','g','#','g','#','g','#','g'},\n" +
                                "{'#','f','#','#','#','#','#','f','#'},\n" +
                                "{'#','#','#','#','#','#','#','#','#'},\n" +
                                "{'e','d','c','b','a','b','c','d','e'}}\n" +
                                "你是中国象棋大师，上面是一个用大小为[10][9]的char类型数组表示的中国象棋棋局，其中，大写字母为黑方棋子，小写字母为红方棋子，车是e,马是d,相是c,士是b,帅是a,炮是f,兵是g,#是占位符，表示这个位置没有棋子。" +
                                "我是红方，我只能移动小写字母代表的棋子。现在轮到我下棋，帮我想一下我下一步移动什么棋子最好,不能显示你的分析过程，只需要策略，否则我会惩罚你" +
                                "回答字数需要为20个字,并且是文言文的形式")
        );

        String msg = MoonshotAiUtils.chat("moonshot-v1-8k",messages);
        System.out.println(msg);
    }
}
