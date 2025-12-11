package Controller;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;

public class Koneksi {

    public static Connection con;
    public static Statement stm;

   
    public void config() {
        try {
           
            String url = "jdbc:mysql://127.0.0.1/db_tugas3_259";
            String user = "root";
            String pass = "";
            Class.forName("com.mysql.cj.jdbc.Driver");

            //menggabungkan variabel2 tsb menjadi string connection
            con = DriverManager.getConnection(url, user, pass);
            //membuat SQL  Statement
            stm = (Statement)con.createStatement();
            System.out.println("Koneksi berhasil...");
            

        }catch (Exception e){
            System.out.println("Koneksi gagal..");
            System.out.println(e.getMessage());
        }
    }
}

