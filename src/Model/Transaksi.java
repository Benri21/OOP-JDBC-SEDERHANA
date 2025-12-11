package Model;

public class Transaksi {
    private int idTransaksi;     
    private String namaPelanggan;
    private String tanggalOrder;  
    private int jumlahOrder;   
    private int idMenu;          
    private int total;
    private int nominalBayar;
    private int kembalian;
    
     public Transaksi(String namaPelanggan, String tanggalOrder, int jumlahOrder,
                      int idMenu, int total, int nominalBayar, int kembalian) {
        this.namaPelanggan = namaPelanggan;
        this.tanggalOrder = tanggalOrder;
        this.jumlahOrder = jumlahOrder;
        this.idMenu = idMenu;
        this.total = total;
        this.nominalBayar = nominalBayar;
        this.kembalian = kembalian;
    }

    public Transaksi() {
       
    }

    public int getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(int idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public String getTanggalOrder() {
        return tanggalOrder;
    }

    public void setTanggalOrder(String tanggalOrder) {
        this.tanggalOrder = tanggalOrder;
    }

    public int getJumlahOrder() {
        return jumlahOrder;
    }

    public void setJumlahOrder(int jumlahOrder) {
        this.jumlahOrder = jumlahOrder;
    }

    public int getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(int idMenu) {
        this.idMenu = idMenu;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getNominalBayar() {
        return nominalBayar;
    }

    public void setNominalBayar(int nominalBayar) {
        this.nominalBayar = nominalBayar;
    }

    public int getKembalian() {
        return kembalian;
    }

    public void setKembalian(int kembalian) {
        this.kembalian = kembalian;
    }
     
     
    
}
