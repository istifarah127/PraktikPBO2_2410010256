/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package praktikpbo2_2410010256;
import java.sql.SQLException;
import java.sql.Statement;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.Timestamp;

public class PraktikPBO2_2410010256 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws SQLException {
       
        String AmbilData="SELECT*FROM iklan";
        
        dbCRUD crud = new dbCRUD();
        
        //System.out.println(crud.duplicateKey("iklan","id",6));
        
//      Statement stmt = crud.getKoneksi().createStatement();
   
//      ResultSet hasil = stmt.executeQuery(AmbilData);
        
//        while (hasil.next()){
// int id = hasil.getInt("id");
//    String nama_produk = hasil.getString("nama_produk");
//    int durasi = hasil.getInt("durasi");
//    int frekuensi = hasil.getInt("frekuensi");
//    java.sql.Date tanggal_mulai = hasil.getDate("tanggal_mulai");
//    java.sql.Date tanggal_selesai = hasil.getDate("tanggal_selesai");
//    String file_audio = hasil.getString("file_audio");
//    String file_script = hasil.getString("file_script");
//    java.math.BigDecimal netto = hasil.getBigDecimal("netto");
//    java.math.BigDecimal ppn = hasil.getBigDecimal("ppn");
//    java.math.BigDecimal total_bayar = hasil.getBigDecimal("total_bayar");
//    String status_iklan = hasil.getString("status_iklan");
//    java.sql.Timestamp created_at = hasil.getTimestamp("created_at");
//    java.sql.Timestamp updated_at = hasil.getTimestamp("updated_at");

//    System.out.println(id + " " + nama_produk + " " + durasi + " " + frekuensi + " " + tanggal_mulai + " " + tanggal_selesai + " " + file_audio + " " + file_script + " " + netto + " " + ppn + " " + total_bayar + " " + status_iklan + " " + created_at + " " + updated_at);
}

//    hasil.close();
//    stmt.close();
    
//    crud.getKoneksi().close();
}
        // String sql ="INSERT INTO iklan (nama_produk,durasi,frekuensi,tanggal_mulai, tanggal_selesai, file_audio, file_script, netto, ppn, total_bayar,status_iklan, created_at, updated_at) VALUES ('Kopi Susu Nusantara', 30, 15, '2026-12-05', '2026-12-20', 'iklan_kopi_susun_30s.mp3', 'Selamat pagi! Nikmati kesegaran Kopi Susu Nusantara asli pilihan, pas temani harimu.', 5000000.00, 550000.00, 5550000.00, 'Aktif', '2026-12-05 09:54:00', '2026-12-05 09:54:00')";
    
        // int i= stmt.executeUpdate(sql);
        
        // System.out.println("Jumlah yang disimpan saat ini : " +i);
//}
