import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;

public class SmartBuildDashboard extends JFrame {

    private JTextField txtProyecto, txtAvance, txtResponsable;
    private JTable tablaProyectos;
    private DefaultTableModel modeloTabla;

    public SmartBuildDashboard() {
        setTitle("SmartBuild S.A.C. - Panel de Proyectos");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Encabezado
        JLabel titulo = new JLabel("📊 Panel de Registro de Avances", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(titulo, BorderLayout.NORTH);

        // Panel de formulario
        JPanel panelFormulario = new JPanel(new GridLayout(4, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel lblProyecto = new JLabel("Nombre del Proyecto:");
        txtProyecto = new JTextField();

        JLabel lblAvance = new JLabel("Avance (%):");
        txtAvance = new JTextField();

        JLabel lblResponsable = new JLabel("Responsable:");
        txtResponsable = new JTextField();

        JButton btnAgregar = new JButton("Agregar Registro");
        btnAgregar.setBackground(new Color(46, 125, 50));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFocusPainted(false);

        // Acción del botón
        btnAgregar.addActionListener((ActionEvent e) -> agregarRegistro());

        panelFormulario.add(lblProyecto);
        panelFormulario.add(txtProyecto);
        panelFormulario.add(lblAvance);
        panelFormulario.add(txtAvance);
        panelFormulario.add(lblResponsable);
        panelFormulario.add(txtResponsable);
        panelFormulario.add(new JLabel());
        panelFormulario.add(btnAgregar);

        add(panelFormulario, BorderLayout.CENTER);

        // Tabla de registros
        modeloTabla = new DefaultTableModel(new Object[]{"Proyecto", "Avance (%)", "Responsable"}, 0);
        tablaProyectos = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaProyectos);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registros de Avances"));

        add(scrollPane, BorderLayout.SOUTH);
    }

    private void agregarRegistro() {
        String proyecto = txtProyecto.getText();
        String avance = txtAvance.getText();
        String responsable = txtResponsable.getText();

        if (proyecto.isEmpty() || avance.isEmpty() || responsable.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        modeloTabla.addRow(new Object[]{proyecto, avance, responsable});
        txtProyecto.setText("");
        txtAvance.setText("");
        txtResponsable.setText("");
        JOptionPane.showMessageDialog(this, "✅ Proyecto registrado correctamente.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SmartBuildDashboard().setVisible(true));
    }
}
