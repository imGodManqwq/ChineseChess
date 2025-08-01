package game.org.example;
import java.sql.*;

public class DataBase {
    private static DataBase instance;
    private static Connection connection;
    private static ResultSet resultSet;
    private static PreparedStatement statement;
    private static final String DriverName="com.mysql.cj.jdbc.Driver";
    private static final String LibName="jdbc:mysql://localhost:3306/ChessGame?useSSL=false&serverTimezone=UTC&characterEncoding=UTF-8";
    private static final String DName="root";
    private static final String DPassword="5689741320";

    public static DataBase getInstance() {
        if(instance==null)
        {
            instance=new DataBase();
        }
        return instance;
    }

    public boolean RegisterVerify(String id,String password,String username) {
        try {
            Class.forName(DriverName);
            connection=DriverManager.getConnection(LibName,DName,DPassword);
            statement=connection.prepareStatement("select *from user");
            resultSet=statement.executeQuery();
            while ((resultSet.next()))
            {
                String existUser=resultSet.getString("id");
                if(existUser.equals(id))
                {
                    return false;
                }
            }

            statement=connection.prepareStatement("insert into user (id,password,username)values (?,?,?)");
            statement.setString(1,id);
            statement.setString(2,password);
            statement.setString(3,username);
            statement.executeUpdate();
            System.out.println("新注册了id:"+id+"密码:"+password+"昵称:"+username);
            return true;

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();

        }
        return false;
    }

    public boolean LoginVerify(String id,String password)
    {
       try {
           Class.forName(DriverName);
           connection=DriverManager.getConnection(LibName,DName,DPassword);
           statement=connection.prepareStatement("select *from user");
           resultSet=statement.executeQuery();
           while (resultSet.next())
           {
               String existUser=resultSet.getString("id");
               String existPassword=resultSet.getString("password");
               if(existUser.equals(id)&&existPassword.equals(password))
               {
                   return true;
               }
           }

           return false;
       }catch (SQLException | ClassNotFoundException e) {
           e.printStackTrace();
       }
       return false;
    }

    public void ChangeStatusYes(String id)
    {
        try {
            Class.forName(DriverName);
            connection=DriverManager.getConnection(LibName,DName,DPassword);
            statement=connection.prepareStatement("update user set status=? where id=?");
            statement.setObject(1,true);
            statement.setString(2,id);
        }catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void ChangeStatusNo(String id)
    {
        try {
            Class.forName(DriverName);
            connection=DriverManager.getConnection(LibName,DName,DPassword);
            statement=connection.prepareStatement("update user set status=? where id=?");
            statement.setObject(1,false);
            statement.setString(2,id);
        }catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void PickStatus()
    {
        try{
            Class.forName(DriverName);
            connection=DriverManager.getConnection(LibName,DName,DPassword);
            statement=connection.prepareStatement("select id,username from user where status=true");
            resultSet=statement.executeQuery();
            String UserSearch=resultSet.getString("id");
            while (resultSet.next())
            {
                System.out.println(UserSearch);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }


}
