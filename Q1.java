package Interfaz;

import Estructura_De_Datos.*;
import Logica.*;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Q1 extends javax.swing.JFrame {

    private Ronda ronda;
    public static DefaultTableModel modelo;

    public Q1(Ronda ronda) {
        initComponents();
        this.ronda = ronda;
        modelo = (DefaultTableModel) TablaPilotos.getModel();
        setLocationRelativeTo(null);

        actualizarTabla();
    }
    
    public void ComboBoxPilotos() {
        if (EliminarPiloto == null) {
            return;
        }
        EliminarPiloto.removeAllItems();
        if (ronda == null || ronda.getClasificacion() == null) {
            FNodo aux = ronda.getClasificacion().getPrimero();
            while (aux != null) {
                Participante p = (Participante) aux.getDato();
                String nombre = (p.getPiloto() != null ? p.getPiloto().getNombre() : p.toString());
                EliminarPiloto.addItem(nombre);
                aux = aux.getSiguiente();
            }
        }
    }

    public void actualizarTabla() {

        DefaultTableModel modelo = (DefaultTableModel)TablaPilotos.getModel();
        modelo.setRowCount(0);

        if (ronda.getClasificacion() == null || ronda.getClasificacion().Vacia()) {
            return;
        }

        FNodo aux = ronda.getClasificacion().getPrimero();
        while (aux != null) {
            Participante p = (Participante) aux.getDato();
            String nombre = p.getPiloto().getNombre();
            String equipo= p.getPiloto().getEquipo();
            int numero = p.getPiloto().getNumero();
            double tiempo = p.getTiempoTop();

            modelo.addRow(new Object[]{nombre, numero, equipo, tiempo});

            aux = aux.getSiguiente();
        }
    }
    public void agregarPilotoTabla(Piloto p) {
    modelo.addRow(new Object[]{
        p.getNombre(),
        p.getEquipo(),
        p.getNumero(),
    });
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Pilotos = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaPilotos = new javax.swing.JTable();
        Funciones = new javax.swing.JPanel();
        FinalizarRonda = new javax.swing.JButton();
        AñadirPiloto = new javax.swing.JButton();
        ModificarTiempo = new javax.swing.JButton();
        EliminarPiloto = new javax.swing.JComboBox<>();
        Volver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 153, 102));

        TablaPilotos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        TablaPilotos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nombre", "Equipo", "Numero", "Tiempo"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Byte.class, java.lang.Double.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(TablaPilotos);
        TablaPilotos.getAccessibleContext().setAccessibleParent(TablaPilotos);

        javax.swing.GroupLayout PilotosLayout = new javax.swing.GroupLayout(Pilotos);
        Pilotos.setLayout(PilotosLayout);
        PilotosLayout.setHorizontalGroup(
            PilotosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PilotosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 919, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PilotosLayout.setVerticalGroup(
            PilotosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PilotosLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        FinalizarRonda.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        FinalizarRonda.setText("Finalizar Ronda");
        FinalizarRonda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FinalizarRondaActionPerformed(evt);
            }
        });

        AñadirPiloto.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        AñadirPiloto.setText("Añadir Piloto");
        AñadirPiloto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AñadirPilotoActionPerformed(evt);
            }
        });

        ModificarTiempo.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        ModificarTiempo.setText("ModificarTiempo");
        ModificarTiempo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ModificarTiempoActionPerformed(evt);
            }
        });

        EliminarPiloto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "EliminarPiloto" }));
        EliminarPiloto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EliminarPilotoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout FuncionesLayout = new javax.swing.GroupLayout(Funciones);
        Funciones.setLayout(FuncionesLayout);
        FuncionesLayout.setHorizontalGroup(
            FuncionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FuncionesLayout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addComponent(AñadirPiloto)
                .addGap(102, 102, 102)
                .addComponent(EliminarPiloto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 138, Short.MAX_VALUE)
                .addComponent(ModificarTiempo)
                .addGap(87, 87, 87)
                .addComponent(FinalizarRonda)
                .addGap(59, 59, 59))
        );
        FuncionesLayout.setVerticalGroup(
            FuncionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FuncionesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(FuncionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FinalizarRonda)
                    .addComponent(AñadirPiloto)
                    .addComponent(ModificarTiempo)
                    .addComponent(EliminarPiloto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        Volver.setBackground(new java.awt.Color(255, 204, 153));
        Volver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Volver.png"))); // NOI18N
        Volver.setBorder(null);
        Volver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VolverActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(Volver, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(Pilotos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Funciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(259, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(Volver, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Pilotos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(Funciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(60, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void VolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VolverActionPerformed
        this.dispose();
    }//GEN-LAST:event_VolverActionPerformed

    private void FinalizarRondaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FinalizarRondaActionPerformed
        try {
            // Si Ronda tiene reordenarClasificacion o similar, lo llamamos
            try {
                ronda.reordenarClasificacion();
            } catch (Exception ignore) {
            }

            JOptionPane.showMessageDialog(this, "Ronda finalizada. Pasando a la siguiente fase.");
            // Abrir Q2 (pasa la misma Ronda para mantener datos)
            Q2 q2 = new Q2();
            q2.setVisible(true);
            this.dispose(); // cierra Q1 si quieres
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al finalizar ronda: " + e.getMessage());
        }
    }//GEN-LAST:event_FinalizarRondaActionPerformed

    private void AñadirPilotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AñadirPilotoActionPerformed

        PaginaRegistro ventana = new PaginaRegistro(ronda, this);
        ventana.setVisible(true);

        actualizarTabla();
    }//GEN-LAST:event_AñadirPilotoActionPerformed

    private void ModificarTiempoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ModificarTiempoActionPerformed
        try {
            int fila = TablaPilotos.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Selecciona una fila de la tabla para modificar el tiempo.");
                return;
            }

            String nombre = (String) TablaPilotos.getValueAt(fila, 0); // columna 0 = Piloto
            String tiempoStr = JOptionPane.showInputDialog(this, "Nuevo tiempo (segundos) para " + nombre + ":");
            if (tiempoStr == null || tiempoStr.trim().isEmpty()) {
                return;
            }

            double tiempo = Double.parseDouble(tiempoStr);
            Participante p = ronda.buscarParticipante(nombre);
            if (p != null) {
                ronda.registrarTiempo(p, tiempo);
                JOptionPane.showMessageDialog(this, "Tiempo actualizado.");
                // Reordenar o actualizar si Ronda lo hace internamente
                actualizarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró el piloto.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Tiempo inválido. Debe ser un número.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al modificar tiempo: " + e.getMessage());
        }
    }//GEN-LAST:event_ModificarTiempoActionPerformed

    private void EliminarPilotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarPilotoActionPerformed

        try {
            String seleccionado = (String) EliminarPiloto.getSelectedItem();
            if (seleccionado == null) {
                JOptionPane.showMessageDialog(this, "No hay pilotos para eliminar.");
                return;
            }

            int conf = JOptionPane.showConfirmDialog(this,
                    "¿Desea eliminar al piloto \"" + seleccionado + "\"?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION);

            if (conf == JOptionPane.YES_OPTION) {
                // Usamos el método en Ronda para buscar participante
                Participante p = ronda.buscarParticipante(seleccionado); // tu Ronda tiene buscarParticipante(name)
                if (p != null) {
                    ronda.eliminarPiloto(p); // método existente en Ronda
                    JOptionPane.showMessageDialog(this, "Piloto eliminado correctamente.");
                    ComboBoxPilotos();
                    actualizarTabla();
                } else {
                    JOptionPane.showMessageDialog(this, "No se encontró el piloto en la ronda.");
                }
            } else {
                // cancelado
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar piloto: " + e.getMessage());
        }
    }//GEN-LAST:event_EliminarPilotoActionPerformed
 public static void main(String args[]) {
               java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PaginaDeInicio().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AñadirPiloto;
    private javax.swing.JComboBox<String> EliminarPiloto;
    private javax.swing.JButton FinalizarRonda;
    private javax.swing.JPanel Funciones;
    private javax.swing.JButton ModificarTiempo;
    private javax.swing.JPanel Pilotos;
    private javax.swing.JTable TablaPilotos;
    private javax.swing.JButton Volver;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
