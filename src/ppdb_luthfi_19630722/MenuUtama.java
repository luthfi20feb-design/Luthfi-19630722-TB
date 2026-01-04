package ppdb_luthfi_19630722;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MenuUtama extends JFrame {

    JPanel contentPanel;  

    public MenuUtama() {
        setTitle("Dashboard Admin PPDB - Luthfi 19630722");
        setUndecorated(true);
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
      
        getRootPane().setBorder(BorderFactory.createLineBorder(new Color(44, 62, 80), 2));
        
        JPanel main = new JPanel(new BorderLayout());
        
       
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(44, 62, 80));
        sidebar.setPreferredSize(new Dimension(260, 750));
        sidebar.setBorder(new EmptyBorder(20, 15, 20, 15));
        
        JLabel logo = new JLabel("<html><center><h2 style='color:white'>ADMIN PPDB</h2><span style='color:#bdc3c7'>SMK Unggulan</span></center></html>");
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(logo);
        sidebar.add(Box.createRigidArea(new Dimension(0, 40)));
        
     
        sidebar.add(buatTombol("Dashboard Utama", e -> loadDashboard()));
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(buatTombol("Master Jurusan", e -> new FormJurusan().setVisible(true)));
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(buatTombol("Master Biodata Siswa", e -> new FormSiswa().setVisible(true)));
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(buatTombol("Transaksi Pendaftaran", e -> new FormPendaftaran().setVisible(true)));
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(buatTombol("Laporan & Cetak", e -> new FormLaporan().setVisible(true)));
        
        sidebar.add(Box.createVerticalGlue());
        JButton btnKeluar = new JButton("Keluar Aplikasi");
        btnKeluar.setBackground(new Color(231, 76, 60)); 
        btnKeluar.setForeground(Color.WHITE);
        btnKeluar.setMaximumSize(new Dimension(230, 45));
        btnKeluar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnKeluar.addActionListener(e -> System.exit(0));
        sidebar.add(btnKeluar);
        
        main.add(sidebar, BorderLayout.WEST);
        
        
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(236, 240, 241));
        main.add(contentPanel, BorderLayout.CENTER);
        
        add(main);
         
        loadDashboard();
    }
     
    private void loadDashboard() {
        contentPanel.removeAll();
         
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 20));
        header.setBackground(Color.WHITE);
        header.setPreferredSize(new Dimension(100, 80));
        JLabel title = new JLabel("Statistik Data PPDB");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(44, 62, 80));
        header.add(title);
        contentPanel.add(header, BorderLayout.NORTH);
         
        JPanel cardsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 30));
        cardsPanel.setBackground(new Color(236, 240, 241));
         
        int totSiswa = hitungData("SELECT COUNT(*) FROM tabel_siswa");
        int totDaftar = hitungData("SELECT COUNT(*) FROM tabel_pendaftaran");
        int totLulus = hitungData("SELECT COUNT(*) FROM tabel_pendaftaran WHERE status_seleksi='LULUS'");
        int totJur = hitungData("SELECT COUNT(*) FROM tabel_jurusan");
         
        cardsPanel.add(buatKartu("Total Data Siswa", totSiswa + " Orang", new Color(52, 152, 219))); // Biru
        cardsPanel.add(buatKartu("Siswa Mendaftar", totDaftar + " Transaksi", new Color(243, 156, 18))); // Orange
        cardsPanel.add(buatKartu("Siswa Lulus", totLulus + " Orang", new Color(46, 204, 113))); // Hijau
        cardsPanel.add(buatKartu("Jurusan Tersedia", totJur + " Prodi", new Color(155, 89, 182))); // Ungu
        
        contentPanel.add(cardsPanel, BorderLayout.CENTER);
         
        contentPanel.revalidate();
        contentPanel.repaint();
    }
     
    private JPanel buatKartu(String judul, String isi, Color warna) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(200, 120));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createMatteBorder(0, 0, 4, 0, warna)); // Garis bawah berwarna
        
        JLabel lJudul = new JLabel(judul);
        lJudul.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lJudul.setForeground(Color.GRAY);
        lJudul.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lIsi = new JLabel(isi);
        lIsi.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lIsi.setForeground(new Color(44, 62, 80));
        lIsi.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        card.add(Box.createVerticalGlue());
        card.add(lJudul);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(lIsi);
        card.add(Box.createVerticalGlue());
        
        return card;
    }
     
    private int hitungData(String sql) {
        try {
            ResultSet rs = Koneksi.getConnection().createStatement().executeQuery(sql);
            if(rs.next()) return rs.getInt(1);
        } catch(Exception e){}
        return 0;
    }
    
    private JButton buatTombol(String t, ActionListener a) {
        JButton b = new JButton(t);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setForeground(Color.WHITE);
        b.setBackground(new Color(52, 73, 94));
        b.setMaximumSize(new Dimension(230, 45));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setFocusPainted(false);
        b.addActionListener(a);
        
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { b.setBackground(new Color(52, 152, 219)); }
            public void mouseExited(MouseEvent e) { b.setBackground(new Color(52, 73, 94)); }
        });
        return b;
    }

    public static void main(String[] args) {
        try { FlatLightLaf.setup(); } catch (Exception e){}
        new MenuUtama().setVisible(true);
    }
}