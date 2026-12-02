package arbolgenealogico;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Arbol extends javax.swing.JFrame {

    ArrayList<String> nombres = new ArrayList<>();
    ArrayList<Boolean> usados = new ArrayList<>();

    public Arbol() {
        initComponents();
        setLocationRelativeTo(null);
    }

    String apellidoPaterno(String nombre) {
        String[] partes = nombre.trim().split(" +");
        if (partes.length >= 3) {
            return partes[partes.length - 2];
        }
        if (partes.length == 2) {
            return partes[1];
        }
        return "";
    }

    String apellidoMaterno(String nombre) {
        String[] partes = nombre.trim().split(" +");
        if (partes.length >= 3) {
            return partes[partes.length - 1];
        }
        return "";
    }

    boolean tieneMama(String persona) {
        String apellido = apellidoMaterno(persona);
        if (apellido.equals("")) {
            return false;
        }
        for (int j = 0; j < nombres.size(); j++) {
            if (usados.get(j) == false && !nombres.get(j).equals(persona) && apellidoPaterno(nombres.get(j)).equalsIgnoreCase(apellido)) {
                return true;
            }
        }
        return false;
    }

    boolean tieneMamaYAbuela(String persona) {
        String apellido = apellidoMaterno(persona);
        if (apellido.equals("")) {
            return false;
        }
        for (int j = 0; j < nombres.size(); j++) {
            if (usados.get(j) == false && !nombres.get(j).equals(persona) && apellidoPaterno(nombres.get(j)).equalsIgnoreCase(apellido) && tieneMama(nombres.get(j))) {
                return true;
            }
        }
        return false;
    }

    String buscarPorApellido(String apellido, int generacion) {
        if (apellido.equals("")) {
            return "No encontrado";
        }
        for (int i = 0; i < nombres.size(); i++) {
            if (usados.get(i) == false && apellidoPaterno(nombres.get(i)).equalsIgnoreCase(apellido)) {
                if ((generacion == 1 && tieneMamaYAbuela(nombres.get(i))) || (generacion == 2 && tieneMama(nombres.get(i)))) {
                    usados.set(i, true);
                    return nombres.get(i);
                }
            }
        }
        for (int i = 0; i < nombres.size(); i++) {
            if (usados.get(i) == false && apellidoPaterno(nombres.get(i)).equalsIgnoreCase(apellido)) {
                if (generacion == 1 && tieneMama(nombres.get(i))) {
                    usados.set(i, true);
                    return nombres.get(i);
                }
            }
        }
        for (int i = 0; i < nombres.size(); i++) {
            if (usados.get(i) == false && apellidoPaterno(nombres.get(i)).equalsIgnoreCase(apellido)) {
                usados.set(i, true);
                return nombres.get(i);
            }
        }
        return "No encontrado";
    }

    String buscarPadre(String hijo, int generacion) {
        if (hijo.equals("No encontrado")) {
            return "No encontrado";
        }
        return buscarPorApellido(apellidoPaterno(hijo), generacion);
    }

    String buscarMadre(String hijo, int generacion) {
        if (hijo.equals("No encontrado")) {
            return "No encontrado";
        }
        return buscarPorApellido(apellidoMaterno(hijo), generacion);
    }

    void armarArbol(String principal) {
        String padre = buscarPadre(principal, 1);
        String madre = buscarMadre(principal, 1);
        String abueloPaterno = buscarPadre(padre, 2);
        String abuelaPaterna = buscarMadre(padre, 2);
        String abueloMaterno = buscarPadre(madre, 2);
        String abuelaMaterna = buscarMadre(madre, 2);

        campoPrincipal.setText(principal);
        campoPadre.setText(padre);
        campoMadre.setText(madre);
        campoAbueloPaterno.setText(abueloPaterno);
        campoAbuelaPaterna.setText(abuelaPaterna);
        campoAbueloMaterno.setText(abueloMaterno);
        campoAbuelaMaterna.setText(abuelaMaterna);
        campoBisabueloPaterno1.setText(buscarPadre(abueloPaterno, 3));
        campoBisabuelaPaterna1.setText(buscarMadre(abueloPaterno, 3));
        campoBisabueloPaterno2.setText(buscarPadre(abuelaPaterna, 3));
        campoBisabuelaPaterna2.setText(buscarMadre(abuelaPaterna, 3));
        campoBisabueloMaterno1.setText(buscarPadre(abueloMaterno, 3));
        campoBisabuelaMaterna1.setText(buscarMadre(abueloMaterno, 3));
        campoBisabueloMaterno2.setText(buscarPadre(abuelaMaterna, 3));
        campoBisabuelaMaterna2.setText(buscarMadre(abuelaMaterna, 3));

        campoPrincipal.setCaretPosition(0);
        campoPadre.setCaretPosition(0);
        campoMadre.setCaretPosition(0);
        campoAbueloPaterno.setCaretPosition(0);
        campoAbuelaPaterna.setCaretPosition(0);
        campoAbueloMaterno.setCaretPosition(0);
        campoAbuelaMaterna.setCaretPosition(0);
        campoBisabueloPaterno1.setCaretPosition(0);
        campoBisabuelaPaterna1.setCaretPosition(0);
        campoBisabueloPaterno2.setCaretPosition(0);
        campoBisabuelaPaterna2.setCaretPosition(0);
        campoBisabueloMaterno1.setCaretPosition(0);
        campoBisabuelaMaterna1.setCaretPosition(0);
        campoBisabueloMaterno2.setCaretPosition(0);
        campoBisabuelaMaterna2.setCaretPosition(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelArbol = new javax.swing.JPanel();
        botonCapturar = new javax.swing.JButton();
        botonLimpiar = new javax.swing.JButton();
        etiquetaTitulo = new javax.swing.JLabel();
        etiquetaLadoPaterno = new javax.swing.JLabel();
        etiquetaLadoMaterno = new javax.swing.JLabel();
        etiquetaBisabueloPaterno1 = new javax.swing.JLabel();
        etiquetaBisabuelaPaterna1 = new javax.swing.JLabel();
        etiquetaBisabueloPaterno2 = new javax.swing.JLabel();
        etiquetaBisabuelaPaterna2 = new javax.swing.JLabel();
        etiquetaBisabueloMaterno1 = new javax.swing.JLabel();
        etiquetaBisabuelaMaterna1 = new javax.swing.JLabel();
        etiquetaBisabueloMaterno2 = new javax.swing.JLabel();
        etiquetaBisabuelaMaterna2 = new javax.swing.JLabel();
        etiquetaAbueloPaterno = new javax.swing.JLabel();
        etiquetaAbuelaPaterna = new javax.swing.JLabel();
        etiquetaAbueloMaterno = new javax.swing.JLabel();
        etiquetaAbuelaMaterna = new javax.swing.JLabel();
        etiquetaPadre = new javax.swing.JLabel();
        etiquetaMadre = new javax.swing.JLabel();
        etiquetaPrincipal = new javax.swing.JLabel();
        campoBisabueloPaterno1 = new javax.swing.JTextField();
        campoBisabuelaPaterna1 = new javax.swing.JTextField();
        campoBisabueloPaterno2 = new javax.swing.JTextField();
        campoBisabuelaPaterna2 = new javax.swing.JTextField();
        campoBisabueloMaterno1 = new javax.swing.JTextField();
        campoBisabuelaMaterna1 = new javax.swing.JTextField();
        campoBisabueloMaterno2 = new javax.swing.JTextField();
        campoBisabuelaMaterna2 = new javax.swing.JTextField();
        campoAbueloPaterno = new javax.swing.JTextField();
        campoAbuelaPaterna = new javax.swing.JTextField();
        campoAbueloMaterno = new javax.swing.JTextField();
        campoAbuelaMaterna = new javax.swing.JTextField();
        campoPadre = new javax.swing.JTextField();
        campoMadre = new javax.swing.JTextField();
        campoPrincipal = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Árbol Genealógico");
        setResizable(false);

        panelArbol.setPreferredSize(new java.awt.Dimension(990, 400));
        panelArbol.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        botonCapturar.setText("Capturar familia");
        botonCapturar.addActionListener(this::botonCapturarActionPerformed);
        panelArbol.add(botonCapturar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 150, 25));

        botonLimpiar.setText("Limpiar");
        botonLimpiar.addActionListener(this::botonLimpiarActionPerformed);
        panelArbol.add(botonLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 150, 25));

        etiquetaTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        etiquetaTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaTitulo.setText("ÁRBOL GENEALÓGICO");
        panelArbol.add(etiquetaTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(295, 10, 400, 30));

        etiquetaLadoPaterno.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaLadoPaterno.setText("LADO PATERNO");
        panelArbol.add(etiquetaLadoPaterno, new org.netbeans.lib.awtextra.AbsoluteConstraints(32, 70, 461, 20));

        etiquetaLadoMaterno.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaLadoMaterno.setText("LADO MATERNO");
        panelArbol.add(etiquetaLadoMaterno, new org.netbeans.lib.awtextra.AbsoluteConstraints(497, 70, 461, 20));

        etiquetaBisabueloPaterno1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaBisabueloPaterno1.setText("Bisabuelo");
        panelArbol.add(etiquetaBisabueloPaterno1, new org.netbeans.lib.awtextra.AbsoluteConstraints(32, 100, 112, 18));

        etiquetaBisabuelaPaterna1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaBisabuelaPaterna1.setText("Bisabuela");
        panelArbol.add(etiquetaBisabuelaPaterna1, new org.netbeans.lib.awtextra.AbsoluteConstraints(149, 100, 112, 18));

        etiquetaBisabueloPaterno2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaBisabueloPaterno2.setText("Bisabuelo");
        panelArbol.add(etiquetaBisabueloPaterno2, new org.netbeans.lib.awtextra.AbsoluteConstraints(264, 100, 112, 18));

        etiquetaBisabuelaPaterna2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaBisabuelaPaterna2.setText("Bisabuela");
        panelArbol.add(etiquetaBisabuelaPaterna2, new org.netbeans.lib.awtextra.AbsoluteConstraints(381, 100, 112, 18));

        etiquetaBisabueloMaterno1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaBisabueloMaterno1.setText("Bisabuelo");
        panelArbol.add(etiquetaBisabueloMaterno1, new org.netbeans.lib.awtextra.AbsoluteConstraints(497, 100, 112, 18));

        etiquetaBisabuelaMaterna1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaBisabuelaMaterna1.setText("Bisabuela");
        panelArbol.add(etiquetaBisabuelaMaterna1, new org.netbeans.lib.awtextra.AbsoluteConstraints(613, 100, 112, 18));

        etiquetaBisabueloMaterno2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaBisabueloMaterno2.setText("Bisabuelo");
        panelArbol.add(etiquetaBisabueloMaterno2, new org.netbeans.lib.awtextra.AbsoluteConstraints(729, 100, 112, 18));

        etiquetaBisabuelaMaterna2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaBisabuelaMaterna2.setText("Bisabuela");
        panelArbol.add(etiquetaBisabuelaMaterna2, new org.netbeans.lib.awtextra.AbsoluteConstraints(846, 100, 112, 18));

        etiquetaAbueloPaterno.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaAbueloPaterno.setText("Abuelo paterno");
        panelArbol.add(etiquetaAbueloPaterno, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 180, 170, 18));

        etiquetaAbuelaPaterna.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaAbuelaPaterna.setText("Abuela paterna");
        panelArbol.add(etiquetaAbuelaPaterna, new org.netbeans.lib.awtextra.AbsoluteConstraints(294, 180, 170, 18));

        etiquetaAbueloMaterno.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaAbueloMaterno.setText("Abuelo materno");
        panelArbol.add(etiquetaAbueloMaterno, new org.netbeans.lib.awtextra.AbsoluteConstraints(526, 180, 170, 18));

        etiquetaAbuelaMaterna.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaAbuelaMaterna.setText("Abuela materna");
        panelArbol.add(etiquetaAbuelaMaterna, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 180, 170, 18));

        etiquetaPadre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaPadre.setText("Papá");
        panelArbol.add(etiquetaPadre, new org.netbeans.lib.awtextra.AbsoluteConstraints(172, 260, 180, 18));

        etiquetaMadre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaMadre.setText("Mamá");
        panelArbol.add(etiquetaMadre, new org.netbeans.lib.awtextra.AbsoluteConstraints(637, 260, 180, 18));

        etiquetaPrincipal.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaPrincipal.setText("Principal");
        panelArbol.add(etiquetaPrincipal, new org.netbeans.lib.awtextra.AbsoluteConstraints(395, 340, 200, 18));

        campoBisabueloPaterno1.setEditable(false);
        campoBisabueloPaterno1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoBisabueloPaterno1, new org.netbeans.lib.awtextra.AbsoluteConstraints(32, 120, 112, 22));

        campoBisabuelaPaterna1.setEditable(false);
        campoBisabuelaPaterna1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoBisabuelaPaterna1, new org.netbeans.lib.awtextra.AbsoluteConstraints(149, 120, 112, 22));

        campoBisabueloPaterno2.setEditable(false);
        campoBisabueloPaterno2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoBisabueloPaterno2, new org.netbeans.lib.awtextra.AbsoluteConstraints(264, 120, 112, 22));

        campoBisabuelaPaterna2.setEditable(false);
        campoBisabuelaPaterna2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoBisabuelaPaterna2, new org.netbeans.lib.awtextra.AbsoluteConstraints(381, 120, 112, 22));

        campoBisabueloMaterno1.setEditable(false);
        campoBisabueloMaterno1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoBisabueloMaterno1, new org.netbeans.lib.awtextra.AbsoluteConstraints(497, 120, 112, 22));

        campoBisabuelaMaterna1.setEditable(false);
        campoBisabuelaMaterna1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoBisabuelaMaterna1, new org.netbeans.lib.awtextra.AbsoluteConstraints(613, 120, 112, 22));

        campoBisabueloMaterno2.setEditable(false);
        campoBisabueloMaterno2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoBisabueloMaterno2, new org.netbeans.lib.awtextra.AbsoluteConstraints(729, 120, 112, 22));

        campoBisabuelaMaterna2.setEditable(false);
        campoBisabuelaMaterna2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoBisabuelaMaterna2, new org.netbeans.lib.awtextra.AbsoluteConstraints(846, 120, 112, 22));

        campoAbueloPaterno.setEditable(false);
        campoAbueloPaterno.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoAbueloPaterno, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 200, 170, 22));

        campoAbuelaPaterna.setEditable(false);
        campoAbuelaPaterna.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoAbuelaPaterna, new org.netbeans.lib.awtextra.AbsoluteConstraints(294, 200, 170, 22));

        campoAbueloMaterno.setEditable(false);
        campoAbueloMaterno.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoAbueloMaterno, new org.netbeans.lib.awtextra.AbsoluteConstraints(526, 200, 170, 22));

        campoAbuelaMaterna.setEditable(false);
        campoAbuelaMaterna.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoAbuelaMaterna, new org.netbeans.lib.awtextra.AbsoluteConstraints(758, 200, 170, 22));

        campoPadre.setEditable(false);
        campoPadre.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoPadre, new org.netbeans.lib.awtextra.AbsoluteConstraints(172, 280, 180, 22));

        campoMadre.setEditable(false);
        campoMadre.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoMadre, new org.netbeans.lib.awtextra.AbsoluteConstraints(637, 280, 180, 22));

        campoPrincipal.setEditable(false);
        campoPrincipal.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        panelArbol.add(campoPrincipal, new org.netbeans.lib.awtextra.AbsoluteConstraints(395, 360, 200, 22));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelArbol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelArbol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonCapturarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCapturarActionPerformed
        String principal = JOptionPane.showInputDialog(this, "Escribe el nombre completo de la persona principal\n(Nombre ApellidoPaterno ApellidoMaterno):");
        if (principal == null || principal.trim().equals("")) {
            JOptionPane.showMessageDialog(this, "No se capturó la persona principal.");
            return;
        }
        principal = principal.trim();

        nombres.clear();
        usados.clear();
        int contador = 1;
        String nombre = JOptionPane.showInputDialog(this, "Familiar " + contador + ": escribe un nombre completo\n(deja vacío o cancela para terminar)");
        while (nombre != null && !nombre.trim().equals("")) {
            nombres.add(nombre.trim());
            usados.add(false);
            contador++;
            nombre = JOptionPane.showInputDialog(this, "Familiar " + contador + ": escribe un nombre completo\n(deja vacío o cancela para terminar)");
        }

        armarArbol(principal);

        String sobrantes = "";
        for (int i = 0; i < nombres.size(); i++) {
            if (usados.get(i) == false) {
                sobrantes = sobrantes + "\n- " + nombres.get(i);
            }
        }
        if (nombres.size() == 0) {
            JOptionPane.showMessageDialog(this, "No se capturaron familiares.");
        } else if (sobrantes.equals("")) {
            JOptionPane.showMessageDialog(this, "Se capturaron " + nombres.size() + " familiares y todos se acomodaron en el árbol.");
        } else {
            JOptionPane.showMessageDialog(this, "Se capturaron " + nombres.size() + " familiares.\nEstos no se pudieron acomodar:" + sobrantes);
        }
    }//GEN-LAST:event_botonCapturarActionPerformed

    private void botonLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonLimpiarActionPerformed
        nombres.clear();
        usados.clear();
        campoPrincipal.setText("");
        campoPadre.setText("");
        campoMadre.setText("");
        campoAbueloPaterno.setText("");
        campoAbuelaPaterna.setText("");
        campoAbueloMaterno.setText("");
        campoAbuelaMaterna.setText("");
        campoBisabueloPaterno1.setText("");
        campoBisabuelaPaterna1.setText("");
        campoBisabueloPaterno2.setText("");
        campoBisabuelaPaterna2.setText("");
        campoBisabueloMaterno1.setText("");
        campoBisabuelaMaterna1.setText("");
        campoBisabueloMaterno2.setText("");
        campoBisabuelaMaterna2.setText("");
    }//GEN-LAST:event_botonLimpiarActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Arbol().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCapturar;
    private javax.swing.JButton botonLimpiar;
    private javax.swing.JTextField campoAbuelaMaterna;
    private javax.swing.JTextField campoAbuelaPaterna;
    private javax.swing.JTextField campoAbueloMaterno;
    private javax.swing.JTextField campoAbueloPaterno;
    private javax.swing.JTextField campoBisabuelaMaterna1;
    private javax.swing.JTextField campoBisabuelaMaterna2;
    private javax.swing.JTextField campoBisabuelaPaterna1;
    private javax.swing.JTextField campoBisabuelaPaterna2;
    private javax.swing.JTextField campoBisabueloMaterno1;
    private javax.swing.JTextField campoBisabueloMaterno2;
    private javax.swing.JTextField campoBisabueloPaterno1;
    private javax.swing.JTextField campoBisabueloPaterno2;
    private javax.swing.JTextField campoMadre;
    private javax.swing.JTextField campoPadre;
    private javax.swing.JTextField campoPrincipal;
    private javax.swing.JLabel etiquetaAbuelaMaterna;
    private javax.swing.JLabel etiquetaAbuelaPaterna;
    private javax.swing.JLabel etiquetaAbueloMaterno;
    private javax.swing.JLabel etiquetaAbueloPaterno;
    private javax.swing.JLabel etiquetaBisabuelaMaterna1;
    private javax.swing.JLabel etiquetaBisabuelaMaterna2;
    private javax.swing.JLabel etiquetaBisabuelaPaterna1;
    private javax.swing.JLabel etiquetaBisabuelaPaterna2;
    private javax.swing.JLabel etiquetaBisabueloMaterno1;
    private javax.swing.JLabel etiquetaBisabueloMaterno2;
    private javax.swing.JLabel etiquetaBisabueloPaterno1;
    private javax.swing.JLabel etiquetaBisabueloPaterno2;
    private javax.swing.JLabel etiquetaLadoMaterno;
    private javax.swing.JLabel etiquetaLadoPaterno;
    private javax.swing.JLabel etiquetaMadre;
    private javax.swing.JLabel etiquetaPadre;
    private javax.swing.JLabel etiquetaPrincipal;
    private javax.swing.JLabel etiquetaTitulo;
    private javax.swing.JPanel panelArbol;
    // End of variables declaration//GEN-END:variables
}
