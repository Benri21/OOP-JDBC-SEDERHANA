package Controller;


import Model.Transaksi;         
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JComboBox;
import javax.swing.table.DefaultTableModel;

public class TransaksiController {

    public Statement stm;
    public ResultSet res;
    public String sql;
    
    DefaultTableModel dtm =new DefaultTableModel();

    // KONSTRUKTOR
    public TransaksiController() {
        Koneksi db = new Koneksi();
        db.config();          // diasumsikan mengisi db.stm
        this.stm = db.stm;
    }
      public DefaultTableModel createTable(){
        this.dtm.addColumn("ID TRANSAKSI");
        this.dtm.addColumn("TANGGAL ORDER");
        this.dtm.addColumn("NAMA PELANGGAN");
        this.dtm.addColumn("NAMA MENU");
        this.dtm.addColumn("JUMLAH ORDER");
        this.dtm.addColumn("TOTAL");
        this.dtm.addColumn("NOMINAL BAYAR");
        this.dtm.addColumn("KEMBALIAN");
        
        return this.dtm;
    }

    public void isiComboMenu(JComboBox<String> cmbMenu) {
        try {
            sql = "SELECT nama_menu FROM tb_menu";
            res = stm.executeQuery(sql);

            cmbMenu.removeAllItems();
            while (res.next()) {
                String namaMenu = res.getString("nama_menu");
                cmbMenu.addItem(namaMenu);
            }
        } catch (SQLException e) {
            System.out.println("Error isiComboMenu : " + e.getMessage());
        }
    }

    
    public int getIdMenuByName(String namaMenu) {
        int id = 0;
        try {
            sql = "SELECT id_menu FROM tb_menu WHERE nama_menu = '" + namaMenu + "'";
            res = stm.executeQuery(sql);
            if (res.next()) {
                id = res.getInt("id_menu");
            }
        } catch (SQLException e) {
            System.out.println("Error getIdMenuByName : " + e.getMessage());
        }
        return id;
    }


    public int getHargaMenuByName(String namaMenu) {
        int harga = 0;
        try {
            sql = "SELECT harga FROM tb_menu WHERE nama_menu = '" + namaMenu + "'";
            res = stm.executeQuery(sql);
            if (res.next()) {
                harga = res.getInt("harga");
            }
        } catch (SQLException e) {
            System.out.println("Error getHargaMenuByName : " + e.getMessage());
        }
        return harga;
    }


    public void simpanTransaksi(Transaksi t) {
        try {
            // jika tb_transaksi punya kolom `kembalian`, gunakan query yang ini:
            sql = "INSERT INTO tb_transaksi " +
                  "(nama_pelanggan, tanggal_order, jumlah_order, " +
                  "id_menu, total, nominal_bayar, kembalian) " +
                  "VALUES ('" + t.getNamaPelanggan() + "', '" + t.getTanggalOrder() +
                  "', " + t.getJumlahOrder() + "," +
                  t.getIdMenu() + ", " + t.getTotal() + ", " + t.getNominalBayar() +
                  ", " + t.getKembalian() + ")";

            // kalau belum ada kolom kembalian, hapus bagian ", kembalian" dan ", " + t.getKembalian()
            stm.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println("Error simpanTransaksi : " + e.getMessage());
        }
    }

    // ============================================================
    // 5. TAMPILKAN SEMUA PESANAN DI TABEL
    //    dipakai untuk JTable lewat DefaultTableModel
    // ============================================================
   public void tampilkanPesanan() {
    try {
        this.dtm.getDataVector().removeAllElements();
        this.dtm.fireTableDataChanged();

        // GUNAKAN JOIN untuk mengambil nama_menu dari tb_menu berdasarkan id_menu
        this.sql = "SELECT t.id_transaksi, t.tanggal_order, t.nama_pelanggan, " +
                   "m.nama_menu, t.jumlah_order, t.total, t.nominal_bayar, t.kembalian " +
                   "FROM tb_transaksi t " +
                   "JOIN tb_menu m ON t.id_menu = m.id_menu";
         
        this.res = this.stm.executeQuery(sql);

        while (res.next()) {
            Object[] obj = new Object[8];
            obj[0] = res.getInt("id_transaksi");
            obj[1] = res.getString("tanggal_order");
            obj[2] = res.getString("nama_pelanggan"); // Perbaikan Index
            obj[3] = res.getString("nama_menu");      // Bisa diambil karena sudah di-JOIN
            obj[4] = res.getInt("jumlah_order");
            obj[5] = res.getInt("total");
            obj[6] = res.getInt("nominal_bayar");
            obj[7] = res.getInt("kembalian");
            this.dtm.addRow(obj);
        }
    } catch (Exception e) {
        System.out.println("Error tampilkanPesanan : " + e.getMessage());
    }
}
}
