package ppdb_luthfi_19630722;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class FormJurusan extends JFrame {
    JTextField txtKode, txtNama, txtKuota;
    JTable tabel;
    DefaultTableModel model;

    public FormJurusan() {
        initComponents();
        loadData();
    }

    private void initComponents() {
        setTitle("Master Data Jurusan");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);

       
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBounds(0,0,700,50); header.setBackground(new Color(52, 152, 219));
        JLabel lbl = new JLabel("KELOLA DATA JURUSAN"); lbl.setFont(new Font("Segoe UI", Font.BOLD, 18)); lbl.setForeground(Color.WHITE);
        header.add(lbl); panel.add(header);

        buatLabel(panel, "Kode Jurusan", 30, 70);
        txtKode = new JTextField(); txtKode.setBounds(150, 70, 150, 30); panel.add(txtKode);
        
        buatLabel(panel, "Nama Jurusan", 30, 110);
        txtNama = new JTextField(); txtNama.setBounds(150, 110, 250, 30); panel.add(txtNama);
        
        buatLabel(panel, "Kuota", 30, 150);
        txtKuota = new JTextField(); txtKuota.setBounds(150, 150, 100, 30); panel.add(txtKuota);

        JButton btnSimpan = new JButton("Simpan"); btnSimpan.setBounds(450, 70, 100, 30); btnSimpan.setBackground(new Color(46, 204, 113)); btnSimpan.setForeground(Color.WHITE); panel.add(btnSimpan);
        JButton btnUbah = new JButton("Ubah"); btnUbah.setBounds(450, 110, 100, 30); btnUbah.setBackground(new Color(241, 196, 15)); btnUbah.setForeground(Color.WHITE); panel.add(btnUbah);
        JButton btnHapus = new JButton("Hapus"); btnHapus.setBounds(450, 150, 100, 30); btnHapus.setBackground(new Color(231, 76, 60)); btnHapus.setForeground(Color.WHITE); panel.add(btnHapus);
        
        btnSimpan.addActionListener(e -> aksiSimpan());
        btnUbah.addActionListener(e -> aksiUbah());
        btnHapus.addActionListener(e -> aksiHapus());

        model = new DefaultTableModel(new String[]{"Kode", "Nama Jurusan", "Kuota"}, 0);
        tabel = new JTable(model);
        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBounds(30, 200, 620, 230);
        panel.add(scroll);
        
        tabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tabel.getSelectedRow();
                txtKode.setText(tabel.getValueAt(row, 0).toString());
                txtNama.setText(tabel.getValueAt(row, 1).toString());
                txtKuota.setText(tabel.getValueAt(row, 2).toString());
                txtKode.setEditable(false);
            }
        });

        add(panel);
    }

    private void buatLabel(JPanel p, String t, int x, int y) { JLabel l = new JLabel(t); l.setBounds(x,y,120,30); p.add(l); }

    private void loadData() {
        model.setRowCount(0);
        try {
            ResultSet rs = Koneksi.getConnection().createStatement().executeQuery("SELECT * FROM tabel_jurusan");
            while(rs.next()) model.addRow(new Object[]{rs.getString(1), rs.getString(2), rs.getString(3)});
            txtKode.setEditable(true); txtKode.setText("");
        } catch (Exception e) {}
    }

    private void aksiSimpan() {
        try {
            Koneksi.getConnection().createStatement().execute("INSERT INTO tabel_jurusan VALUES ('"+txtKode.getText()+"','"+txtNama.getText()+"','"+txtKuota.getText()+"')");
            loadData(); JOptionPane.showMessageDialog(null, "Data Disimpan!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }
    
    private void aksiUbah() {
        try {
            Koneksi.getConnection().createStatement().execute("UPDATE tabel_jurusan SET nama_jurusan='"+txtNama.getText()+"', kuota='"+txtKuota.getText()+"' WHERE kode_jurusan='"+txtKode.getText()+"'");
            loadData(); JOptionPane.showMessageDialog(null, "Data Diubah!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }
    
    private void aksiHapus() {
        try {
            Koneksi.getConnection().createStatement().execute("DELETE FROM tabel_jurusan WHERE kode_jurusan='"+txtKode.getText()+"'");
            loadData(); JOptionPane.showMessageDialog(null, "Data Dihapus!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }
}