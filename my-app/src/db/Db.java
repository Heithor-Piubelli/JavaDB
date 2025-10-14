package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {
    private static final String url = "jdbc:mysql://localhost:3306/java";
    private static final String user = "root";
    private static final String password = "";

    private static Connection conn;

    public static Connection getConexao(){
        try{
            if(conn == null){
                conn = DriverManager.getConnection(utl, user, password);
                return conn;
            }else{
                return conn; 
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    }
}
