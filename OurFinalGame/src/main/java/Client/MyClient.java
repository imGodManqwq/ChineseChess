package Client;


import Sever.Model;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;


class Command{
    public static final String REGISTERCOM="REGISTERCOM";//请求注册命令
    public static final String LOGINCOM="LOGINCOM";//请求登录命令
    public static final String CHECKCOM = "CHECKCOM";       // 请求更新命令
    public static final String PUTCOM = "PUTCOM";     // 下棋命令
    public static final String CANCLESEARCHCOM="CANCLESEARCHCOM";//取消匹配命令
    public static final String SEARCHCOM="SEARCHCOM";//匹配命令

//    public static final String WINCOM = "WINCOM";     // 获胜命令
//    public static final String SURRENDERCOM = "SURRENDERCOM";     // 认输命令
    public static final String ISHAVECOM="ISHAVECOM";//请示是否有对手
    public static final String GETCOLORCOM="GETCOLORCOM";//请示颜色

}
public class MyClient {
    private static MyClient instance;

    public static MyClient getInstance()
    {
        if(instance==null)
        {
            instance=new MyClient();

        }
        return instance;
    }

//    public enum PlayerType
//    {
//        Red,
//        Black
//    }
    private String id;
    private String password;
    private String username;

    private Socket socket;
    public Model model=new Model();
    public boolean is_my_turn=true;
    public String player_type="Red";
    public void setId(String line)
    {
        this.id=line;
    }
    public void setPassword(String line)
    {
        this.password=line;
    }

    public void setUsername(String line)
    {
        this.username=line;
    }

    public String getId()
    {
        return id;
    }
    
    private final String ip="192.168.215.202";

//    public void connectMySever() throws IOException {
//        try{
//            socket=new Socket(ip,8080);
//            System.out.println("客户端线程启动");
//        }catch (IOException e)
//        {
//            e.printStackTrace();
//        }
//
//
//    }
    public boolean registerVerify(String id,String password,String username) throws IOException {
        try {
            socket = new Socket(ip,8080);
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
            StringBuilder builder = new StringBuilder();
            builder.append(Command.REGISTERCOM);
            builder.append("/");
            builder.append(id);
            builder.append("/");
            builder.append(password);
            builder.append("/");
            builder.append(username);
            String info = builder.toString();
            System.out.println("客户端发送了:"+info);
            out.println(info);
            while(true)
            {
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                String line = in.readLine();
                System.out.println(line);
                if(line!=null)
                {
                    if(line.contains("TRUE")){
                        return true;
                    } else{
                        return false;
                    }
                }
            }

        }catch (IOException e)
        {
            e.printStackTrace();
        }
        return false;
    }

    public boolean loginVerify(String id,String password) throws IOException//发送登录信息验证
    {
        try {
        socket = new Socket(ip,8080);
        PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
        StringBuilder builder = new StringBuilder();
        builder.append(Command.LOGINCOM);
        builder.append("/");
        builder.append(id);
        builder.append("/");
        builder.append(password);
        String info = builder.toString();
        System.out.println("客户端发送了:"+info);
        out.println(info);
            while(true)
            {
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                String line = in.readLine();
                System.out.println(line);
                if(line!=null)
                {
                    if(line.contains("TRUE")){
                        return true;
                    } else{
                        return false;
                    }
                }
            }
    }catch (IOException e)
    {
        e.printStackTrace();
    }
        return false;
    }

//    public void GetColor(String id)
//    {
//        try {
//            socket=new Socket(ip,8080);
//            StringBuilder builder=new StringBuilder();
//            builder.append(Command.GETCOLORCOM);
//            builder.append("/");
//            builder.append(id);
//            PrintWriter writer=new PrintWriter(socket.getOutputStream(),true);
//            writer.println(builder);
//            System.out.println("向服务器发送了颜色请求");
//
//            while (true)
//            {
//                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
//                String line = in.readLine();
//                System.out.println(line);
//                if(line!=null)
//                {
//                    if(line.contains("Red")){
//                        player_type="Red";
//                        is_my_turn=true;
//                        break;
////                        socket.close();
////                        return true;
//                    } else{
////                        socket.close();
////                        return false;
//                        player_type="Black";
//                        is_my_turn=false;
//                        break;
//                    }
//                }
////                socket.close();
//            }
//        } catch (UnknownHostException e) {
//            throw new RuntimeException(e);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }


