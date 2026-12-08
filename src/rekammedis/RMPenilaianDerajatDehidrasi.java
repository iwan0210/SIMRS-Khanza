/*
 * Kontribusi dari Muannas, RS Pelamonia Makasar
 */


package rekammedis;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariDokter;


/**
 *
 * @author perpustakaan
 */
public final class RMPenilaianDerajatDehidrasi extends javax.swing.JDialog {
    private Timer timerJam;
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;    
    private DlgCariDokter dokter;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private volatile boolean ceksukses = false;
    private String finger="";
    private String TANGGALMUNDUR="yes";
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMPenilaianDerajatDehidrasi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);

        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.R.M.","Nama Pasien","Tgl.Lahir","JK","Tanggal","Penilaian 1","N.P. 1",
            "Penilaian 2","N.P. 2","Penilaian 3","N.P. 3","Penilaian 4","N.P. 4","Penilaian 5","N.P. 5",
            "Penilaian 6","N.P. 6","Penilaian 7","N.P. 7","Penilaian 8","N.P. 8","Penilaian 9","N.P. 9",
            "Penilaian 10","N.P. 10","Penilaian 11","N.P. 11","Penilaian 12","N.P. 12","Total","Hasil Penilaian","Kode Dokter","Nama Dokter"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 34; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(65);
            }else if(i==2){
                column.setPreferredWidth(160);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(25);
            }else if(i==5){
                column.setPreferredWidth(115);
            }else if(i==6){
                column.setPreferredWidth(180);
            }else if(i==7){
                column.setPreferredWidth(40);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else if(i==9){
                column.setPreferredWidth(40);
            }else if(i==10){
                column.setPreferredWidth(80);
            }else if(i==11){
                column.setPreferredWidth(40);
            }else if(i==12){
                column.setPreferredWidth(80);
            }else if(i==13){
                column.setPreferredWidth(40);
            }else if(i==14){
                column.setPreferredWidth(80);
            }else if(i==15){
                column.setPreferredWidth(40);
            }else if(i==16){
                column.setPreferredWidth(90);
            }else if(i==17){
                column.setPreferredWidth(40);
            }else if(i==18){
                column.setPreferredWidth(80);
            }else if(i==19){
                column.setPreferredWidth(40);
            }else if(i==20){
                column.setPreferredWidth(80);
            }else if(i==21){
                column.setPreferredWidth(40);
            }else if(i==22){
                column.setPreferredWidth(80);
            }else if(i==23){
                column.setPreferredWidth(40);
            }else if(i==24){
                column.setPreferredWidth(80);
            }else if(i==25){
                column.setPreferredWidth(40);
            }else if(i==26){
                column.setPreferredWidth(80);
            }else if(i==27){
                column.setPreferredWidth(40);
            }else if(i==28){
                column.setPreferredWidth(80);
            }else if(i==29){
                column.setPreferredWidth(40);
            }else if(i==30){
                column.setPreferredWidth(50);
            }else if(i==31){
                column.setPreferredWidth(200);
            }else if(i==32){
                column.setPreferredWidth(90);
            }else if(i==33){
                column.setPreferredWidth(200);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        KdDokter.setDocument(new batasInput((byte)20).getKata(KdDokter));
        HasilPenilaian.setDocument(new batasInput((int)200).getKata(HasilPenilaian));
        TCari.setDocument(new batasInput((int)124).getKata(TCari));
        
        ChkInput.setSelected(false);
        isForm();
        jam();
        
        try {
            TANGGALMUNDUR=koneksiDB.TANGGALMUNDUR();
        } catch (Exception e) {
            TANGGALMUNDUR="yes";
        }
    }


    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new widget.PopupMenu();
        MnPenilaianDehidrasi = new widget.MenuItem();
        JK = new widget.TextBox();
        TanggalRegistrasi = new widget.TextBox();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnPrint = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        jLabel4 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        Tanggal = new widget.Tanggal();
        TNoRM = new widget.TextBox();
        jLabel16 = new widget.Label();
        Jam = new widget.ComboBox();
        Menit = new widget.ComboBox();
        Detik = new widget.ComboBox();
        ChkKejadian = new widget.CekBox();
        jLabel18 = new widget.Label();
        KdDokter = new widget.TextBox();
        NmDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        jLabel57 = new widget.Label();
        Skala1 = new widget.ComboBox();
        jLabel217 = new widget.Label();
        Nilai1 = new widget.TextBox();
        Skala2 = new widget.ComboBox();
        jLabel220 = new widget.Label();
        Nilai2 = new widget.TextBox();
        Skala3 = new widget.ComboBox();
        jLabel223 = new widget.Label();
        Nilai3 = new widget.TextBox();
        Skala4 = new widget.ComboBox();
        jLabel226 = new widget.Label();
        Nilai4 = new widget.TextBox();
        jLabel229 = new widget.Label();
        Skala5 = new widget.ComboBox();
        Nilai5 = new widget.TextBox();
        jLabel232 = new widget.Label();
        Skala6 = new widget.ComboBox();
        Nilai6 = new widget.TextBox();
        jLabel235 = new widget.Label();
        NilaiTotal = new widget.TextBox();
        jLabel30 = new widget.Label();
        scrollPane1 = new widget.ScrollPane();
        HasilPenilaian = new widget.TextArea();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel218 = new widget.Label();
        jLabel221 = new widget.Label();
        jLabel224 = new widget.Label();
        jLabel227 = new widget.Label();
        jLabel230 = new widget.Label();
        jLabel233 = new widget.Label();
        Skala7 = new widget.ComboBox();
        Skala8 = new widget.ComboBox();
        Skala9 = new widget.ComboBox();
        Skala10 = new widget.ComboBox();
        Skala11 = new widget.ComboBox();
        Skala12 = new widget.ComboBox();
        Nilai7 = new widget.TextBox();
        Nilai8 = new widget.TextBox();
        Nilai9 = new widget.TextBox();
        Nilai10 = new widget.TextBox();
        Nilai11 = new widget.TextBox();
        Nilai12 = new widget.TextBox();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnPenilaianDehidrasi.setBackground(new java.awt.Color(255, 255, 254));
        MnPenilaianDehidrasi.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnPenilaianDehidrasi.setForeground(new java.awt.Color(50, 50, 50));
        MnPenilaianDehidrasi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnPenilaianDehidrasi.setText("Formulir Pengkajian Dehidrasi");
        MnPenilaianDehidrasi.setName("MnPenilaianDehidrasi"); // NOI18N
        MnPenilaianDehidrasi.setPreferredSize(new java.awt.Dimension(290, 26));
        MnPenilaianDehidrasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnPenilaianDehidrasiActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnPenilaianDehidrasi);

        JK.setHighlighter(null);
        JK.setName("JK"); // NOI18N

        TanggalRegistrasi.setHighlighter(null);
        TanggalRegistrasi.setName("TanggalRegistrasi"); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Pengkajian Derajat Dehidrasi Berdasarkan WHO ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObatKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 100));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        BtnSimpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnSimpan);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal"); // NOI18N
        BtnBatal.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalActionPerformed(evt);
            }
        });
        BtnBatal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnBatal);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
        BtnHapus.setName("BtnHapus"); // NOI18N
        BtnHapus.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        BtnHapus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapusKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnHapus);

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Ganti");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit"); // NOI18N
        BtnEdit.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        BtnEdit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEditKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnEdit);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('T');
        BtnPrint.setText("Cetak");
        BtnPrint.setToolTipText("Alt+T");
        BtnPrint.setName("BtnPrint"); // NOI18N
        BtnPrint.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrintActionPerformed(evt);
            }
        });
        BtnPrint.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPrintKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnPrint);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass8.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass8.add(LCount);

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar.setMnemonic('K');
        BtnKeluar.setText("Keluar");
        BtnKeluar.setToolTipText("Alt+K");
        BtnKeluar.setName("BtnKeluar"); // NOI18N
        BtnKeluar.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        BtnKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKeluarKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnKeluar);

        jPanel3.add(panelGlass8, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tanggal :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "06-02-2026" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "06-02-2026" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(310, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('3');
        BtnCari.setToolTipText("Alt+3");
        BtnCari.setName("BtnCari"); // NOI18N
        BtnCari.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariActionPerformed(evt);
            }
        });
        BtnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariKeyPressed(evt);
            }
        });
        panelGlass9.add(BtnCari);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllActionPerformed(evt);
            }
        });
        BtnAll.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllKeyPressed(evt);
            }
        });
        panelGlass9.add(BtnAll);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 460));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('I');
        ChkInput.setText(".: Input Data");
        ChkInput.setToolTipText("Alt+I");
        ChkInput.setBorderPainted(true);
        ChkInput.setBorderPaintedFlat(true);
        ChkInput.setFocusable(false);
        ChkInput.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInput.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInput.setName("ChkInput"); // NOI18N
        ChkInput.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInput.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputActionPerformed(evt);
            }
        });
        PanelInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput.setBackground(new java.awt.Color(250, 255, 245));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 442));
        FormInput.setLayout(null);

        jLabel4.setText("No.Rawat :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 10, 70, 23);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(74, 10, 136, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        TPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasienKeyPressed(evt);
            }
        });
        FormInput.add(TPasien);
        TPasien.setBounds(326, 10, 295, 23);

        Tanggal.setForeground(new java.awt.Color(50, 70, 50));
        Tanggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "06-02-2026" }));
        Tanggal.setDisplayFormat("dd-MM-yyyy");
        Tanggal.setName("Tanggal"); // NOI18N
        Tanggal.setOpaque(false);
        Tanggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TanggalKeyPressed(evt);
            }
        });
        FormInput.add(Tanggal);
        Tanggal.setBounds(74, 40, 90, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        TNoRM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRMKeyPressed(evt);
            }
        });
        FormInput.add(TNoRM);
        TNoRM.setBounds(212, 10, 112, 23);

        jLabel16.setText("Tanggal :");
        jLabel16.setName("jLabel16"); // NOI18N
        jLabel16.setVerifyInputWhenFocusTarget(false);
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 40, 70, 23);

        Jam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        Jam.setName("Jam"); // NOI18N
        Jam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamKeyPressed(evt);
            }
        });
        FormInput.add(Jam);
        Jam.setBounds(168, 40, 62, 23);

        Menit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Menit.setName("Menit"); // NOI18N
        Menit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MenitKeyPressed(evt);
            }
        });
        FormInput.add(Menit);
        Menit.setBounds(233, 40, 62, 23);

        Detik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        Detik.setName("Detik"); // NOI18N
        Detik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DetikKeyPressed(evt);
            }
        });
        FormInput.add(Detik);
        Detik.setBounds(298, 40, 62, 23);

        ChkKejadian.setBorder(null);
        ChkKejadian.setSelected(true);
        ChkKejadian.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkKejadian.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkKejadian.setName("ChkKejadian"); // NOI18N
        FormInput.add(ChkKejadian);
        ChkKejadian.setBounds(363, 40, 23, 23);

        jLabel18.setText("Dokter :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(390, 40, 70, 23);

        KdDokter.setEditable(false);
        KdDokter.setHighlighter(null);
        KdDokter.setName("KdDokter"); // NOI18N
        FormInput.add(KdDokter);
        KdDokter.setBounds(464, 40, 104, 23);

        NmDokter.setEditable(false);
        NmDokter.setName("NmDokter"); // NOI18N
        FormInput.add(NmDokter);
        NmDokter.setBounds(570, 40, 187, 23);

        BtnDokter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter.setMnemonic('2');
        BtnDokter.setToolTipText("ALt+2");
        BtnDokter.setName("BtnDokter"); // NOI18N
        BtnDokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokterActionPerformed(evt);
            }
        });
        BtnDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDokterKeyPressed(evt);
            }
        });
        FormInput.add(BtnDokter);
        BtnDokter.setBounds(761, 40, 28, 23);

        jLabel8.setText("Tgl.Lahir :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(625, 10, 60, 23);

        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir"); // NOI18N
        FormInput.add(TglLahir);
        TglLahir.setBounds(689, 10, 100, 23);

        jLabel57.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel57.setText("Item Pengkajian :");
        jLabel57.setName("jLabel57"); // NOI18N
        FormInput.add(jLabel57);
        jLabel57.setBounds(11, 70, 130, 23);

        Skala1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Baik, sadar penuh", "Normal, lemas, atau gelisah, iritabel", "Apatis, letargi, tidak sadar" }));
        Skala1.setName("Skala1"); // NOI18N
        Skala1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala1ItemStateChanged(evt);
            }
        });
        Skala1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala1KeyPressed(evt);
            }
        });
        FormInput.add(Skala1);
        Skala1.setBounds(170, 90, 260, 23);

        jLabel217.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel217.setText("1. Status Mental");
        jLabel217.setName("jLabel217"); // NOI18N
        FormInput.add(jLabel217);
        jLabel217.setBounds(44, 90, 110, 23);

        Nilai1.setEditable(false);
        Nilai1.setFocusTraversalPolicyProvider(true);
        Nilai1.setName("Nilai1"); // NOI18N
        FormInput.add(Nilai1);
        Nilai1.setBounds(440, 90, 40, 23);

        Skala2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Minum normal, mungkin menolak minum", "Sangat haus, sangat ingin minum", "Tidak dapat minum" }));
        Skala2.setName("Skala2"); // NOI18N
        Skala2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala2ItemStateChanged(evt);
            }
        });
        Skala2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala2KeyPressed(evt);
            }
        });
        FormInput.add(Skala2);
        Skala2.setBounds(170, 120, 260, 23);

        jLabel220.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel220.setText("2. Rasa Haus");
        jLabel220.setName("jLabel220"); // NOI18N
        FormInput.add(jLabel220);
        jLabel220.setBounds(44, 120, 110, 23);

        Nilai2.setEditable(false);
        Nilai2.setFocusTraversalPolicyProvider(true);
        Nilai2.setName("Nilai2"); // NOI18N
        FormInput.add(Nilai2);
        Nilai2.setBounds(440, 120, 40, 23);

        Skala3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal (< 120 x/menit)", "Meningkat (120 - 140 x/menit)", "Takikardi (> 140 x/menit); Pada kasus berat Bradikardi" }));
        Skala3.setName("Skala3"); // NOI18N
        Skala3.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala3ItemStateChanged(evt);
            }
        });
        Skala3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Skala3ActionPerformed(evt);
            }
        });
        Skala3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala3KeyPressed(evt);
            }
        });
        FormInput.add(Skala3);
        Skala3.setBounds(170, 150, 260, 23);

        jLabel223.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel223.setText("3. Nadi");
        jLabel223.setName("jLabel223"); // NOI18N
        FormInput.add(jLabel223);
        jLabel223.setBounds(44, 150, 110, 23);

        Nilai3.setEditable(false);
        Nilai3.setFocusTraversalPolicyProvider(true);
        Nilai3.setName("Nilai3"); // NOI18N
        FormInput.add(Nilai3);
        Nilai3.setBounds(440, 150, 40, 23);

        Skala4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Menurun", "Lemah" }));
        Skala4.setName("Skala4"); // NOI18N
        Skala4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala4ItemStateChanged(evt);
            }
        });
        Skala4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala4KeyPressed(evt);
            }
        });
        FormInput.add(Skala4);
        Skala4.setBounds(170, 180, 260, 23);

        jLabel226.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel226.setText("4. Kualitas denyut nadi");
        jLabel226.setName("jLabel226"); // NOI18N
        FormInput.add(jLabel226);
        jLabel226.setBounds(44, 180, 120, 23);

        Nilai4.setEditable(false);
        Nilai4.setFocusTraversalPolicyProvider(true);
        Nilai4.setName("Nilai4"); // NOI18N
        FormInput.add(Nilai4);
        Nilai4.setBounds(440, 180, 40, 23);

        jLabel229.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel229.setText("5. Pernapasan");
        jLabel229.setName("jLabel229"); // NOI18N
        FormInput.add(jLabel229);
        jLabel229.setBounds(44, 210, 70, 23);

        Skala5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal (< 30 x/menit)", "Normal cepat (3-40 x/menit)", "Dalam (> 40 x/menit)" }));
        Skala5.setName("Skala5"); // NOI18N
        Skala5.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala5ItemStateChanged(evt);
            }
        });
        Skala5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala5KeyPressed(evt);
            }
        });
        FormInput.add(Skala5);
        Skala5.setBounds(170, 210, 260, 23);

        Nilai5.setEditable(false);
        Nilai5.setFocusTraversalPolicyProvider(true);
        Nilai5.setName("Nilai5"); // NOI18N
        FormInput.add(Nilai5);
        Nilai5.setBounds(440, 210, 40, 23);

        jLabel232.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel232.setText("6. Mata");
        jLabel232.setName("jLabel232"); // NOI18N
        FormInput.add(jLabel232);
        jLabel232.setBounds(44, 240, 70, 23);

        Skala6.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Sedikit cekung", "Sangat cekung" }));
        Skala6.setName("Skala6"); // NOI18N
        Skala6.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala6ItemStateChanged(evt);
            }
        });
        Skala6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Skala6ActionPerformed(evt);
            }
        });
        Skala6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala6KeyPressed(evt);
            }
        });
        FormInput.add(Skala6);
        Skala6.setBounds(170, 240, 260, 23);

        Nilai6.setEditable(false);
        Nilai6.setFocusTraversalPolicyProvider(true);
        Nilai6.setName("Nilai6"); // NOI18N
        FormInput.add(Nilai6);
        Nilai6.setBounds(440, 240, 40, 23);

        jLabel235.setText("Total Nilai :");
        jLabel235.setName("jLabel235"); // NOI18N
        FormInput.add(jLabel235);
        jLabel235.setBounds(450, 300, 70, 23);

        NilaiTotal.setEditable(false);
        NilaiTotal.setFocusTraversalPolicyProvider(true);
        NilaiTotal.setName("NilaiTotal"); // NOI18N
        FormInput.add(NilaiTotal);
        NilaiTotal.setBounds(530, 300, 40, 23);

        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel30.setText("Hasil Pengkajian :");
        jLabel30.setName("jLabel30"); // NOI18N
        FormInput.add(jLabel30);
        jLabel30.setBounds(10, 350, 80, 23);

        scrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane1.setName("scrollPane1"); // NOI18N

        HasilPenilaian.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        HasilPenilaian.setColumns(20);
        HasilPenilaian.setRows(5);
        HasilPenilaian.setName("HasilPenilaian"); // NOI18N
        HasilPenilaian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                HasilPenilaianKeyPressed(evt);
            }
        });
        scrollPane1.setViewportView(HasilPenilaian);

        FormInput.add(scrollPane1);
        scrollPane1.setBounds(40, 370, 745, 43);

        jSeparator2.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator2.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator2.setName("jSeparator2"); // NOI18N
        FormInput.add(jSeparator2);
        jSeparator2.setBounds(0, 70, 810, 1);

        jSeparator3.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator3.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator3.setName("jSeparator3"); // NOI18N
        FormInput.add(jSeparator3);
        jSeparator3.setBounds(0, 350, 810, 1);

        jLabel218.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel218.setText("7. Air Mata");
        jLabel218.setName("jLabel218"); // NOI18N
        FormInput.add(jLabel218);
        jLabel218.setBounds(510, 90, 110, 23);

        jLabel221.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel221.setText("8. Mulut dan lidah");
        jLabel221.setName("jLabel221"); // NOI18N
        FormInput.add(jLabel221);
        jLabel221.setBounds(510, 120, 110, 23);

        jLabel224.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel224.setText("9. Turgor kulit");
        jLabel224.setName("jLabel224"); // NOI18N
        FormInput.add(jLabel224);
        jLabel224.setBounds(510, 150, 110, 23);

        jLabel227.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel227.setText("10. Isian kapiler");
        jLabel227.setName("jLabel227"); // NOI18N
        FormInput.add(jLabel227);
        jLabel227.setBounds(510, 180, 100, 23);

        jLabel230.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel230.setText("11. Ekstremitas");
        jLabel230.setName("jLabel230"); // NOI18N
        FormInput.add(jLabel230);
        jLabel230.setBounds(510, 210, 100, 23);

        jLabel233.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel233.setText("12. Output urin");
        jLabel233.setName("jLabel233"); // NOI18N
        FormInput.add(jLabel233);
        jLabel233.setBounds(510, 240, 100, 23);

        Skala7.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ada", "Menurun", "Tidak ada" }));
        Skala7.setName("Skala7"); // NOI18N
        Skala7.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala7ItemStateChanged(evt);
            }
        });
        Skala7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala7KeyPressed(evt);
            }
        });
        FormInput.add(Skala7);
        Skala7.setBounds(630, 90, 260, 23);

        Skala8.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Basah", "Kering", "Pecah-pecah" }));
        Skala8.setName("Skala8"); // NOI18N
        Skala8.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala8ItemStateChanged(evt);
            }
        });
        Skala8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Skala8ActionPerformed(evt);
            }
        });
        Skala8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala8KeyPressed(evt);
            }
        });
        FormInput.add(Skala8);
        Skala8.setBounds(630, 120, 260, 23);

        Skala9.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Kurang (< 2 detik)", "Jelek (> 2 detik)" }));
        Skala9.setName("Skala9"); // NOI18N
        Skala9.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala9ItemStateChanged(evt);
            }
        });
        Skala9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Skala9ActionPerformed(evt);
            }
        });
        Skala9.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala9KeyPressed(evt);
            }
        });
        FormInput.add(Skala9);
        Skala9.setBounds(630, 150, 260, 23);

        Skala10.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal", "Memanjang", "Memanjang, minimal" }));
        Skala10.setName("Skala10"); // NOI18N
        Skala10.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala10ItemStateChanged(evt);
            }
        });
        Skala10.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala10KeyPressed(evt);
            }
        });
        FormInput.add(Skala10);
        Skala10.setBounds(630, 180, 260, 23);

        Skala11.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Hangat", "Dingin", "Sangat dingin" }));
        Skala11.setName("Skala11"); // NOI18N
        Skala11.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala11ItemStateChanged(evt);
            }
        });
        Skala11.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala11KeyPressed(evt);
            }
        });
        FormInput.add(Skala11);
        Skala11.setBounds(630, 210, 260, 23);

        Skala12.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Normal sampai menurun", "Menurun", "Minimal" }));
        Skala12.setName("Skala12"); // NOI18N
        Skala12.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Skala12ItemStateChanged(evt);
            }
        });
        Skala12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Skala12ActionPerformed(evt);
            }
        });
        Skala12.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Skala12KeyPressed(evt);
            }
        });
        FormInput.add(Skala12);
        Skala12.setBounds(630, 240, 260, 23);

        Nilai7.setEditable(false);
        Nilai7.setFocusTraversalPolicyProvider(true);
        Nilai7.setName("Nilai7"); // NOI18N
        FormInput.add(Nilai7);
        Nilai7.setBounds(900, 90, 40, 23);

        Nilai8.setEditable(false);
        Nilai8.setFocusTraversalPolicyProvider(true);
        Nilai8.setName("Nilai8"); // NOI18N
        FormInput.add(Nilai8);
        Nilai8.setBounds(900, 120, 40, 23);

        Nilai9.setEditable(false);
        Nilai9.setFocusTraversalPolicyProvider(true);
        Nilai9.setName("Nilai9"); // NOI18N
        FormInput.add(Nilai9);
        Nilai9.setBounds(900, 150, 40, 23);

        Nilai10.setEditable(false);
        Nilai10.setFocusTraversalPolicyProvider(true);
        Nilai10.setName("Nilai10"); // NOI18N
        FormInput.add(Nilai10);
        Nilai10.setBounds(900, 180, 40, 23);

        Nilai11.setEditable(false);
        Nilai11.setFocusTraversalPolicyProvider(true);
        Nilai11.setName("Nilai11"); // NOI18N
        FormInput.add(Nilai11);
        Nilai11.setBounds(900, 210, 40, 23);

        Nilai12.setEditable(false);
        Nilai12.setFocusTraversalPolicyProvider(true);
        Nilai12.setName("Nilai12"); // NOI18N
        FormInput.add(Nilai12);
        Nilai12.setBounds(900, 240, 40, 23);

        scrollInput.setViewportView(FormInput);

        PanelInput.add(scrollInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{            
            Valid.pindah(evt,TCari,Tanggal);
        }
}//GEN-LAST:event_TNoRwKeyPressed

    private void TPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasienKeyPressed
        Valid.pindah(evt,TCari,BtnSimpan);
}//GEN-LAST:event_TPasienKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        }else if(KdDokter.getText().trim().equals("")||NmDokter.getText().trim().equals("")){
            Valid.textKosong(KdDokter,"Dokter");
        }else{
            if(akses.getkode().equals("Admin Utama")){
                simpan();
            }else{
                if(TanggalRegistrasi.getText().equals("")){
                    TanggalRegistrasi.setText(Sequel.cariIsi("select concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg) from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText()));
                }
                if(Sequel.cekTanggalRegistrasi(TanggalRegistrasi.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem())==true){
                    simpan();
                }
            }
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,HasilPenilaian,BtnBatal);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
        ChkInput.setSelected(true);
        ChkKejadian.setSelected(true);
        isForm(); 
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals("Admin Utama")){
                hapus();
            }else{
                if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString())){
                    if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString(),Sequel.ambiltanggalsekarang())==true){
                        hapus();
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh dokter yang bersangkutan..!!");
                }
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }   
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRw.getText().trim().equals("")||TPasien.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"pasien");
        }else if(KdDokter.getText().trim().equals("")||NmDokter.getText().trim().equals("")){
            Valid.textKosong(KdDokter,"Dokter");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString())){
                        if(Sequel.cekTanggal48jam(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString(),Sequel.ambiltanggalsekarang())==true){
                            if(TanggalRegistrasi.getText().equals("")){
                                TanggalRegistrasi.setText(Sequel.cariIsi("select concat(reg_periksa.tgl_registrasi,' ',reg_periksa.jam_reg) from reg_periksa where reg_periksa.no_rawat=?",TNoRw.getText()));
                            }
                            if(Sequel.cekTanggalRegistrasi(TanggalRegistrasi.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem())==true){
                                ganti();
                            }
                        }
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh dokter yang bersangkutan..!!");
                    }
                }
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
            }
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnPrint);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKeluarActionPerformed(null);
        }else{Valid.pindah(evt,BtnEdit,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        if(tabMode.getRowCount()==0){
            JOptionPane.showMessageDialog(null,"Maaf, data sudah habis. Tidak ada data yang bisa anda print...!!!!");
            BtnBatal.requestFocus();
        }else if(tabMode.getRowCount()!=0){
            Map<String, Object> param = new HashMap<>(); 
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            if(TCari.getText().trim().equals("")){
                Valid.MyReportqry("rptPenilaianDehidrasi.jasper","report","::[ Data Pengkajian Dehidrasi ]::",
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,penilaian_dehidrasi.tanggal,"+
                    "penilaian_dehidrasi.penilaian1,penilaian_dehidrasi.penilaian_nilai1,"+
                    "penilaian_dehidrasi.penilaian2,penilaian_dehidrasi.penilaian_nilai2,"+
                    "penilaian_dehidrasi.penilaian3,penilaian_dehidrasi.penilaian_nilai3,"+
                    "penilaian_dehidrasi.penilaian4,penilaian_dehidrasi.penilaian_nilai4,"+
                    "penilaian_dehidrasi.penilaian5,penilaian_dehidrasi.penilaian_nilai5,"+
                    "penilaian_dehidrasi.penilaian6,penilaian_dehidrasi.penilaian_nilai6,"+
                    "penilaian_dehidrasi.penilaian_totalnilai,penilaian_dehidrasi.hasil_penilaian,"+
                    "penilaian_dehidrasi.kd_dokter,dokter.nm_dokter "+
                    "from penilaian_dehidrasi inner join reg_periksa on penilaian_dehidrasi.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join dokter on penilaian_dehidrasi.kd_dokter=dokter.kd_dokter where "+
                    "penilaian_dehidrasi.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59' "+
                    "order by penilaian_dehidrasi.tanggal",param);
            }else{
                Valid.MyReportqry("rptPenilaianDehidrasi.jasper","report","::[ Data Pengkajian Dehidrasi ]::",
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,penilaian_dehidrasi.tanggal,"+
                    "penilaian_dehidrasi.penilaian1,penilaian_dehidrasi.penilaian_nilai1,"+
                    "penilaian_dehidrasi.penilaian2,penilaian_dehidrasi.penilaian_nilai2,"+
                    "penilaian_dehidrasi.penilaian3,penilaian_dehidrasi.penilaian_nilai3,"+
                    "penilaian_dehidrasi.penilaian4,penilaian_dehidrasi.penilaian_nilai4,"+
                    "penilaian_dehidrasi.penilaian5,penilaian_dehidrasi.penilaian_nilai5,"+
                    "penilaian_dehidrasi.penilaian6,penilaian_dehidrasi.penilaian_nilai6,"+
                    "penilaian_dehidrasi.penilaian_totalnilai,penilaian_dehidrasi.hasil_penilaian,"+
                    "penilaian_dehidrasi.kd_dokter,dokter.nm_dokter "+
                    "from penilaian_dehidrasi inner join reg_periksa on penilaian_dehidrasi.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join dokter on penilaian_dehidrasi.kd_dokter=dokter.kd_dokter where "+
                    "penilaian_dehidrasi.tanggal between '"+Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00' and '"+Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59' and "+
                    "(reg_periksa.no_rawat like '%"+TCari.getText().trim()+"%' or pasien.no_rkm_medis like '%"+TCari.getText().trim()+"%' or pasien.nm_pasien like '%"+TCari.getText().trim()+"%' "+
                    "or penilaian_dehidrasi.kd_dokter like '%"+TCari.getText().trim()+"%' or dokter.nm_dokter like '%"+TCari.getText().trim()+"%') "+
                    "order by penilaian_dehidrasi.tanggal ",param);
            }  
        }
        this.setCursor(Cursor.getDefaultCursor());
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnEdit, BtnKeluar);
        }
}//GEN-LAST:event_BtnPrintKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
}//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        runBackground(() ->tampil());
}//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        runBackground(() ->tampil());
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            TCari.setText("");
            runBackground(() ->tampil());
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void TanggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TanggalKeyPressed
        Valid.pindah(evt,TCari,Jam);
}//GEN-LAST:event_TanggalKeyPressed

    private void TNoRMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRMKeyPressed
        // Valid.pindah(evt, TNm, BtnSimpan);
}//GEN-LAST:event_TNoRMKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbObatKeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void JamKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamKeyPressed
        Valid.pindah(evt,Tanggal,Menit);
    }//GEN-LAST:event_JamKeyPressed

    private void MenitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MenitKeyPressed
        Valid.pindah(evt,Jam,Detik);
    }//GEN-LAST:event_MenitKeyPressed

    private void DetikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DetikKeyPressed
        Valid.pindah(evt,Menit,BtnDokter);
    }//GEN-LAST:event_DetikKeyPressed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        if (dokter == null || !dokter.isDisplayable()) {
            dokter=new DlgCariDokter(null,false);
            dokter.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            dokter.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    if(dokter.getTable().getSelectedRow()!= -1){        
                         KdDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                         NmDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                    }  
                    BtnDokter.requestFocus();
                    dokter=null;
                }
            });
            dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            dokter.setLocationRelativeTo(internalFrame1);
        }   
        if (dokter == null) return;
        dokter.isCek();
        if (dokter.isVisible()) {
            dokter.toFront();
            return;
        }
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
        Valid.pindah(evt,Detik,Skala1);
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void MnPenilaianDehidrasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnPenilaianDehidrasiActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),33).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),32).toString():finger)+"\n"+Tanggal.getSelectedItem());
            Valid.MyReportqry("rptFormulirPenilaianDehidrasi.jasper","report","::[ Formulir Penilaian Dehidrasi ]::",
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,penilaian_dehidrasi.tanggal,"+
                    "penilaian_dehidrasi.penilaian1,penilaian_dehidrasi.penilaian_nilai1,"+
                    "penilaian_dehidrasi.penilaian2,penilaian_dehidrasi.penilaian_nilai2,"+
                    "penilaian_dehidrasi.penilaian3,penilaian_dehidrasi.penilaian_nilai3,"+
                    "penilaian_dehidrasi.penilaian4,penilaian_dehidrasi.penilaian_nilai4,"+
                    "penilaian_dehidrasi.penilaian5,penilaian_dehidrasi.penilaian_nilai5,"+
                    "penilaian_dehidrasi.penilaian6,penilaian_dehidrasi.penilaian_nilai6,"+
                    "penilaian_dehidrasi.penilaian7,penilaian_dehidrasi.penilaian_nilai7,"+
                    "penilaian_dehidrasi.penilaian8,penilaian_dehidrasi.penilaian_nilai8,"+
                    "penilaian_dehidrasi.penilaian9,penilaian_dehidrasi.penilaian_nilai9,"+
                    "penilaian_dehidrasi.penilaian10,penilaian_dehidrasi.penilaian_nilai10,"+
                    "penilaian_dehidrasi.penilaian11,penilaian_dehidrasi.penilaian_nilai11,"+
                    "penilaian_dehidrasi.penilaian12,penilaian_dehidrasi.penilaian_nilai12,"+
                    "penilaian_dehidrasi.penilaian_totalnilai,penilaian_dehidrasi.hasil_penilaian,"+
                    "penilaian_dehidrasi.kd_dokter,dokter.nm_dokter "+
                    "from penilaian_dehidrasi inner join reg_periksa on penilaian_dehidrasi.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join dokter on penilaian_dehidrasi.kd_dokter=dokter.kd_dokter where reg_periksa.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param);
        }
    }//GEN-LAST:event_MnPenilaianDehidrasiActionPerformed

    private void Skala1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala1ItemStateChanged
        if(Skala1.getSelectedIndex()==0){
            Nilai1.setText("1");
        }else if(Skala1.getSelectedIndex()==1){
            Nilai1.setText("2");
        }else{
            Nilai1.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala1ItemStateChanged

    private void Skala1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala1KeyPressed
        Valid.pindah(evt,BtnDokter,Skala2);
    }//GEN-LAST:event_Skala1KeyPressed

    private void Skala2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala2ItemStateChanged
        if(Skala2.getSelectedIndex()==0){
            Nilai2.setText("1");
        }else if(Skala2.getSelectedIndex()==1){
            Nilai2.setText("2");
        }else{
            Nilai2.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala2ItemStateChanged

    private void Skala2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala2KeyPressed
        Valid.pindah(evt,Skala1,Skala3);
    }//GEN-LAST:event_Skala2KeyPressed

    private void Skala3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala3ItemStateChanged
        if(Skala3.getSelectedIndex()==0){
            Nilai3.setText("1");
        }else if(Skala3.getSelectedIndex()==1){
            Nilai3.setText("2");
        }else{
            Nilai3.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala3ItemStateChanged

    private void Skala3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala3KeyPressed
        Valid.pindah(evt,Skala2,Skala4);
    }//GEN-LAST:event_Skala3KeyPressed

    private void Skala4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala4ItemStateChanged
        if(Skala4.getSelectedIndex()==0){
            Nilai4.setText("1");
        }else if(Skala4.getSelectedIndex()==1){
            Nilai4.setText("2");
        }else{
            Nilai4.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala4ItemStateChanged

    private void Skala4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala4KeyPressed
        Valid.pindah(evt,Skala3,Skala5);
    }//GEN-LAST:event_Skala4KeyPressed

    private void Skala5ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala5ItemStateChanged
        if(Skala5.getSelectedIndex()==0){
            Nilai5.setText("1");
        }else if(Skala5.getSelectedIndex()==1){
            Nilai5.setText("2");
        }else{
            Nilai5.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala5ItemStateChanged

    private void Skala5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala5KeyPressed
        Valid.pindah(evt,Skala4,Skala6);
    }//GEN-LAST:event_Skala5KeyPressed

    private void Skala6ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala6ItemStateChanged
        if(Skala6.getSelectedIndex()==0){
            Nilai6.setText("1");
        }else if(Skala6.getSelectedIndex()==1){
            Nilai6.setText("2");
        }else{
            Nilai6.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala6ItemStateChanged

    private void Skala6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala6KeyPressed
        Valid.pindah(evt,Skala5,Skala7);
    }//GEN-LAST:event_Skala6KeyPressed

    private void HasilPenilaianKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_HasilPenilaianKeyPressed
        Valid.pindah2(evt,NilaiTotal,BtnSimpan);
    }//GEN-LAST:event_HasilPenilaianKeyPressed

    private void Skala3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Skala3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Skala3ActionPerformed

    private void Skala6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Skala6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Skala6ActionPerformed

    private void Skala7ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala7ItemStateChanged
        if(Skala7.getSelectedIndex()==0){
            Nilai7.setText("1");
        }else if(Skala7.getSelectedIndex()==1){
            Nilai7.setText("2");
        }else{
            Nilai7.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala7ItemStateChanged

    private void Skala7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala7KeyPressed
        Valid.pindah(evt,Skala6,Skala8);
    }//GEN-LAST:event_Skala7KeyPressed

    private void Skala8ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala8ItemStateChanged
        if(Skala8.getSelectedIndex()==0){
            Nilai8.setText("1");
        }else if(Skala8.getSelectedIndex()==1){
            Nilai8.setText("2");
        }else{
            Nilai8.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala8ItemStateChanged

    private void Skala8KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala8KeyPressed
        Valid.pindah(evt,Skala7,Skala9);
    }//GEN-LAST:event_Skala8KeyPressed

    private void Skala9ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala9ItemStateChanged
        if(Skala9.getSelectedIndex()==0){
            Nilai9.setText("1");
        }else if(Skala9.getSelectedIndex()==1){
            Nilai9.setText("2");
        }else{
            Nilai9.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala9ItemStateChanged

    private void Skala9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Skala9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Skala9ActionPerformed

    private void Skala9KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala9KeyPressed
        Valid.pindah(evt,Skala8,Skala10);
    }//GEN-LAST:event_Skala9KeyPressed

    private void Skala10ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala10ItemStateChanged
        if(Skala10.getSelectedIndex()==0){
            Nilai10.setText("1");
        }else if(Skala10.getSelectedIndex()==1){
            Nilai10.setText("2");
        }else{
            Nilai10.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala10ItemStateChanged

    private void Skala10KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala10KeyPressed
        Valid.pindah(evt,Skala9,Skala11);
    }//GEN-LAST:event_Skala10KeyPressed

    private void Skala11ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala11ItemStateChanged
        if(Skala11.getSelectedIndex()==0){
            Nilai11.setText("1");
        }else if(Skala11.getSelectedIndex()==1){
            Nilai11.setText("2");
        }else{
            Nilai11.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala11ItemStateChanged

    private void Skala11KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala11KeyPressed
        Valid.pindah(evt,Skala10,Skala12);
    }//GEN-LAST:event_Skala11KeyPressed

    private void Skala12ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Skala12ItemStateChanged
        if(Skala12.getSelectedIndex()==0){
            Nilai12.setText("1");
        }else if(Skala12.getSelectedIndex()==1){
            Nilai12.setText("2");
        }else{
            Nilai12.setText("3");
        }
        isTotalDerajat();
    }//GEN-LAST:event_Skala12ItemStateChanged

    private void Skala12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Skala12ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Skala12ActionPerformed

    private void Skala12KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Skala12KeyPressed
        Valid.pindah(evt,Skala11,HasilPenilaian);
    }//GEN-LAST:event_Skala12KeyPressed

    private void Skala8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Skala8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Skala8ActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        runBackground(() ->tampil());
                    }
                }
            });
        }
    }//GEN-LAST:event_formWindowOpened

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMPenilaianDerajatDehidrasi dialog = new RMPenilaianDerajatDehidrasi(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnDokter;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private widget.CekBox ChkInput;
    private widget.CekBox ChkKejadian;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.ComboBox Detik;
    private widget.PanelBiasa FormInput;
    private widget.TextArea HasilPenilaian;
    private widget.TextBox JK;
    private widget.ComboBox Jam;
    private widget.TextBox KdDokter;
    private widget.Label LCount;
    private widget.ComboBox Menit;
    private widget.MenuItem MnPenilaianDehidrasi;
    private widget.TextBox Nilai1;
    private widget.TextBox Nilai10;
    private widget.TextBox Nilai11;
    private widget.TextBox Nilai12;
    private widget.TextBox Nilai2;
    private widget.TextBox Nilai3;
    private widget.TextBox Nilai4;
    private widget.TextBox Nilai5;
    private widget.TextBox Nilai6;
    private widget.TextBox Nilai7;
    private widget.TextBox Nilai8;
    private widget.TextBox Nilai9;
    private widget.TextBox NilaiTotal;
    private widget.TextBox NmDokter;
    private javax.swing.JPanel PanelInput;
    private widget.ScrollPane Scroll;
    private widget.ComboBox Skala1;
    private widget.ComboBox Skala10;
    private widget.ComboBox Skala11;
    private widget.ComboBox Skala12;
    private widget.ComboBox Skala2;
    private widget.ComboBox Skala3;
    private widget.ComboBox Skala4;
    private widget.ComboBox Skala5;
    private widget.ComboBox Skala6;
    private widget.ComboBox Skala7;
    private widget.ComboBox Skala8;
    private widget.ComboBox Skala9;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Tanggal Tanggal;
    private widget.TextBox TanggalRegistrasi;
    private widget.TextBox TglLahir;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel16;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel217;
    private widget.Label jLabel218;
    private widget.Label jLabel220;
    private widget.Label jLabel221;
    private widget.Label jLabel223;
    private widget.Label jLabel224;
    private widget.Label jLabel226;
    private widget.Label jLabel227;
    private widget.Label jLabel229;
    private widget.Label jLabel230;
    private widget.Label jLabel232;
    private widget.Label jLabel233;
    private widget.Label jLabel235;
    private widget.Label jLabel30;
    private widget.Label jLabel4;
    private widget.Label jLabel57;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private javax.swing.JPanel jPanel3;
    private widget.PopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane1;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables
    
    private void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,penilaian_dehidrasi.tanggal,"+
                    "penilaian_dehidrasi.penilaian1,penilaian_dehidrasi.penilaian_nilai1,"+
                    "penilaian_dehidrasi.penilaian2,penilaian_dehidrasi.penilaian_nilai2,"+
                    "penilaian_dehidrasi.penilaian3,penilaian_dehidrasi.penilaian_nilai3,"+
                    "penilaian_dehidrasi.penilaian4,penilaian_dehidrasi.penilaian_nilai4,"+
                    "penilaian_dehidrasi.penilaian5,penilaian_dehidrasi.penilaian_nilai5,"+
                    "penilaian_dehidrasi.penilaian6,penilaian_dehidrasi.penilaian_nilai6,"+
                    "penilaian_dehidrasi.penilaian7,penilaian_dehidrasi.penilaian_nilai7,"+
                    "penilaian_dehidrasi.penilaian8,penilaian_dehidrasi.penilaian_nilai8,"+
                    "penilaian_dehidrasi.penilaian9,penilaian_dehidrasi.penilaian_nilai9,"+
                    "penilaian_dehidrasi.penilaian10,penilaian_dehidrasi.penilaian_nilai10,"+
                    "penilaian_dehidrasi.penilaian11,penilaian_dehidrasi.penilaian_nilai11,"+
                    "penilaian_dehidrasi.penilaian12,penilaian_dehidrasi.penilaian_nilai12,"+
                    "penilaian_dehidrasi.penilaian_totalnilai,penilaian_dehidrasi.hasil_penilaian,"+
                    "penilaian_dehidrasi.kd_dokter,dokter.nm_dokter "+
                    "from penilaian_dehidrasi inner join reg_periksa on penilaian_dehidrasi.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join dokter on penilaian_dehidrasi.kd_dokter=dokter.kd_dokter where "+
                    "penilaian_dehidrasi.tanggal between ? and ? order by penilaian_dehidrasi.tanggal");
            }else{
                ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,penilaian_dehidrasi.tanggal,"+
                    "penilaian_dehidrasi.penilaian1,penilaian_dehidrasi.penilaian_nilai1,"+
                    "penilaian_dehidrasi.penilaian2,penilaian_dehidrasi.penilaian_nilai2,"+
                    "penilaian_dehidrasi.penilaian3,penilaian_dehidrasi.penilaian_nilai3,"+
                    "penilaian_dehidrasi.penilaian4,penilaian_dehidrasi.penilaian_nilai4,"+
                    "penilaian_dehidrasi.penilaian5,penilaian_dehidrasi.penilaian_nilai5,"+
                    "penilaian_dehidrasi.penilaian6,penilaian_dehidrasi.penilaian_nilai6,"+
                    "penilaian_dehidrasi.penilaian7,penilaian_dehidrasi.penilaian_nilai7,"+
                    "penilaian_dehidrasi.penilaian8,penilaian_dehidrasi.penilaian_nilai8,"+
                    "penilaian_dehidrasi.penilaian9,penilaian_dehidrasi.penilaian_nilai9,"+
                    "penilaian_dehidrasi.penilaian10,penilaian_dehidrasi.penilaian_nilai10,"+
                    "penilaian_dehidrasi.penilaian11,penilaian_dehidrasi.penilaian_nilai11,"+
                    "penilaian_dehidrasi.penilaian12,penilaian_dehidrasi.penilaian_nilai12,"+
                    "penilaian_dehidrasi.penilaian_totalnilai,penilaian_dehidrasi.hasil_penilaian,"+
                    "penilaian_dehidrasi.kd_dokter,dokter.nm_dokter "+
                    "from penilaian_dehidrasi inner join reg_periksa on penilaian_dehidrasi.no_rawat=reg_periksa.no_rawat "+
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join dokter on penilaian_dehidrasi.kd_dokter=dokter.kd_dokter where "+
                    "penilaian_dehidrasi.tanggal between ? and ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or penilaian_dehidrasi.kd_dokter like ? or dokter.nm_dokter like ?) "+
                    "order by penilaian_dehidrasi.tanggal ");
            }
                
            try {
                if(TCari.getText().trim().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+"")+" 00:00:00");
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+"")+" 23:59:59");
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                }
                    
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new Object[]{
                        rs.getString("no_rawat"),rs.getString("no_rkm_medis"),rs.getString("nm_pasien"),rs.getDate("tgl_lahir"),rs.getString("jk"),rs.getString("tanggal"),
                        rs.getString("penilaian1"),rs.getString("penilaian_nilai1"),rs.getString("penilaian2"),rs.getString("penilaian_nilai2"),
                        rs.getString("penilaian3"),rs.getString("penilaian_nilai3"),rs.getString("penilaian4"),rs.getString("penilaian_nilai4"),
                        rs.getString("penilaian5"),rs.getString("penilaian_nilai5"),rs.getString("penilaian6"),rs.getString("penilaian_nilai6"),
                        rs.getString("penilaian7"),rs.getString("penilaian_nilai7"),rs.getString("penilaian8"),rs.getString("penilaian_nilai8"),
                        rs.getString("penilaian9"),rs.getString("penilaian_nilai9"),rs.getString("penilaian10"),rs.getString("penilaian_nilai10"),
                        rs.getString("penilaian11"),rs.getString("penilaian_nilai11"),rs.getString("penilaian12"),rs.getString("penilaian_nilai12"),
                        rs.getString("penilaian_totalnilai"),rs.getString("hasil_penilaian"),
                        rs.getString("kd_dokter"),rs.getString("nm_dokter")
                    });
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
        }catch(SQLException e){
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
    }
    
    public void emptTeks() {
        Tanggal.setDate(new Date());
        Skala1.setSelectedIndex(1);
        Nilai1.setText("2");
        Skala2.setSelectedIndex(1);
        Nilai2.setText("2");
        Skala3.setSelectedIndex(1);
        Nilai3.setText("2");
        Skala4.setSelectedIndex(1);
        Nilai4.setText("2");
        Skala5.setSelectedIndex(1);
        Nilai5.setText("2");
        Skala6.setSelectedIndex(1);
        Nilai6.setText("2");
        Skala7.setSelectedIndex(1);
        Nilai7.setText("2");
        Skala8.setSelectedIndex(1);
        Nilai8.setText("2");
        Skala9.setSelectedIndex(1);
        Nilai9.setText("2");
        Skala10.setSelectedIndex(1);
        Nilai10.setText("2");
        Skala11.setSelectedIndex(1);
        Nilai11.setText("2");
        Skala12.setSelectedIndex(1);
        Nilai12.setText("2");
        NilaiTotal.setText("24");
        HasilPenilaian.setText("Interpretasi : Dehidrasi Sedang");
        Skala1.requestFocus();
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            JK.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
            Skala1.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            Nilai1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            Skala2.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            Nilai2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            Skala3.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            Nilai3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            Skala4.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            Nilai4.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            Skala5.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            Nilai5.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            Skala6.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            Nilai6.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            Skala7.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            Nilai7.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            Skala8.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            Nilai8.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            Skala9.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            Nilai9.setText(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());
            Skala10.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            Nilai10.setText(tbObat.getValueAt(tbObat.getSelectedRow(),25).toString());
            Skala11.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            Nilai11.setText(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString());
            Skala12.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            Nilai12.setText(tbObat.getValueAt(tbObat.getSelectedRow(),29).toString());
            NilaiTotal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString());
            HasilPenilaian.setText(tbObat.getValueAt(tbObat.getSelectedRow(),31).toString());
            Jam.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(11,13));
            Menit.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(14,16));
            Detik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(17,19));
            Valid.SetTgl(Tanggal,tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
        }
    }
    
    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi,reg_periksa.jam_reg from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    JK.setText(rs.getString("jk"));
                    TglLahir.setText(rs.getString("tgl_lahir"));
                    TanggalRegistrasi.setText(rs.getString("tgl_registrasi")+" "+rs.getString("jam_reg"));
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }
    
    public void setNoRm(String norwt, Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText(norwt);
        DTPCari2.setDate(tgl2);
        isRawat();
        ChkInput.setSelected(true);
        isForm();
        
        isTriage(norwt);
        runBackground(() ->tampil());
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            if(internalFrame1.getHeight()>468){
                ChkInput.setVisible(false);
                PanelInput.setPreferredSize(new Dimension(WIDTH,460));
                FormInput.setVisible(true);      
                ChkInput.setVisible(true);
            }else{
                ChkInput.setVisible(false);
                PanelInput.setPreferredSize(new Dimension(WIDTH,internalFrame1.getHeight()-175));
                FormInput.setVisible(true);      
                ChkInput.setVisible(true);
            }
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getpenilaian_derajat_dehidrasi());
        BtnHapus.setEnabled(akses.getpenilaian_derajat_dehidrasi());
        BtnEdit.setEnabled(akses.getpenilaian_derajat_dehidrasi());
        BtnPrint.setEnabled(akses.getpenilaian_derajat_dehidrasi()); 
        if(akses.getjml2()>=1){
            KdDokter.setEditable(false);
            BtnDokter.setEnabled(false);
            KdDokter.setText(akses.getkode());
            NmDokter.setText(Sequel.CariDokter(KdDokter.getText()));
            if(NmDokter.getText().equals("")){
                KdDokter.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan dokter...!!");
            }
        }  
        
        if(TANGGALMUNDUR.equals("no")){
            if(!akses.getkode().equals("Admin Utama")){
                Tanggal.setEditable(false);
                Tanggal.setEnabled(false);
                ChkKejadian.setEnabled(false);
                Jam.setEnabled(false);
                Menit.setEnabled(false);
                Detik.setEnabled(false);
            }
        }
    }

    private void jam(){
        ActionListener taskPerformer = new ActionListener(){
            private int nilai_jam;
            private int nilai_menit;
            private int nilai_detik;
            public void actionPerformed(ActionEvent e) {
                String nol_jam = "";
                String nol_menit = "";
                String nol_detik = "";
                
                Date now = Calendar.getInstance().getTime();

                // Mengambil nilaj JAM, MENIT, dan DETIK Sekarang
                if(ChkKejadian.isSelected()==true){
                    nilai_jam = now.getHours();
                    nilai_menit = now.getMinutes();
                    nilai_detik = now.getSeconds();
                }else if(ChkKejadian.isSelected()==false){
                    nilai_jam =Jam.getSelectedIndex();
                    nilai_menit =Menit.getSelectedIndex();
                    nilai_detik =Detik.getSelectedIndex();
                }

                // Jika nilai JAM lebih kecil dari 10 (hanya 1 digit)
                if (nilai_jam <= 9) {
                    // Tambahkan "0" didepannya
                    nol_jam = "0";
                }
                // Jika nilai MENIT lebih kecil dari 10 (hanya 1 digit)
                if (nilai_menit <= 9) {
                    // Tambahkan "0" didepannya
                    nol_menit = "0";
                }
                // Jika nilai DETIK lebih kecil dari 10 (hanya 1 digit)
                if (nilai_detik <= 9) {
                    // Tambahkan "0" didepannya
                    nol_detik = "0";
                }
                // Membuat String JAM, MENIT, DETIK
                String jam = nol_jam + Integer.toString(nilai_jam);
                String menit = nol_menit + Integer.toString(nilai_menit);
                String detik = nol_detik + Integer.toString(nilai_detik);
                // Menampilkan pada Layar
                //tampil_jam.setText("  " + jam + " : " + menit + " : " + detik + "  ");
                Jam.setSelectedItem(jam);
                Menit.setSelectedItem(menit);
                Detik.setSelectedItem(detik);
            }
        };
        // Timer
        timerJam = new javax.swing.Timer(1240, taskPerformer);
        timerJam.start();
    }

    private void ganti() {
        if(Sequel.mengedittf("penilaian_dehidrasi","tanggal=? and no_rawat=?","no_rawat=?,tanggal=?,penilaian1=?,penilaian_nilai1=?,"+
                "penilaian2=?,penilaian_nilai2=?,penilaian3=?,penilaian_nilai3=?,penilaian4=?,"+
                "penilaian_nilai4=?,penilaian5=?,penilaian_nilai5=?,penilaian6=?,penilaian_nilai6=?,"+
                "penilaian7=?,penilaian_nilai7=?,penilaian8=?,penilaian_nilai8=?,penilaian9=?,penilaian_nilai9=?,"+
                "penilaian10=?,penilaian_nilai10=?,penilaian11=?,penilaian_nilai11=?,penilaian12=?,penilaian_nilai12=?,"+
                "penilaian_totalnilai=?,hasil_penilaian=?,kd_dokter=?",31,new String[]{
                TNoRw.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                Skala1.getSelectedItem().toString(),Nilai1.getText(),Skala2.getSelectedItem().toString(),Nilai2.getText(),
                Skala3.getSelectedItem().toString(),Nilai3.getText(),Skala4.getSelectedItem().toString(),Nilai4.getText(), 
                Skala5.getSelectedItem().toString(),Nilai5.getText(),Skala6.getSelectedItem().toString(),Nilai6.getText(),
                Skala7.getSelectedItem().toString(),Nilai7.getText(),Skala8.getSelectedItem().toString(),Nilai8.getText(),
                Skala9.getSelectedItem().toString(),Nilai9.getText(),Skala10.getSelectedItem().toString(),Nilai10.getText(),
                Skala11.getSelectedItem().toString(),Nilai11.getText(),Skala12.getSelectedItem().toString(),Nilai12.getText(),
                NilaiTotal.getText(),HasilPenilaian.getText(),
                KdDokter.getText(),tbObat.getValueAt(tbObat.getSelectedRow(),5).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
            })==true){
            tbObat.setValueAt(TNoRw.getText(),tbObat.getSelectedRow(),0);
            tbObat.setValueAt(TNoRM.getText(),tbObat.getSelectedRow(),1);
            tbObat.setValueAt(TPasien.getText(),tbObat.getSelectedRow(),2);
            tbObat.setValueAt(TglLahir.getText(),tbObat.getSelectedRow(),3);
            tbObat.setValueAt(JK.getText(),tbObat.getSelectedRow(),4);
            tbObat.setValueAt(Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),tbObat.getSelectedRow(),5);
            tbObat.setValueAt(Skala1.getSelectedItem().toString(),tbObat.getSelectedRow(),6);
            tbObat.setValueAt(Nilai1.getText(),tbObat.getSelectedRow(),7);
            tbObat.setValueAt(Skala2.getSelectedItem().toString(),tbObat.getSelectedRow(),8);
            tbObat.setValueAt(Nilai2.getText(),tbObat.getSelectedRow(),9);
            tbObat.setValueAt(Skala3.getSelectedItem().toString(),tbObat.getSelectedRow(),10);
            tbObat.setValueAt(Nilai3.getText(),tbObat.getSelectedRow(),11);
            tbObat.setValueAt(Skala4.getSelectedItem().toString(),tbObat.getSelectedRow(),12);
            tbObat.setValueAt(Nilai4.getText(),tbObat.getSelectedRow(),13);
            tbObat.setValueAt(Skala5.getSelectedItem().toString(),tbObat.getSelectedRow(),14);
            tbObat.setValueAt(Nilai5.getText(),tbObat.getSelectedRow(),15);
            tbObat.setValueAt(Skala6.getSelectedItem().toString(),tbObat.getSelectedRow(),16);
            tbObat.setValueAt(Nilai6.getText(),tbObat.getSelectedRow(),17);
            tbObat.setValueAt(Skala7.getSelectedItem().toString(),tbObat.getSelectedRow(),18);
            tbObat.setValueAt(Nilai7.getText(),tbObat.getSelectedRow(),19);
            tbObat.setValueAt(Skala8.getSelectedItem().toString(),tbObat.getSelectedRow(),20);
            tbObat.setValueAt(Nilai8.getText(),tbObat.getSelectedRow(),21);
            tbObat.setValueAt(Skala9.getSelectedItem().toString(),tbObat.getSelectedRow(),22);
            tbObat.setValueAt(Nilai9.getText(),tbObat.getSelectedRow(),23);
            tbObat.setValueAt(Skala10.getSelectedItem().toString(),tbObat.getSelectedRow(),24);
            tbObat.setValueAt(Nilai10.getText(),tbObat.getSelectedRow(),25);
            tbObat.setValueAt(Skala11.getSelectedItem().toString(),tbObat.getSelectedRow(),26);
            tbObat.setValueAt(Nilai11.getText(),tbObat.getSelectedRow(),27);
            tbObat.setValueAt(Skala12.getSelectedItem().toString(),tbObat.getSelectedRow(),28);
            tbObat.setValueAt(Nilai12.getText(),tbObat.getSelectedRow(),29);
            tbObat.setValueAt(NilaiTotal.getText(),tbObat.getSelectedRow(),30);
            tbObat.setValueAt(HasilPenilaian.getText(),tbObat.getSelectedRow(),31);
            tbObat.setValueAt(KdDokter.getText(),tbObat.getSelectedRow(),32);
            tbObat.setValueAt(NmDokter.getText(),tbObat.getSelectedRow(),33);
            emptTeks();
        }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from penilaian_dehidrasi where tanggal=? and no_rawat=?",2,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),5).toString(),tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            emptTeks();
            LCount.setText(""+tabMode.getRowCount());
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }
    
    private void isTotalDerajat() {
        try {
            i = Integer.parseInt(Nilai1.getText())+Integer.parseInt(Nilai2.getText())+Integer.parseInt(Nilai3.getText())+Integer.parseInt(Nilai4.getText())+Integer.parseInt(Nilai5.getText())+Integer.parseInt(Nilai6.getText())+Integer.parseInt(Nilai7.getText())+Integer.parseInt(Nilai8.getText())+Integer.parseInt(Nilai9.getText())+Integer.parseInt(Nilai10.getText())+Integer.parseInt(Nilai11.getText())+Integer.parseInt(Nilai12.getText());
            NilaiTotal.setText(String.valueOf(i));
            if (i >= 25) {
                HasilPenilaian.setText("Interpretasi : Dehidrasi Berat");
            } else if (i >= 13 && i <= 24) {
                HasilPenilaian.setText("Interpretasi : Dehidrasi Sedang");
            } else if (i < 13) {
                HasilPenilaian.setText("Interpretasi : Minimal");
            }
        } catch (NumberFormatException e) {
            NilaiTotal.setText("12");
            HasilPenilaian.setText("Interpretasi : Minimal");
        }
    }

    private void simpan() {
        if(Sequel.menyimpantf("penilaian_dehidrasi","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","Data",29,new String[]{
            TNoRw.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
            Skala1.getSelectedItem().toString(),Nilai1.getText(),Skala2.getSelectedItem().toString(),Nilai2.getText(),
            Skala3.getSelectedItem().toString(),Nilai3.getText(),Skala4.getSelectedItem().toString(),Nilai4.getText(), 
            Skala5.getSelectedItem().toString(),Nilai5.getText(),Skala6.getSelectedItem().toString(),Nilai6.getText(),
            Skala7.getSelectedItem().toString(),Nilai7.getText(),Skala8.getSelectedItem().toString(),Nilai8.getText(),
            Skala9.getSelectedItem().toString(),Nilai9.getText(),Skala10.getSelectedItem().toString(),Nilai10.getText(),
            Skala11.getSelectedItem().toString(),Nilai11.getText(),Skala12.getSelectedItem().toString(),Nilai12.getText(),
            NilaiTotal.getText(),HasilPenilaian.getText(),KdDokter.getText()
        })==true){
            tabMode.addRow(new Object[]{
                TNoRw.getText(),TNoRM.getText(),TPasien.getText(),TglLahir.getText(),JK.getText(),Valid.SetTgl(Tanggal.getSelectedItem()+"")+" "+Jam.getSelectedItem()+":"+Menit.getSelectedItem()+":"+Detik.getSelectedItem(),
                Skala1.getSelectedItem().toString(),Nilai1.getText(),Skala2.getSelectedItem().toString(),Nilai2.getText(),Skala3.getSelectedItem().toString(),Nilai3.getText(),
                Skala4.getSelectedItem().toString(),Nilai4.getText(),Skala5.getSelectedItem().toString(),Nilai5.getText(),Skala6.getSelectedItem().toString(),Nilai6.getText(),
                Skala7.getSelectedItem().toString(),Nilai7.getText(),Skala8.getSelectedItem().toString(),Nilai8.getText(),Skala9.getSelectedItem().toString(),Nilai9.getText(),
                Skala10.getSelectedItem().toString(),Nilai10.getText(),Skala11.getSelectedItem().toString(),Nilai11.getText(),Skala12.getSelectedItem().toString(),Nilai12.getText(),
                NilaiTotal.getText(),HasilPenilaian.getText(),KdDokter.getText(),NmDokter.getText()
            });
            emptTeks();
            LCount.setText(""+tabMode.getRowCount());
        }  
    }
    
    private void isTriage(String norawat) {
        String dataJam = Sequel.cariIsi("select tgl_kunjungan from data_triase_igd where no_rawat = ?", norawat);
        
        if (dataJam.isEmpty()) {
            return;
        }
        
        ChkKejadian.setSelected(false);
        String tgljam[] = dataJam.split(" ");
        String detailjam[] = tgljam[1].split(":");
        
        Valid.SetTgl(Tanggal, tgljam[0]);
        Jam.setSelectedItem(detailjam[0]);
        Menit.setSelectedItem(detailjam[1]);
        Detik.setSelectedItem(detailjam[2]);
	}

    private void runBackground(Runnable task) {
        if (ceksukses) return;
        if (executor.isShutdown() || executor.isTerminated()) return;
        if (!isDisplayable()) return;

        ceksukses = true;
        setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        try {
            executor.submit(() -> {
                try {
                    task.run();
                } finally {
                    ceksukses = false;
                    SwingUtilities.invokeLater(() -> {
                        if (isDisplayable()) {
                            setCursor(Cursor.getDefaultCursor());
                        }
                    });
                }
            });
        } catch (RejectedExecutionException ex) {
            ceksukses = false;
        }
    }
    
    @Override
    public void dispose() {
        if (timerJam != null) {
            timerJam.stop();
        }
        executor.shutdownNow();
        super.dispose();
    }
    
    @Override
    public void addNotify() {
        super.addNotify();
        if (timerJam != null && !timerJam.isRunning()) {
            timerJam.start();
        }
    }
}
