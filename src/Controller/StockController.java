package Controller;

import Model.Menu;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class StockController {
    public Statement stm;
    public ResultSet res;
    public String sql;
    
    
    DefaultTableModel dtm = new DefaultTableModel();
    
   
    public StockController(){
        Koneksi db = new Koneksi();
        db.config();
        this.stm = db.stm;
        
       
        createTable(); 
    }

    public DefaultTableModel createTable(){
        
        this.dtm.setColumnCount(0); 
        
        this.dtm.addColumn("ID");
        this.dtm.addColumn("NAMA MENU");
        this.dtm.addColumn("PRICE");
        return this.dtm;
    }
    
    public void tampilkanMenu (){
        try {
            
            this.dtm.setRowCount(0); 
            
            // Query
            this.sql = "SELECT * FROM tb_menu";
             
            // Jalankan
            this.res = this.stm.executeQuery(sql);
             
            while(res.next()){
                 Object[] obj = new Object[3];
                 obj[0] = res.getString("id_menu");
                 obj[1] = res.getString("nama_menu");
                 obj[2] = res.getString("harga");
                 this.dtm.addRow(obj);
            } 
            
        } catch (Exception e) { 
            System.out.println("Gagal Query " + e);
        }
    }
    public boolean tambahMenu (String a, int b){
        //hubungkan dengan model
        Menu Mu = new Menu ();
        //set nilai ke model
        Mu.setNama(a);
        Mu.setPrice(b);
        try {
            //query
            this.sql = "INSERT INTO tb_menu (nama_menu,harga) VALUES ('"+Mu.getNama()+"',"+Mu.getPrice()+")";
            
            //menjalankan query ke tabel virtual
            // untuk insert, update, delate gunakan. executeUpdate(sql)
            this.stm.executeUpdate(sql);
            return true;
        }catch (Exception e){
            return false;
        }     
    }
    public boolean ubahMenu (int a, String b,int c){
        //hubungkan dengan model
        Menu Mu = new Menu ();
        //set ke model
        Mu.setId(a);
        Mu.setNama(b);
        Mu.setPrice(c);
        
        try {
            //query
            // Tambahkan tanda + dan buka kutip baru sebelum WHERE
            this.sql = "UPDATE tb_menu SET nama_menu = '" + Mu.getNama() + "', harga = " + Mu.getPrice() + " WHERE id_menu = " + Mu.getId();
            this.stm.executeUpdate(sql);
            return true;
            
        } catch (Exception e) {
            return false;
        }
    }
    
    // Method delate
    public boolean hapusData(int a){
        Menu Mu = new Menu ();
        //set ke model
        Mu.setId(a);
        
        try {
            this.sql = "DELETE FROM tb_menu WHERE id_menu = "+Mu.getId()+"";
            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}