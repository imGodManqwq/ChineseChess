package Sever;

import game.org.example.DataBase;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;

class CommandOption{
    public static final String REGISTERCOM="REGISTERCOM";//请求注册命令
    public static final String LOGINCOM="LOGINCOM";//请求登录命令
    public static final String CHECKCOM = "CHECKCOM";       // 请求更新命令
    public static final String PUTCOM = "PUTCOM";     // 下棋命令
    public static final String CANCLESEARCHCOM="CANCLESEARCHCOM";//取消匹配命令
    public static final String SEARCHCOM="SEARCHCOM";//匹配命令

//    public static final String WINCOM = "WINCOM";     // 获胜命令
//    public static final String SURRENDERCOM = "SURRENDERCOM";     // 认输命令
    public static final String ISHAVECOM="ISHAVECOM";//请示是否有对手
//    public static final String GETCOLORCOM="GETCOLORCOM";//请求颜色
}
public class MySever {
   private static MySever instance;
   public static MySever getInstance()
   {
       if(instance==null)
       {
           instance=new MySever();
       }
       return instance;
   }

   private static final int PORT=8080;
   private static ServerSocket serverSocket;
   private String ClientId;
   public Model model;
   private HashMap<String,String> SearchList=new HashMap<>();


   private MySever()
   {
       try
       {
           serverSocket=new ServerSocket(PORT);

           startThread();
       } catch (IOException e) {
           throw new RuntimeException(e);
       }
   }

   private void startThread()
   {
       new Thread()
       {
           public void run()
           {
               System.out.println("服务器启动监听线程");
               try{
                   while (true)
                   {
                       Socket socket=serverSocket.accept();//监听发来的请求
                       System.out.println(socket);
                       new Thread()
                       {
                           public void run()
                           {
                               try {
                                   BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                                   PrintWriter writer= new PrintWriter(socket.getOutputStream(), true);
                                   ObjectOutputStream out=new ObjectOutputStream(socket.getOutputStream());
                                   String line = in.readLine();
                                   System.out.println("收到客户端消息:" + line);
                                   System.out.println(SearchList.size());
                                   if(line.startsWith(CommandOption.REGISTERCOM))//注册请求
                                   {
                                       RegisterVerify(writer,line);
                                   }
                                   else if(line.startsWith(CommandOption.LOGINCOM)) //登录请求
                                   {
                                       LoginVerify(writer,line);
                                   }
                                   else if (line.startsWith(CommandOption.SEARCHCOM))//匹配请求
                                   {
                                       ClientSearch(writer,line,socket);
                                       model=new Model();
                                   }
//                                   else if (line.startsWith(CommandOption.GETCOLORCOM))
//                                   {
//                                       ClientGetColor(writer,line);
//                                   }
                                   else if(line.startsWith(CommandOption.ISHAVECOM))
                                   {
                                       if(SearchList.containsValue(String.valueOf(socket.getInetAddress()))&&SearchList.size()==2)
                                       {
                                           writer.println("HAVE");

                                       }
                                       else
                                       {
                                           writer.println("NONE");
                                       }
                                   }

                                   if(SearchList.containsValue(String.valueOf(socket.getInetAddress()))&&SearchList.size()==2)
                                   {

//                                       if (line.startsWith(CommandOption.CANCLESEARCHCOM))//取消匹配请求
//                                       {
//
//                                       }
                                       if (line.startsWith(CommandOption.CHECKCOM))//更新棋盘请求
                                       {
                                           try {
                                               ClientCheckUpdate(out);
                                           } catch (IOException e) {
                                               e.printStackTrace();
                                           }
                                       }
                                       else if (line.startsWith(CommandOption.PUTCOM)) //落子请求
                                       {
                                           try {
                                               ClientPutChess(out,line);
                                           } catch (IOException e) {
                                               e.printStackTrace();
                                           }
                                       }
//                                       else if (line.startsWith(CommandOption.WINCOM))//胜利请求
//                                       {
//                                           ClientWin(line);
//                                       }
//                                       else if (line.startsWith(CommandOption.SURRENDERCOM))//认输请求
//                                       {
//                                           ClientSurrender(line);
//                                       }
                                       else//悬空处理
                                       {

                                       }

                                   }
                               }catch (IOException e)
                               {
                                   e.printStackTrace();
                               }

                           }
                       }.start();
                   }
               } catch (IOException e) {
                   throw new RuntimeException(e);
               }
           }
       }.start();
   }


   private void RegisterVerify(PrintWriter writer,String line)
   {
       String[] info = line.split("/");
       String id = info[1];
       String password = info[2];
       String username=info[3];
       if(DataBase.getInstance().RegisterVerify(id, password,username)){
          writer.println("TRUE");
       }else{
           writer.println("FALSE");
       }

   }

   private void LoginVerify(PrintWriter writer,String line)
   {
       String[] info = line.split("/");
       String id = info[1];
       String password = info[2];
       if(DataBase.getInstance().LoginVerify(id, password)){
           writer.println("TRUE");
       }else{
           writer.println("FALSE");
       }
   }

   private void ClientSearch(PrintWriter writer,String line,Socket socket)
   {
       String[] info=line.split("/");
       ClientId=info[1];
       if(SearchList.size()<2) {
           SearchList.put(ClientId, String.valueOf(socket.getInetAddress()));
           if(SearchList.size()==1)
           {
               writer.println("Red");
           }
           else
           {
               writer.println("Black");
           }
       }
   }

   private void ClientCancelSearch(PrintWriter writer,String line,Socket socket)
   {
       String[] info=line.split("/");
       ClientId=info[1];
       SearchList.remove(ClientId, String.valueOf(socket.getInetAddress()));
   }

    private void ClientCheckUpdate(ObjectOutputStream out) throws IOException {
        out.writeObject(model);
    }
   private void ClientPutChess(ObjectOutputStream out, String line) throws IOException {
       String[] info=line.split("/");
       model.putChess(Integer.parseInt(info[1]),Integer.parseInt(info[2]),Integer.parseInt(info[3]),Integer.parseInt(info[4]));
//       model.paintChess();
//       out.writeObject(model);
   }

//   private void ClientGetColor(PrintWriter writer,String line)
//   {
//       String[] info=line.split("/");
//
//       if(SearchList.size()==1)
//       {
//           writer.println("Red");
//       }
//       else
//       {
//           writer.println("Black");
//       }
//   }



//   private void ClientWin(String line)
//   {
//       String[] info=line.split("/");
//       model.setWinnerId(info[1]);
//       System.out.println(model.getWinnerId()+"赢了");
//   }
//
//   private void ClientSurrender(String line)
//   {
//       String[] info=line.split("/");
//       model.setSurrenderId(info[1]);
//       System.out.println(model.getSurrenderId()+"认输");
//   }

   public static void main(String[] args)
   {
       MySever.getInstance();
   }

}
