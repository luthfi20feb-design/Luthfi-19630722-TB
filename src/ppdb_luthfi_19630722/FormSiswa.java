package ppdb_luthfi_19630722;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FormSiswa extends JFrame {
    JTextField txtID, txtNISN, txtNama, txtTempat, txtHP, txtAsal, txtWali;
    JTextArea txtAlamat;
    JDateChooser tglLahir;
    JComboBox<String> cbJK;
    JTable tabel;
    DefaultTableModel model;
    JButton btnSimpan, btnUbah, btnHapus, btnReset;

    public FormSiswa() {
        initComponents();
        autoID();
        loadData();
    }

    private void initComponents() {
        setTitle("Master Data Siswa (Detail Biodata)");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);
        
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBounds(0,0,1000,50); header.setBackground(new Color(39, 174, 96));
        JLabel lbl = new JLabel("INPUT BIODATA SISWA (MASTER)"); lbl.setFont(new Font("Segoe UI", Font.BOLD, 18)); lbl.setForeground(Color.WHITE);
        header.add(lbl); panel.add(header);

       
        buatLabel(panel, "ID Siswa", 30, 70);
        txtID = new JTextField(); txtID.setBounds(130, 70, 150, 30); txtID.setEditable(false); panel.add(txtID);
        
        buatLabel(panel, "NISN", 30, 110);
        txtNISN = new JTextField(); txtNISN.setBounds(130, 110, 200, 30); panel.add(txtNISN);
        
        buatLabel(panel, "Nama Lengkap", 30, 150);
        txtNama = new JTextField(); txtNama.setBounds(130, 150, 250, 30); panel.add(txtNama);
        
        buatLabel(panel, "Jenis Kelamin", 30, 190);
        cbJK = new JComboBox<>(new String[]{"Laki-laki", "Perempuan"}); cbJK.setBounds(130, 190, 150, 30); panel.add(cbJK);
        
        buatLabel(panel, "Tempat Lahir", 30, 230);
        txtTempat = new JTextField(); txtTempat.setBounds(130, 230, 150, 30); panel.add(txtTempat);
        
        buatLabel(panel, "Tgl Lahir", 30, 270);
        tglLahir = new JDateChooser(); tglLahir.setBounds(130, 270, 150, 30); tglLahir.setDateFormatString("yyyy-MM-dd"); panel.add(tglLahir);

       
        buatLabel(panel, "Alamat", 450, 70);
        txtAlamat = new JTextArea(); txtAlamat.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JScrollPane scrollAlamat = new JScrollPane(txtAlamat); scrollAlamat.setBounds(550, 70, 250, 60); panel.add(scrollAlamat);
        
        buatLabel(panel, "No HP", 450, 150);
        txtHP = new JTextField(); txtHP.setBounds(550, 150, 200, 30); panel.add(txtHP);
        
        buatLabel(panel, "Asal Sekolah", 450, 190);
        txtAsal = new JTextField(); txtAsal.setBounds(550, 190, 250, 30); panel.add(txtAsal);
        
        buatLabel(panel, "Nama Wali", 450, 230);
        txtWali = new JTextField(); txtWali.setBounds(550, 230, 250, 30); panel.add(txtWali);

      
        btnSimpan = new JButton("Simpan"); btnSimpan.setBounds(30, 330, 100, 30); btnSimpan.setBackground(new Color(46, 204, 113)); panel.add(btnSimpan);
        btnUbah = new JButton("Ubah"); btnUbah.setBounds(140, 330, 100, 30); btnUbah.setBackground(new Color(241, 196, 15)); panel.add(btnUbah);
        btnHapus = new JButton("Hapus"); btnHapus.setBounds(250, 330, 100, 30); btnHapus.setBackground(new Color(231, 76, 60)); panel.add(btnHapus);
        btnReset = new JButton("Reset"); btnReset.setBounds(360, 330, 100, 30); panel.add(btnReset);

      
        model = new DefaultTableModel(new String[]{"ID", "NISN", "Nama", "L/P", "HP", "Asal Sekolah"}, 0);
        tabel = new JTable(model);
        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBounds(30, 380, 920, 250);
        panel.add(scroll);

      
        btnSimpan.addActionListener(e -> aksiSimpan());
        btnUbah.addActionListener(e -> aksiUbah());
        btnHapus.addActionListener(e -> aksiHapus());
        btnReset.addActionListener(e -> kosongkan());
        
        tabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                pilihTabel();
            }
        });

        add(panel);
    }
    
    private void buatLabel(JPanel p, String t, int x, int y) { JLabel l = new JLabel(t); l.setBounds(x,y,100,30); p.add(l); }

    private void autoID() {
        try {
            ResultSet rs = Koneksi.getConnection().createStatement().executeQuery("SELECT id_siswa FROM tabel_siswa ORDER BY id_siswa DESC LIMIT 1");
            if(rs.next()) {
                String id = rs.getString(1).substring(4);
                int n = Integer.parseInt(id) + 1;
                txtID.setText("SIS-" + String.format("%03d", n));
            } else txtID.setText("SIS-001");
        } catch(Exception e){}
    }
    
    private void loadData() {
        model.setRowCount(0);
        try {
            ResultSet rs = Koneksi.getConnection().createStatement().executeQuery("SELECT * FROM tabel_siswa");
            while(rs.next()) model.addRow(new Object[]{rs.getString("id_siswa"), rs.getString("nisn"), rs.getString("nama_lengkap"), rs.getString("jenis_kelamin"), rs.getString("no_hp"), rs.getString("asal_sekolah")});
        } catch(Exception e){}
    }

    private void pilihTabel() {
        int row = tabel.getSelectedRow();
        String id = model.getValueAt(row, 0).toString();
        try {
            ResultSet rs = Koneksi.getConnection().createStatement().executeQuery("SELECT * FROM tabel_siswa WHERE id_siswa='"+id+"'");
            if(rs.next()) {
                txtID.setText(rs.getString("id_siswa"));
                txtNISN.setText(rs.getString("nisn"));
                txtNama.setText(rs.getString("nama_lengkap"));
                cbJK.setSelectedItem(rs.getString("jenis_kelamin"));
                txtTempat.setText(rs.getString("tempat_lahir"));
                tglLahir.setDate(rs.getDate("tgl_lahir"));
                txtAlamat.setText(rs.getString("alamat"));
                txtHP.setText(rs.getString("no_hp"));
                txtAsal.setText(rs.getString("asal_sekolah"));
                txtWali.setText(rs.getString("nama_wali"));
            }
        } catch(Exception e){}
    }

    private void aksiSimpan() {
        try {
            String sql = "INSERT INTO tabel_siswa VALUES (?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement p = Koneksi.getConnection().prepareStatement(sql);
            p.setString(1, txtID.getText());
            p.setString(2, txtNISN.getText());
            p.setString(3, txtNama.getText());
            p.setString(4, cbJK.getSelectedItem().toString());
            p.setString(5, txtTempat.getText());
            p.setString(6, new SimpleDateFormat("yyyy-MM-dd").format(tglLahir.getDate()));
            p.setString(7, txtAlamat.getText());
            p.setString(8, txtHP.getText());
            p.setString(9, txtAsal.getText());
            p.setString(10, txtWali.getText());
            p.execute();
            loadData(); kosongkan(); JOptionPane.showMessageDialog(null, "Biodata Tersimpan!");
        } catch(Exception e){ JOptionPane.showMessageDialog(null, e.getMessage()); }
    }
    
    private void aksiUbah() {
        try {
            String sql = "UPDATE tabel_siswa SET nisn=?, nama_lengkap=?, jenis_kelamin=?, tempat_lahir=?, tgl_lahir=?, alamat=?, no_hp=?, asal_sekolah=?, nama_wali=? WHERE id_siswa=?";
            PreparedStatement p = Koneksi.getConnection().prepareStatement(sql);
            p.setString(1, txtNISN.getText());
            p.setString(2, txtNama.getText());
            p.setString(3, cbJK.getSelectedItem().toString());
            p.setString(4, txtTempat.getText());
            p.setString(5, new SimpleDateFormat("yyyy-MM-dd").format(tglLahir.getDate()));
            p.setString(6, txtAlamat.getText());
            p.setString(7, txtHP.getText());
            p.setString(8, txtAsal.getText());
            p.setString(9, txtWali.getText());
            p.setString(10, txtID.getText());
            p.execute();
            loadData(); kosongkan(); JOptionPane.showMessageDialog(null, "Biodata Diubah!");
        } catch(Exception e){ JOptionPane.showMessageDialog(null, e.getMessage()); }
    }
    
    private void aksiHapus() {
        try {
            Koneksi.getConnection().createStatement().execute("DELETE FROM tabel_siswa WHERE id_siswa='"+txtID.getText()+"'");
            loadData(); kosongkan(); JOptionPane.showMessageDialog(null, "Biodata Dihapus!");
        } catch(Exception e){ JOptionPane.showMessageDialog(null, e.getMessage()); }
    }
    
    private void kosongkan() {
        txtNISN.setText(""); txtNama.setText(""); txtAlamat.setText(""); txtHP.setText(""); txtAsal.setText(""); txtWali.setText(""); autoID();
    }
}