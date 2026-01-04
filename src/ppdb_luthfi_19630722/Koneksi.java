package ppdb_luthfi_19630722;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class Koneksi {
    private static Connection mysqlkonek;
    public static Connection getConnection() {
        if(mysqlkonek == null) {
            try {
                String DB = "jdbc:mysql://localhost:3306/db_ppdb_sekolah"; 
                String user = "root"; 
                String pass = "";
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                mysqlkonek = (Connection) DriverManager.getConnection(DB, user, pass);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Gagal Koneksi: " + e.getMessage());
            }
        }
        return mysqlkonek;
    }
}