    public void  Search(String id) {
        try {
            socket=new Socket(ip,8080);
            StringBuilder builder=new StringBuilder();
            builder.append(Command.SEARCHCOM);
            builder.append("/");
            builder.append(id);
            PrintWriter writer=new PrintWriter(socket.getOutputStream(),true);
            writer.println(builder);
            System.out.println("向服务器发送了匹配请求");
            while (true)
            {
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                String line = in.readLine();
                System.out.println(line);
                if(line!=null)
                {
                    if(line.contains("Red")){
                        player_type="Red";
                        is_my_turn=true;
                        break;
//                        socket.close();
//                        return true;
                    } else{
//                        socket.close();
//                        return false;
                        player_type="Black";
                        is_my_turn=false;
                        break;
                    }
                }
//                socket.close();
            }

        }catch (IOException e)
        {
            e.printStackTrace();
        }

    }

    public void CancelSearch() throws IOException {
        socket=new Socket(ip,8080);
        StringBuilder builder=new StringBuilder();
        builder.append(Command.CANCLESEARCHCOM);
        builder.append("/");
        builder.append(id);
        PrintWriter writer=new PrintWriter(socket.getOutputStream(),true);
        writer.println(builder);
    }

    public void putChess(int X,int Y,int CurX,int CurY)
    {
        try{
                socket=new Socket(ip,8080);
                PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
                StringBuilder builder = new StringBuilder();
                builder.append(Command.PUTCOM);
                builder.append("/");
                builder.append(X);
                builder.append("/");
                builder.append(Y);
                builder.append("/");
                builder.append(CurX);
                builder.append("/");
                builder.append(CurY);
                String line = builder.toString();
                out.println(line);
//                new Thread()
//                {
//                    public void run()
//                    {
//                        try {
//                            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
//                            Model model1 = (Model) in.readObject();
//                            for(int i=0;i<10;i++)
//                            {
//                                for(int j=0;j<9;j++)
//                                {
//                                    if(model1.ChessBoard[i][j]!=model.ChessBoard[i][j])
//                                    {
//                                        model.ChessBoard[i][j]=model1.ChessBoard[i][j];
//                                    }
//                                }
//                            }
//                        }
//                        catch (IOException | ClassNotFoundException e)
//                        {
//                            e.printStackTrace();
//                        }
//
//                    }
//                }.start();
            is_my_turn=false;

        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isHave(String id){
        try {
            Socket socket=new Socket(ip,8080);
            StringBuilder builder=new StringBuilder();
            builder.append(Command.ISHAVECOM);
            builder.append("/");
            builder.append(id);
            PrintWriter writer=new PrintWriter(socket.getOutputStream(),true);
            writer.println(builder);
            while (true)
            {
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                String line = in.readLine();
                System.out.println(line);
                if(line!=null)
                {
                    if(line.contains("HAVE")){
                        System.out.println(line);
                        socket.close();
                        return true;
                    } else{
                        socket.close();
                        return false;
                    }
                }
//                socket.close();
            }

        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

//    public boolean CheckChess(int posx,int posy,int curx,int cury)//检查是否合理
//    {
//        return true;
//    }

//    public void CheckWin()
//    {
//        //如果赢了，显示胜利界面(model的winner的id为自己)
//    }

    public void CheckUpdate() throws IOException, ClassNotFoundException {
        socket=new Socket(ip,8080);
        PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
        StringBuilder builder = new StringBuilder();
        builder.append(Command.CHECKCOM);
        String line=builder.toString();
        out.println(line);

        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
        Model model1 = (Model) in.readObject();
        if(!isSame(model1))
        {
            for(int i=0;i<10;i++)
            {
                for(int j=0;j<9;j++)
                {
                    if(model1.ChessBoard[i][j]!=model.ChessBoard[i][j])
                    {
                        model.ChessBoard[i][j]=model1.ChessBoard[i][j];
                    }
                }
            }
            is_my_turn=true;
        }

        else {

        }


//        model.setSurrenderId(model1.getSurrenderId());
//        model.setWinnerId(model1.getWinnerId());
//        //重绘棋局(写在游戏界面内，客户端负责传model的数据)
//        CheckWin();
    }
    public boolean isSame(Model model1)
    {
        for (int i=0;i<10;i++)
        {
            for (int j=0;j<9;j++)
            {
                if(model.ChessBoard[i][j]!=model1.ChessBoard[i][j])
                {
                    return false;
                }
            }
        }
        return true;
    }

//    public void SendWin() throws IOException {
//        try {
//            socket=new Socket(ip,8080);
//            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
//            StringBuilder builder = new StringBuilder();
//            builder.append(Command.WINCOM);
//            //传哪个客户端胜利
//        }catch (IOException e)
//        {
//            e.printStackTrace();
//        }
//
//    }

//    public void SendSurrender() throws IOException {
//        try {
//            socket=new Socket(ip,8080);
//            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
//            StringBuilder builder = new StringBuilder();
//            builder.append(Command.SURRENDERCOM);
//        }catch (IOException e)
//        {
//            e.printStackTrace();
//        }
//
//    }


//
//    public static void main(String[] args) throws IOException {
//        MyClient.getInstance().connectMySever();
//    }



}
