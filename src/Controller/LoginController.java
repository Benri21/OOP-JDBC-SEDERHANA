package Controller;

import Model.Akun;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class LoginController {
    public Statement stm;
    public ResultSet res;
    public String sql;
    
    public LoginController (){
        Koneksi db = new Koneksi ();
        db.config();
        this.stm = db.stm;

    }
    
    public boolean cekLogin(String un, String pw) {
        //dipetakan dengan model
        Akun ak = new Akun();
        ak.setUsername(un);
        ak.setPassword(pw);
        boolean status = false;

        //query ke database+cek
        try {
            this.sql = "SELECT * from tb_akun "
                    + "where username = '"+ak.getUsername() +"'"+ " and Password = '"+ak.getPassword()+"'";

            //menjalankan query
            //khusus select gynakan 'executeQuery'
            this.res = this.stm.executeQuery(sql);
            
            //pengecekan
            if(res.next()) status =true;
            else status = false;
        } catch (Exception e) {
            System.out.println("Query Gagal");
            System.out.println(e.getMessage());
        }
        return status;
    }
     public boolean signUp(String un, String pw, String hp) { 
        
        boolean status = false;
    
        
        try {
            if (cekUsernameAda(un)) {
                JOptionPane.showMessageDialog(null, "Username sudah terpakai! Ganti yang lain.");
                return false;
            }

            // --- [UPDATE] Query Insert menyertakan nama_lengkap ---
            // Pastikan kolom di database bernama 'nama_lengkap' (sesuai dump SQL kamu)
            sql = "INSERT INTO tb_akun (username, password, no_hp) VALUES ('"
                    + un + "', '"
                    + pw + "', '"
                    + hp + "')";
                
            stm.executeUpdate(sql);
            status = true;
            
        } catch (Exception e) {
            System.out.println("Sign Up Gagal: " + e.getMessage());
            e.printStackTrace();
        }
        
        return status;
    }
      private boolean cekUsernameAda(String username) {
        try {
            String cekSql = "SELECT * FROM tb_user WHERE username = '" + username + "'";
            ResultSet rsCek = stm.executeQuery(cekSql);
            return rsCek.next();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean signUp() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
     
}
