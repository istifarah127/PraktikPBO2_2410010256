/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikpbo2_2410010256;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Statement;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Timestamp;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;


public class dbCRUD {
    
    String jdcURL   = "jdbc:mysql://localhost/db_iklan_siaran_256";
    String username = "root";
    String password = "";
    
    public dbCRUD() {}
    
    public dbCRUD(String url, String user, String pass) {
    
         try(Connection koneksi = DriverManager.getConnection(url, user, pass)) {
	
	Driver mysqldriver = new com.mysql.jdbc.Driver();
	DriverManager.registerDriver(mysqldriver);
	
	
	System.out.println("Berhasil");
} catch (SQLException error) {
	System.err.println(error.toString());
}
}
    
public Connection getKoneksi() throws SQLException{
    try {
        Driver mysqldriver = new com.mysql.jdbc.Driver();
        DriverManager.registerDriver(mysqldriver);
        
    } catch (SQLException e){
        
        System.err.println(e.toString());
        
    }
     return DriverManager.getConnection(this.jdcURL, this.username, this.password);
}

public boolean duplicateKey(String table, String PrimaryKey, int value){
    boolean hasil=false;
    
    try{
       Statement sts = getKoneksi().createStatement();
       ResultSet rs = sts.executeQuery("SELECT*FROM"+table+"WHERE"+PrimaryKey+"='"+value+"'");
       
       hasil = rs.next();
       
       rs.close();
       sts.close();
       getKoneksi().close();
       
    }catch (Exception e){
        System.err.println(e.toString());
}
    return hasil;
}

public void simpaniklanStatement (int id, String np, int drs, int fk, Date tglMulai, Date tglSelesai, String fa, String fs, BigDecimal nt,BigDecimal ppn, BigDecimal tb, String si, Timestamp createdAt, Timestamp updatedAt){
    try {
        if(duplicateKey("iklan", "id",id)){
            JOptionPane.showMessageDialog(null,"Kode sudah terdaftar");
        } else{
            String SQL = "INSERT INTO iklan (id, nama_produk, durasi, frekuensi, tanggal_mulai, tanggal_selesai, file_audio, file_script, netto, ppn, total_bayar, status_iklan, created_at, updated_at) VALUES ('"+id+"','"+np+"','"+drs+"','"+fk+"','"+tglMulai+"','"+tglSelesai+"','"+fa+"','"+fs+"','"+nt+"','"+ppn+"','"+tb+"','"+si+"','"+createdAt+"','"+updatedAt+"')";
            Statement perintah = getKoneksi().createStatement();
            
            perintah.executeUpdate(SQL);
            perintah.close(); 
            getKoneksi().close();
            JOptionPane.showMessageDialog(null,"Data Berhasil Disimpan");
        }
        } catch (Exception e){
            System.err.println(e.toString());
    }
}

public void SimpaniklanPreparedstmt(int id, String np, int drs, int fk, Date tglMulai, Date tglSelesai, String fa, String fs, BigDecimal nt,BigDecimal ppn, BigDecimal tb, String si, Timestamp createdAt, Timestamp updatedAt){
    try {
        if (duplicateKey("iklan","id",id)){
            JOptionPane.showMessageDialog(null,"id Iklan sudah terdaftar");
        } else{
            String SQL = "INSERT INTO iklan (id, nama_produk, durasi, frekuensi, tanggal_mulai, tanggal_selesai, file_audio, file_script, netto, ppn, total_bayar, status_iklan, created_at, updated_at) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement simpan = getKoneksi().prepareStatement(SQL);
            
            simpan.setInt(1, id);
            simpan.setString(2, np);
            simpan.setInt(3, drs);
            simpan.setInt(4, fk);
            simpan.setDate(5, tglMulai);
            simpan.setDate(6, tglSelesai);
            simpan.setString(7, fa);
            simpan.setString(8, fs);
            simpan.setBigDecimal(9, nt);
            simpan.setBigDecimal(10, ppn);
            simpan.setBigDecimal(11, tb);
            simpan.setString(12, si);
            simpan.setTimestamp(13, createdAt);
            simpan.setTimestamp(14, updatedAt);

            simpan.executeUpdate();
            simpan.close();
            getKoneksi().close();
        }
    } catch (Exception e){
        System.out.println(e.toString());
    }
}
}