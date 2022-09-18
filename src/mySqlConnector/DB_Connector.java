package mySqlConnector;





import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;


public class DB_Connector {
   
 Connection conn =null;
    public static Connection connec(){
            try{
//            //Reading ip from file
//           	 File f=new File("ip.txt");
//        	FileReader fr=new FileReader(f);
//        	BufferedReader br=new BufferedReader(fr);
//        	String s = br.readLine();
            Class.forName("com.mysql.jdbc.Driver").newInstance();
             Connection conn=DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/pregalle", "root", "1234");
//Connection conn=DriverManager.getConnection("jdbc:mysql://ultra.lankahost.net:3306/slmangro_new", "", "root");

           // JOptionPane.showMessageDialog(null,"OK");
     return conn;
 

        }catch(Exception e){
        JOptionPane.showMessageDialog(null,e);

            return null  ;
        }
    }
    

}