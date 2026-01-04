package ppdb_luthfi_19630722;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;
import java.text.MessageFormat;

public class FormLaporan extends JFrame {
    JTable tabelSiswa, tabelDaftar;
    DefaultTableModel modelSiswa, modelDaftar;

    public FormLaporan() {
        initComponents();
        loadDataSiswa();
        loadDataDaftar();
    }

    private void initComponents() {
        setTitle("Pusat Laporan & Cetak Data");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        // --- TAB 1: LAPORAN MASTER SISWA ---
        JPanel p1 = new JPanel(new BorderLayout());
        modelSiswa = new DefaultTableModel(new String[]{"ID Siswa", "NISN", "Nama Lengkap", "L/P", "Asal Sekolah", "No HP"}, 0);
        tabelSiswa = new JTable(modelSiswa);
        styleTable(tabelSiswa);
        p1.add(new JScrollPane(tabelSiswa), BorderLayout.CENTER);
        
        JButton btnCetak1 = new JButton("CETAK LAPORAN SISWA");
        btnCetak1.setBackground(new Color(52, 152, 219)); btnCetak1.setForeground(Color.WHITE);
        btnCetak1.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCetak1.setPreferredSize(new Dimension(900, 50));
        btnCetak1.addActionListener(e -> cetakTabel(tabelSiswa, "LAPORAN SISWA"));
        p1.add(btnCetak1, BorderLayout.SOUTH);
        
        tabs.addTab("  1. Laporan Data Siswa  ", p1);
        
        // --- TAB 2: LAPORAN TRANSAKSI PENDAFTARAN ---
        JPanel p2 = new JPanel(new BorderLayout());
        modelDaftar = new DefaultTableModel(new String[]{"No Daftar", "Tgl Daftar", "Nama Siswa", "Jurusan Pilihan", "Rata-rata", "Status"}, 0);
        tabelDaftar = new JTable(modelDaftar);
        styleTable(tabelDaftar);
        p2.add(new JScrollPane(tabelDaftar), BorderLayout.CENTER);
        
        JButton btnCetak2 = new JButton("CETAK LAPORAN PENDAFTARAN");
        btnCetak2.setBackground(new Color(46, 204, 113)); btnCetak2.setForeground(Color.WHITE);
        btnCetak2.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCetak2.setPreferredSize(new Dimension(900, 50));
        btnCetak2.addActionListener(e -> cetakTabel(tabelDaftar, "LAPORAN PENDAFTARAN"));
        p2.add(btnCetak2, BorderLayout.SOUTH);
        
        tabs.addTab("  2. Laporan Pendaftaran  ", p2);
        
        add(tabs);
    }
    
    private void styleTable(JTable t) {
        t.setRowHeight(25);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        t.getTableHeader().setBackground(new Color(236, 240, 241));
    }
    
    private void loadDataSiswa() {
        modelSiswa.setRowCount(0);
        try {
            ResultSet rs = Koneksi.getConnection().createStatement().executeQuery("SELECT id_siswa, nisn, nama_lengkap, jenis_kelamin, asal_sekolah, no_hp FROM tabel_siswa ORDER BY id_siswa ASC");
            while(rs.next()) modelSiswa.addRow(new Object[]{rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6)});
        } catch(Exception e){}
    }
    
    private void loadDataDaftar() {
        modelDaftar.setRowCount(0);
        try {
            String sql = "SELECT p.no_daftar, p.tgl_daftar, s.nama_lengkap, j.nama_jurusan, p.nilai_rata, p.status_seleksi " +
                         "FROM tabel_pendaftaran p " +
                         "JOIN tabel_siswa s ON p.id_siswa = s.id_siswa " +
                         "JOIN tabel_jurusan j ON p.kode_jurusan = j.kode_jurusan ORDER BY p.tgl_daftar DESC";
            ResultSet rs = Koneksi.getConnection().createStatement().executeQuery(sql);
            while(rs.next()) modelDaftar.addRow(new Object[]{rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6)});
        } catch(Exception e){}
    }

    private void cetakTabel(JTable t, String judul) {
        try {
            MessageFormat header = new MessageFormat(judul);
            MessageFormat footer = new MessageFormat("Halaman {0,number,integer}");
            t.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (Exception e) { JOptionPane.showMessageDialog(null, "Gagal Cetak: " + e.getMessage()); }
    }
}