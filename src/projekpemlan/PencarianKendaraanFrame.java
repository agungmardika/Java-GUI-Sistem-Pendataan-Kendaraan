/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package projekpemlan;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author User
 */
public class PencarianKendaraanFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PencarianKendaraanFrame.class.getName());

    /**
     * Creates new form frame5
     */
    public PencarianKendaraanFrame() {
        initComponents();
        styleTable();
        tampilkanData();
    }

    private void styleTable() {

        getContentPane().setBackground(Color.WHITE);
        tblPencarian.setBackground(Color.WHITE);
        tblPencarian.setForeground(Color.BLACK);
        tblPencarian.getTableHeader().setBackground(
                new Color(0, 120, 215)); // Biru

        tblPencarian.getTableHeader().setForeground(
                Color.WHITE);
        jScrollPane1.getViewport().setBackground(Color.WHITE);
        tblPencarian.getTableHeader().setFont(
                new Font("Roboto", Font.BOLD, 13));

        DefaultTableCellRenderer headerRenderer
                = new DefaultTableCellRenderer();

        headerRenderer.setBackground(new Color(0, 120, 215));
        headerRenderer.setForeground(Color.WHITE);
        headerRenderer.setHorizontalAlignment(JLabel.CENTER);
        headerRenderer.setOpaque(true);

        for (int i = 0; i < tblPencarian.getColumnCount(); i++) {
            tblPencarian.getColumnModel()
                    .getColumn(i)
                    .setHeaderRenderer(headerRenderer);
        }
    }

    private void tampilkanData() {

        DefaultTableModel model
                = (DefaultTableModel) tblPencarian.getModel();

        model.setRowCount(0);

        for (Object[] data : DataArrayList.listKendaraan) {

            String namaPemilik = "-";

            for (Object[] pemilik : DataArrayList.listPemilik) {

                if (pemilik[1].toString()
                        .equals(data[8].toString())) {

                    namaPemilik
                            = pemilik[2].toString();

                    break;
                }
            }

            model.addRow(
                    new Object[]{
                        data[0], // No
                        data[1], // Plat
                        data[2], // Merk
                        data[3], // Tipe
                        data[4], // Tahun
                        namaPemilik, // Nama Pemilik
                        data[7], // Tgl Pajak
                        data[5], // Jenis
                        data[6] // Warna
                    }
            );
        }
    }

    private void cariData() {

        String keyword
                = txtCari.getText()
                        .trim()
                        .toLowerCase();

        if (keyword.isEmpty()
                || keyword.equals("")) {

            tampilkanData();
            return;
        }

        DefaultTableModel model
                = (DefaultTableModel) tblPencarian.getModel();

        model.setRowCount(0);

        for (Object[] data : DataArrayList.listKendaraan) {

            String namaPemilik = "-";

            for (Object[] pemilikData : DataArrayList.listPemilik) {

                if (pemilikData[1].toString()
                        .equals(data[8].toString())) {

                    namaPemilik
                            = pemilikData[2].toString()
                                    .toLowerCase();

                    break;
                }
            }

            String plat
                    = data[1].toString().toLowerCase();

            if (plat.contains(keyword)
                    || namaPemilik.contains(keyword)) {

                model.addRow(
                        new Object[]{
                            data[0],
                            data[1],
                            data[2],
                            data[3],
                            data[4],
                            namaPemilik,
                            data[7],
                            data[5],
                            data[6]
                        }
                );
            }
        }
    }

    private String getNamaPemilik(String idPemilik) {

        for (Object[] pemilik : DataArrayList.listPemilik) {

            if (pemilik[1].toString().equals(idPemilik)) {

                return pemilik[2].toString();
            }
        }

        return "-";
    }

    private void bubbleSortAsc(int n) {

        if (n == 1) {
            return;
        }

        for (int i = 0; i < n - 1; i++) {

            String nama1
                    = getNamaPemilik(
                            DataArrayList.listKendaraan.get(i)[8].toString()
                    );

            String nama2
                    = getNamaPemilik(
                            DataArrayList.listKendaraan.get(i + 1)[8].toString()
                    );

            if (nama1.compareToIgnoreCase(nama2) > 0) {

                Object[] temp
                        = DataArrayList.listKendaraan.get(i);

                DataArrayList.listKendaraan.set(
                        i,
                        DataArrayList.listKendaraan.get(i + 1)
                );

                DataArrayList.listKendaraan.set(
                        i + 1,
                        temp
                );
            }
        }

        bubbleSortAsc(n - 1);
    }

    private void bubbleSortDesc(int n) {

        if (n == 1) {
            return;
        }

        for (int i = 0; i < n - 1; i++) {

            String nama1
                    = getNamaPemilik(
                            DataArrayList.listKendaraan.get(i)[8].toString()
                    );

            String nama2
                    = getNamaPemilik(
                            DataArrayList.listKendaraan.get(i + 1)[8].toString()
                    );

            if (nama1.compareToIgnoreCase(nama2) < 0) {

                Object[] temp
                        = DataArrayList.listKendaraan.get(i);

                DataArrayList.listKendaraan.set(
                        i,
                        DataArrayList.listKendaraan.get(i + 1)
                );

                DataArrayList.listKendaraan.set(
                        i + 1,
                        temp
                );
            }
        }

        bubbleSortDesc(n - 1);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnSearch = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        cmbSort = new javax.swing.JComboBox<>();
        txtCari = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel() {

            @Override
            protected void paintComponent(java.awt.Graphics g) {

                java.awt.Graphics2D g2d =
                (java.awt.Graphics2D) g.create();

                g2d.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(getBackground());

                g2d.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    25,
                    25);

                g2d.dispose();
            }

            @Override
            protected void paintBorder(java.awt.Graphics g) {

                java.awt.Graphics2D g2d =
                (java.awt.Graphics2D) g.create();

                g2d.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(new java.awt.Color(220,220,220));

                g2d.drawRoundRect(
                    0,
                    0,
                    getWidth()-1,
                    getHeight()-1,
                    25,
                    25);

                g2d.dispose();
            }
        }
        ;
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPencarian = new javax.swing.JTable();
        btnKembali = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 204));
        jLabel1.setText("PENCARIAN KENDARAAN");

        btnSearch.setBackground(new java.awt.Color(51, 102, 255));
        btnSearch.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(255, 255, 255));
        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel2.setText("Cari Data");

        cmbSort.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Urutkan Berdasarkan", "Nama Pemilik (A-Z)", "Nama Pemilik (Z-A)" }));
        cmbSort.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbSortActionPerformed(evt);
            }
        });

        txtCari.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtCariFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtCariFocusLost(evt);
            }
        });
        txtCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 204));
        jLabel3.setText("Hasil Pencarian");

        tblPencarian.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "NO", "Plat Nomor", "Merk", "Tipe", "Tahun", "Pemilik", "Tgl Pajak", "Jenis ", "Warna"
            }
        ));
        jScrollPane1.setViewportView(tblPencarian);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane1)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        btnKembali.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        btnKembali.setText("Kembali");
        btnKembali.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnKembaliMouseClicked(evt);
            }
        });
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 399, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(28, 28, 28)
                                .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel2))
                        .addGap(0, 500, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cmbSort, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(53, 53, 53))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(btnKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(54, 54, 54)
                .addComponent(cmbSort, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 453, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed

    }//GEN-LAST:event_txtCariActionPerformed

    private void txtCariFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtCariFocusGained

    }//GEN-LAST:event_txtCariFocusGained

    private void txtCariFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtCariFocusLost

    }//GEN-LAST:event_txtCariFocusLost

    private void cmbSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSortActionPerformed
        int pilih = cmbSort.getSelectedIndex();

        if (pilih == 1) {

            bubbleSortAsc(
                    DataArrayList.listKendaraan.size()
            );

        } else if (pilih == 2) {

            bubbleSortDesc(
                    DataArrayList.listKendaraan.size()
            );
        }

        tampilkanData();
    }//GEN-LAST:event_cmbSortActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // TODO add your handling code here:
        cariData();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        HomeFrame menu = new HomeFrame();
        menu.setVisible(true);
        PencarianKendaraanFrame.this.setVisible(false);
        this.dispose();

    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnKembaliMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnKembaliMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btnKembaliMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new PencarianKendaraanFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnSearch;
    private javax.swing.JComboBox<String> cmbSort;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPencarian;
    private javax.swing.JTextField txtCari;
    // End of variables declaration//GEN-END:variables
}
