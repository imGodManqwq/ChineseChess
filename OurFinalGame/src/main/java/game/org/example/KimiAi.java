package game.org.example;

import cn.hutool.core.collection.CollUtil;
import game.Util;
import game.util.Message;
import game.util.MoonshotAiUtils;
import game.util.RoleEnum;

import java.util.List;

public class KimiAi
{
    public static void set_board(char[][] map, String player)
    {
        String  content1 = Util.convert_map_to_string(map) +
                "你是中国象棋大师，上面是一个用大小为[10][9]的char类型数组表示的中国象棋棋局，" +
                "其中，大写字母为黑方棋子，小写字母为红方棋子，车是e,马是d,相是c,士是b,帅是a,炮是f,兵是g,#是占位符，表示这个位置没有棋子。" +
                "我是" + player +"方，我只能移动小写字母所代表的棋子，现在轮到我下棋，" +
                "你来帮我分析一下局势，告诉我我应该关注对方的什么棋子比较好，不要告诉我你的分析过程，你不需要给出最佳答案" +
                "回答字数为15到25个字之间，不能出现字母";
        String content2 = Util.convert_map_to_string(map) +
                "你是中国象棋大师，上面是一个用大小为[10][9]的char类型数组表示的中国象棋棋局，" +
                "其中，大写字母为黑方棋子，小写字母为红方棋子，车是e,马是d,相是c,士是b,帅是a,炮是f,兵是g,#是占位符，表示这个位置没有棋子。" +
                "我是" + player +"方，我只能移动小写字母所代表的棋子，现在轮到我下棋，" +
                "你来帮我分析一下局势，告诉我我应该关注自己的什么棋子比较好，不要告诉我你的分析过程，你不需要给出最佳答案" +
                "回答字数为15到25个字之间，不能出现字母。";

        if(Math.random() > 0.5){
            messages = CollUtil.newArrayList(new Message(RoleEnum.system.name(), "你是kimi AI,由 Moonshot AI 提供的人工智能，你更擅长中文的对话，是中国象棋高手，你会为用户提供安全、准确、有帮助的回答"),
                    new Message(RoleEnum.user.name(), content1));
        }else{
            messages = CollUtil.newArrayList(new Message(RoleEnum.system.name(), "你是kimi AI,由 Moonshot AI 提供的人工智能，你更擅长中文的对话，是中国象棋高手，你会为用户提供安全、准确、有帮助的回答"),
                    new Message(RoleEnum.user.name(), content2));
        }
    }

    //帮我想一下我下一步移动什么棋子最好,不能显示你的分析过程，只需要策略，否则我会惩罚你

    public static String get_answer()
    {
        String str = MoonshotAiUtils.chat("moonshot-v1-8k",messages);
        if (str.equals("null"))
            return "Ai繁忙，请1min后再试";
        else
            return str;
    }

    private static List<Message> messages;


}
