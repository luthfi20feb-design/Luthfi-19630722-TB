package ppdb_luthfi_19630722;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FormPendaftaran extends JFrame {
    JTextField txtNoDaftar, txtNilaiMTK, txtNilaiIndo, txtNilaiIng, txtRata, txtStatus;
    JComboBox<String> cbSiswa, cbJurusan;
    JDateChooser tglDaftar;
    JTable tabel;
    DefaultTableModel model;
    JButton btnSimpan, btnHitung, btnHapus, btnCetak;

    public FormPendaftaran() {
        initComponents();
        autoNo();
        loadCombo();
        loadData();
    }

    private void initComponents() {
        setTitle("Transaksi Pendaftaran & Penilaian");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);
        
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBounds(0,0,1100,50); header.setBackground(new Color(41, 128, 185));
        JLabel lbl = new JLabel("PENDAFTARAN JURUSAN & INPUT NILAI"); lbl.setFont(new Font("Segoe UI", Font.BOLD, 18)); lbl.setForeground(Color.WHITE);
        header.add(lbl); panel.add(header);

       
        buatLabel(panel, "No Daftar", 30, 70);
        txtNoDaftar = new JTextField(); txtNoDaftar.setBounds(130, 70, 150, 30); txtNoDaftar.setEditable(false); panel.add(txtNoDaftar);
        
        buatLabel(panel, "Tanggal", 300, 70);
        tglDaftar = new JDateChooser(); tglDaftar.setBounds(370, 70, 150, 30); tglDaftar.setDate(new Date()); panel.add(tglDaftar);
        
        buatLabel(panel, "Pilih Siswa", 30, 110);
        cbSiswa = new JComboBox<>(); cbSiswa.setBounds(130, 110, 390, 30); panel.add(cbSiswa);
        
        buatLabel(panel, "Pilih Jurusan", 30, 150);
        cbJurusan = new JComboBox<>(); cbJurusan.setBounds(130, 150, 390, 30); panel.add(cbJurusan);

       
        JPanel pNilai = new JPanel(null);
        pNilai.setBounds(550, 60, 500, 180);
        pNilai.setBorder(BorderFactory.createTitledBorder("Input Nilai Seleksi"));
        pNilai.setBackground(new Color(236, 240, 241));
        
        buatLabel(pNilai, "Nilai MTK", 20, 30);
        txtNilaiMTK = new JTextField("0"); txtNilaiMTK.setBounds(120, 30, 80, 30); pNilai.add(txtNilaiMTK);
        
        buatLabel(pNilai, "Nilai B.Indo", 20, 70);
        txtNilaiIndo = new JTextField("0"); txtNilaiIndo.setBounds(120, 70, 80, 30); pNilai.add(txtNilaiIndo);
        
        buatLabel(pNilai, "Nilai B.Ing", 20, 110);
        txtNilaiIng = new JTextField("0"); txtNilaiIng.setBounds(120, 110, 80, 30); pNilai.add(txtNilaiIng);
        
        btnHitung = new JButton("Hitung"); btnHitung.setBounds(220, 30, 80, 110); pNilai.add(btnHitung);
        
        buatLabel(pNilai, "Rata-rata", 320, 30);
        txtRata = new JTextField("0"); txtRata.setBounds(400, 30, 80, 30); txtRata.setEditable(false); pNilai.add(txtRata);
        
        buatLabel(pNilai, "Status", 320, 70);
        txtStatus = new JTextField("-"); txtStatus.setBounds(400, 70, 80, 30); txtStatus.setEditable(false); pNilai.add(txtStatus);
        
        panel.add(pNilai);

      
        btnSimpan = new JButton("SIMPAN PENDAFTARAN"); btnSimpan.setBounds(30, 200, 200, 40); btnSimpan.setBackground(new Color(46, 204, 113)); panel.add(btnSimpan);
        btnHapus = new JButton("HAPUS"); btnHapus.setBounds(240, 200, 100, 40); btnHapus.setBackground(Color.RED); btnHapus.setForeground(Color.WHITE); panel.add(btnHapus);
        btnCetak = new JButton("CETAK BUKTI"); btnCetak.setBounds(350, 200, 150, 40); btnCetak.setBackground(Color.CYAN); panel.add(btnCetak);

      
        model = new DefaultTableModel(new String[]{"No Daftar", "Nama Siswa", "Jurusan", "MTK", "Indo", "Ing", "Rata2", "Status"}, 0);
        tabel = new JTable(model);
        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBounds(30, 260, 1020, 300);
        panel.add(scroll);

        
        btnHitung.addActionListener(e -> hitungNilai());
        btnSimpan.addActionListener(e -> aksiSimpan());
        btnHapus.addActionListener(e -> aksiHapus());
        btnCetak.addActionListener(e -> cetakBukti());
        
        tabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tabel.getSelectedRow();
                txtNoDaftar.setText(model.getValueAt(row, 0).toString());
                txtNilaiMTK.setText(model.getValueAt(row, 3).toString());
                txtNilaiIndo.setText(model.getValueAt(row, 4).toString());
                txtNilaiIng.setText(model.getValueAt(row, 5).toString());
                txtRata.setText(model.getValueAt(row, 6).toString());
                txtStatus.setText(model.getValueAt(row, 7).toString());
            }
        });

        add(panel);
    }
    
    private void buatLabel(JPanel p, String t, int x, int y) { JLabel l = new JLabel(t); l.setBounds(x,y,100,30); p.add(l); }
    
    private void autoNo() {
        try {
            ResultSet rs = Koneksi.getConnection().createStatement().executeQuery("SELECT no_daftar FROM tabel_pendaftaran ORDER BY no_daftar DESC LIMIT 1");
            if(rs.next()) {
                String id = rs.getString(1).substring(4);
                int n = Integer.parseInt(id) + 1;
                txtNoDaftar.setText("REG-" + String.format("%03d", n));
            } else txtNoDaftar.setText("REG-001");
        } catch(Exception e){}
    }
    
    private void loadCombo() {
        try {
            Statement s = Koneksi.getConnection().createStatement();
            ResultSet rs1 = s.executeQuery("SELECT id_siswa, nama_lengkap FROM tabel_siswa");
            while(rs1.next()) cbSiswa.addItem(rs1.getString(1) + " - " + rs1.getString(2));
            
            ResultSet rs2 = s.executeQuery("SELECT * FROM tabel_jurusan");
            while(rs2.next()) cbJurusan.addItem(rs2.getString(1) + " - " + rs2.getString(2));
        } catch(Exception e){}
    }
    
    private void loadData() {
        model.setRowCount(0);
        try {
            String sql = "SELECT p.no_daftar, s.nama_lengkap, j.nama_jurusan, p.nilai_mtk, p.nilai_indo, p.nilai_ing, p.nilai_rata, p.status_seleksi " +
                         "FROM tabel_pendaftaran p " +
                         "JOIN tabel_siswa s ON p.id_siswa = s.id_siswa " +
                         "JOIN tabel_jurusan j ON p.kode_jurusan = j.kode_jurusan";
            ResultSet rs = Koneksi.getConnection().createStatement().executeQuery(sql);
            while(rs.next()) model.addRow(new Object[]{rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8)});
        } catch(Exception e){}
    }

    private void hitungNilai() {
        try {
            double m = Double.parseDouble(txtNilaiMTK.getText());
            double i = Double.parseDouble(txtNilaiIndo.getText());
            double e = Double.parseDouble(txtNilaiIng.getText());
            double rata = (m+i+e)/3;
            txtRata.setText(String.format("%.2f", rata));
            if(rata >= 70) txtStatus.setText("LULUS"); else txtStatus.setText("GAGAL");
        } catch(Exception ex) { JOptionPane.showMessageDialog(null, "Input angka!"); }
    }

    private void aksiSimpan() {
        try {
            String sql = "INSERT INTO tabel_pendaftaran VALUES (?,?,?,?,?,?,?,?,?)";
            PreparedStatement p = Koneksi.getConnection().prepareStatement(sql);
            p.setString(1, txtNoDaftar.getText());
            p.setString(2, new SimpleDateFormat("yyyy-MM-dd").format(tglDaftar.getDate()));
            p.setString(3, cbSiswa.getSelectedItem().toString().split(" - ")[0]);
            p.setString(4, cbJurusan.getSelectedItem().toString().split(" - ")[0]);
            p.setDouble(5, Double.parseDouble(txtNilaiMTK.getText()));
            p.setDouble(6, Double.parseDouble(txtNilaiIndo.getText()));
            p.setDouble(7, Double.parseDouble(txtNilaiIng.getText()));
            p.setDouble(8, Double.parseDouble(txtRata.getText().replace(",", ".")));
            p.setString(9, txtStatus.getText());
            p.execute();
            loadData(); autoNo(); JOptionPane.showMessageDialog(null, "Pendaftaran & Nilai Tersimpan!");
        } catch(Exception e) { JOptionPane.showMessageDialog(null, "Gagal: "+e.getMessage()); }
    }

    private void aksiHapus() {
        try {
            Koneksi.getConnection().createStatement().execute("DELETE FROM tabel_pendaftaran WHERE no_daftar='"+txtNoDaftar.getText()+"'");
            loadData(); autoNo();
        } catch(Exception e){}
    }
    
    private void cetakBukti() {
        try {
            JTextArea s = new JTextArea();
            s.setText("BUKTI PENDAFTARAN & HASIL SELEKSI\n--------------------------------\n");
            s.append("No Daftar : " + txtNoDaftar.getText() + "\n");
            s.append("Siswa     : " + cbSiswa.getSelectedItem().toString() + "\n");
            s.append("Jurusan   : " + cbJurusan.getSelectedItem().toString() + "\n");
            s.append("Nilai Rata: " + txtRata.getText() + "\n");
            s.append("Status    : " + txtStatus.getText() + "\n");
            s.print();
        } catch(Exception e){}
    }
}