package GUI;

import com.estructuras.Busqueda;
import com.estructuras.Documento;
import com.estructuras.Pila;
import com.googolplex.Googolplex;
import java.awt.Desktop;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal extends javax.swing.JFrame {
    private String sortMode = "LIOT";

    public void llenarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) tablaDocumentos.getModel();
        List<String[]> documentosString = Googolplex.programa.popularTabla();
        modelo.setRowCount(0);
        int index = documentosString.size() - 1;
        switch (sortMode) {
            case "LIOT":
                while (index >= 0) {
                    modelo.addRow(documentosString.get(index));
                    index--;
                }
                break;
            case "MSOT":
                List<String[]> documentosPorBusquedas = Googolplex.programa.getDocumentosMasBuscados().imprimirPila();
                for (String[] row : documentosPorBusquedas) {
                    modelo.addRow(row);
                }
                break;
            case "FIOT":
                for (String[] row : documentosString) {
                    modelo.addRow(row);
                }
                break;
            case "ALPH":
                List<String[]> documentosAlfabeticos = Googolplex.programa.popularTablaOrdenAlfabetico();
                for (String[] row : documentosAlfabeticos) {
                    modelo.addRow(row);
                }
                break;
        }
    }

    public VentanaPrincipal() {
        initComponents();
        llenarTabla();
        txtboxSearchName.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                accionBtnSearch();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jToolBar1 = new javax.swing.JToolBar();
        filler12 = new javax.swing.Box.Filler(new java.awt.Dimension(20, 0), new java.awt.Dimension(20, 0), new java.awt.Dimension(20, 32767));
        filler11 = new javax.swing.Box.Filler(new java.awt.Dimension(20, 0), new java.awt.Dimension(20, 0), new java.awt.Dimension(20, 32767));
        btnDocumentoExistente = new javax.swing.JButton();
        filler2 = new javax.swing.Box.Filler(new java.awt.Dimension(3, 0), new java.awt.Dimension(3, 0), new java.awt.Dimension(3, 32767));
        btnDocumentoNuevo = new javax.swing.JButton();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(3, 0), new java.awt.Dimension(3, 0), new java.awt.Dimension(3, 32767));
        btnActualizar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaDocumentos = new javax.swing.JTable();
        cbbxModoDeOrden = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        btnAbrirArchivo = new javax.swing.JButton();
        txtboxSearchName = new javax.swing.JTextField();
        btnSearchName = new javax.swing.JButton();
        busquedaNecesitaRefresh = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Googolplex");
        setLocation(new java.awt.Point(400, 200));

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jToolBar1.setBackground(java.awt.SystemColor.activeCaption);
        jToolBar1.setRollover(true);
        jToolBar1.add(filler12);
        jToolBar1.add(filler11);

        btnDocumentoExistente.setBackground(new java.awt.Color(20, 128, 216));
        btnDocumentoExistente.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnDocumentoExistente.setText("  Importar Documento  ");
        btnDocumentoExistente.setActionCommand("Importar Documento");
        btnDocumentoExistente.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnDocumentoExistente.setMaximumSize(new java.awt.Dimension(133, 25));
        btnDocumentoExistente.setMinimumSize(new java.awt.Dimension(133, 25));
        btnDocumentoExistente.setPreferredSize(new java.awt.Dimension(133, 25));
        btnDocumentoExistente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDocumentoExistenteActionPerformed(evt);
            }
        });
        jToolBar1.add(btnDocumentoExistente);
        jToolBar1.add(filler2);

        btnDocumentoNuevo.setBackground(new java.awt.Color(20, 128, 216));
        btnDocumentoNuevo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnDocumentoNuevo.setText("  Crear documento  ");
        btnDocumentoNuevo.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnDocumentoNuevo.setMaximumSize(new java.awt.Dimension(133, 25));
        btnDocumentoNuevo.setMinimumSize(new java.awt.Dimension(133, 25));
        btnDocumentoNuevo.setPreferredSize(new java.awt.Dimension(133, 25));
        btnDocumentoNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDocumentoNuevoActionPerformed(evt);
            }
        });
        jToolBar1.add(btnDocumentoNuevo);
        jToolBar1.add(filler1);

        btnActualizar.setBackground(new java.awt.Color(20, 128, 216));
        btnActualizar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnActualizar.setText("Reiniciar busqueda");
        btnActualizar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnActualizar.setFocusable(false);
        btnActualizar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnActualizar.setMaximumSize(new java.awt.Dimension(133, 25));
        btnActualizar.setMinimumSize(new java.awt.Dimension(133, 25));
        btnActualizar.setPreferredSize(new java.awt.Dimension(133, 25));
        btnActualizar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        jToolBar1.add(btnActualizar);

        tablaDocumentos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Numero de documento", "Nombre", "Fecha de adicion"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaDocumentos.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jScrollPane1.setViewportView(tablaDocumentos);

        cbbxModoDeOrden.setBackground(java.awt.SystemColor.activeCaption);
        cbbxModoDeOrden.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Añadidos recientemente", "Mas utilizados", "Orden de ingreso", "Ordenar Alfabeticamente" }));
        cbbxModoDeOrden.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbxModoDeOrdenActionPerformed(evt);
            }
        });

        jLabel1.setText("Orden de archivos:");

        btnAbrirArchivo.setBackground(java.awt.SystemColor.activeCaption);
        btnAbrirArchivo.setText("  Abrir Archivo  ");
        btnAbrirArchivo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAbrirArchivoActionPerformed(evt);
            }
        });

        txtboxSearchName.setToolTipText("Presione buscar para actualizar la busqueda");
        txtboxSearchName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtboxSearchNameActionPerformed(evt);
            }
        });

        btnSearchName.setBackground(java.awt.SystemColor.activeCaption);
        btnSearchName.setText("Buscar en nombre");
        btnSearchName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchNameActionPerformed(evt);
            }
        });

        busquedaNecesitaRefresh.setText("Presione enter o el boton buscar para actualizar los resultados");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jToolBar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(32, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(busquedaNecesitaRefresh)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(btnSearchName, javax.swing.GroupLayout.DEFAULT_SIZE, 137, Short.MAX_VALUE)
                            .addComponent(btnAbrirArchivo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtboxSearchName, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cbbxModoDeOrden, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbbxModoDeOrden, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(btnAbrirArchivo))
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtboxSearchName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearchName))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(busquedaNecesitaRefresh)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 456, Short.MAX_VALUE)
                .addGap(117, 117, 117))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDocumentoNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDocumentoNuevoActionPerformed

        CrearArchivo createDOC = new CrearArchivo();
        createDOC.setVisible(true);
        llenarTabla();

    }//GEN-LAST:event_btnDocumentoNuevoActionPerformed

    private void btnDocumentoExistenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDocumentoExistenteActionPerformed
        File archivo = Googolplex.programa.leerArchivoExistente();
        File destino = new File(Googolplex.programa.getPathRelativoDelPrograma() + Googolplex.programa.getPathRelativoDeLosDocumentos() + archivo.getName());
        try {
            Files.copy(archivo.toPath(), destino.toPath());
            Googolplex.programa.documentoExistente(archivo.getName());
            llenarTabla();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error: El documento ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            llenarTabla();
        }
        llenarTabla();
    }//GEN-LAST:event_btnDocumentoExistenteActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        llenarTabla();
        txtboxSearchName.setText("");
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void cbbxModoDeOrdenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbxModoDeOrdenActionPerformed
        int index = cbbxModoDeOrden.getSelectedIndex();
        switch (index) {
            case 0:
                sortMode = "LIOT";
                llenarTabla();
                txtboxSearchName.setText("");
                break;
            case 1:
                sortMode = "MSOT";
                llenarTabla();
                txtboxSearchName.setText("");
                break;
            case 2:
                sortMode = "FIOT";
                llenarTabla();
                txtboxSearchName.setText("");
                break;
            case 3:
                sortMode = "ALPH";
                llenarTabla();
                txtboxSearchName.setText("");
                break;
        }
    }//GEN-LAST:event_cbbxModoDeOrdenActionPerformed

    private void btnAbrirArchivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbrirArchivoActionPerformed
        int lineaSeleccionada = tablaDocumentos.getSelectedRow();
        int numeroDeDocumento = -1;
        if (lineaSeleccionada == -1) {
            lineaSeleccionada = 0;
        }
        if (lineaSeleccionada != -1) {
            try {
                Object contenidoDeLinea = tablaDocumentos.getModel().getValueAt(lineaSeleccionada, 0);
                numeroDeDocumento = Integer.parseInt(contenidoDeLinea.toString());

            } catch (ArrayIndexOutOfBoundsException e) {
                JOptionPane.showMessageDialog(null, "Error: Aun no se han insertado documentos.", "Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
                return;
            }
        }
        Documento paraAbrir = Googolplex.programa.getDocumentosRegistrados().encontrarPorNumeroDeDocumento(numeroDeDocumento);
        Googolplex.programa.getDocumentosRegistrados().incrementarNumeroDeBusquedas(paraAbrir.getNumeroDeDocumento());
        Googolplex.programa.getDocumentosMasBuscados().ordenarPilaMayorAMenor(Googolplex.programa.getDocumentosMasBuscados());
        Googolplex.programa.editarLineaDeDocumentoEditado(paraAbrir);
        File archivo = new File(Googolplex.programa.getPathRelativoDelPrograma() + Googolplex.programa.getPathRelativoDeLosDocumentos() + paraAbrir.getNombre());
        try {
            Desktop.getDesktop().open(archivo);
        } catch (IOException f) {
            f.printStackTrace();
        }
        llenarTabla();
    }//GEN-LAST:event_btnAbrirArchivoActionPerformed

    private void btnSearchNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchNameActionPerformed
        accionBtnSearch();
    }//GEN-LAST:event_btnSearchNameActionPerformed

    private void accionBtnSearch() {
        if (txtboxSearchName.getText().toLowerCase().equals("") || txtboxSearchName.getText().toLowerCase().equals(" ")) {
            llenarTabla();
            return;
        }
        Pila paraPonerEnTabla = new Pila();
        try {

            if (Googolplex.programa.getCacheDeBusquedas().existeBusquedaReciente(txtboxSearchName.getText().toLowerCase())) {
                Busqueda busqueda = Googolplex.programa.getCacheDeBusquedas().getBusqueda(txtboxSearchName.getText().toLowerCase());
                Googolplex.programa.getCacheDeBusquedas().modificarBusquedaAnterior(busqueda);
                paraPonerEnTabla = Googolplex.programa.getCacheDeBusquedas().getResultado(busqueda.getKeyword());
            } else {
                String busqueda = "0," + txtboxSearchName.getText().toLowerCase();
                Googolplex.programa.getCacheDeBusquedas().apilar(busqueda.split(","));
                Busqueda busqueda1 = Googolplex.programa.getCacheDeBusquedas().getBusqueda(txtboxSearchName.getText().toLowerCase());
                paraPonerEnTabla = Googolplex.programa.getCacheDeBusquedas().getResultado(busqueda1.getKeyword());
            }
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(rootPane, "El cache esta nulo", "Error", JOptionPane.ERROR_MESSAGE);
            String busqueda = "0," + txtboxSearchName.getText();
            Googolplex.programa.getCacheDeBusquedas().apilar(busqueda.split(","));
        }

        DefaultTableModel modelo = (DefaultTableModel) tablaDocumentos.getModel();
        modelo.setRowCount(0);
        List<String[]> documentosPorBusquedas = paraPonerEnTabla.imprimirPila();
        for (String[] row : documentosPorBusquedas) {
            modelo.addRow(row);
        }
    }


    private void txtboxSearchNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtboxSearchNameActionPerformed
    }//GEN-LAST:event_txtboxSearchNameActionPerformed

    private void buscar() {
        String search = txtboxSearchName.getText();
        System.out.println("++" + search + "++");
        DefaultTableModel modelo = (DefaultTableModel) tablaDocumentos.getModel();
        Pila resultadoDeBusqueda = Googolplex.programa.getDocumentosMasBuscados().encontrarTodoDocumentoQueCalce(search);
        modelo.setRowCount(0);
        List<String[]> documentosPorBusquedas = resultadoDeBusqueda.imprimirPila();
        for (String[] row : documentosPorBusquedas) {
            modelo.addRow(row);
        }
    }

    public void interfazG() {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaPrincipal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrirArchivo;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnDocumentoExistente;
    private javax.swing.JButton btnDocumentoNuevo;
    private javax.swing.JButton btnSearchName;
    private javax.swing.JLabel busquedaNecesitaRefresh;
    private javax.swing.JComboBox<String> cbbxModoDeOrden;
    private javax.swing.Box.Filler filler1;
    private javax.swing.Box.Filler filler11;
    private javax.swing.Box.Filler filler12;
    private javax.swing.Box.Filler filler2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JTable tablaDocumentos;
    private javax.swing.JTextField txtboxSearchName;
    // End of variables declaration//GEN-END:variables
}
