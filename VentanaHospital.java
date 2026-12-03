package Proyecto_E_D;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class VentanaHospital {
    private JPanel panelPrincipal;
    private JTabbedPane pestanasHospital;
    private JTextField txtExpediente;
    private JTextField txtCurp;
    private JTextField txtNombre;
    private JComboBox<Prioridad> cmbPrioridad;
    private JButton btnRegistrar;
    private JButton btnLimpiar;
    private JButton btnDeshacer;
    private JTextField txtBuscar;
    private JButton btnBuscar;
    private JComboBox<String> cmbFiltroPrioridad;
    private JButton btnOrdenar;
    private JComboBox<String> cmbAreaEspecialista;
    private JButton btnAsignarEspecialista;
    private JButton btnAutocompletar;
    private JButton btnSalir;
    private JTable tablaPacientes;
    private JTextField txtClaveMed;
    private JTextField txtNombreMed;
    private JTextField txtCantidadMed;
    private JTextField txtUbicacionMed;
    private JButton btnAgregarMed;
    private JButton btnActualizarMed;
    private JTable tablaMedicamentos;
    private JLabel LIcono;
    private final HospitalServicio servicio;
    private final DefaultTableModel modeloPacientes;
    private final DefaultTableModel modeloMedicamentos;
    private final List<Medicamento> inventarioLocal = new ArrayList<>();
    private final AtomicInteger contadorDemo = new AtomicInteger(101);

    public VentanaHospital(HospitalServicio servicio) {
        this.servicio = servicio;

        ImageIcon img = new ImageIcon(getClass().getResource("img.jpg"));
        LIcono.setIcon(new ImageIcon(img.getImage().getScaledInstance(160,85, Image.SCALE_SMOOTH)));

        modeloPacientes = new DefaultTableModel(
                new Object[]{"Expediente", "CURP", "Nombre", "Prioridad", "Especialista"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaPacientes.setModel(modeloPacientes);

        tablaPacientes.setPreferredScrollableViewportSize(new java.awt.Dimension(600, 170));
        if (tablaPacientes.getParent() instanceof JViewport) {
            ((JViewport) tablaPacientes.getParent()).setPreferredSize(new java.awt.Dimension(600, 170));
        }

        modeloMedicamentos = new DefaultTableModel(
                new Object[]{"Clave", "Nombre", "Existencias", "Ubicación", "Caducidad"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaMedicamentos.setModel(modeloMedicamentos);

        tablaMedicamentos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int fila = tablaMedicamentos.getSelectedRow();
                if (fila >= 0) {
                    txtClaveMed.setText(String.valueOf(modeloMedicamentos.getValueAt(fila, 0)));
                    txtNombreMed.setText(String.valueOf(modeloMedicamentos.getValueAt(fila, 1)));
                    txtCantidadMed.setText(String.valueOf(modeloMedicamentos.getValueAt(fila, 2)));
                    txtUbicacionMed.setText(String.valueOf(modeloMedicamentos.getValueAt(fila, 3)));
                }
            }
        });

        inicializarCombos();
        refrescarTodo();
        configurarEventos();
    }

    public JPanel getPanelPrincipal() {
        return panelPrincipal;
    }

    private void inicializarCombos() {
        cmbPrioridad.setModel(new DefaultComboBoxModel<>(Prioridad.values()));

        DefaultComboBoxModel<String> filtroModel = new DefaultComboBoxModel<>();
        filtroModel.addElement("TODAS");
        for (Prioridad p : Prioridad.values()) {
            filtroModel.addElement(p.name());
        }
        cmbFiltroPrioridad.setModel(filtroModel);

        cmbAreaEspecialista.setModel(new DefaultComboBoxModel<>(
                new String[]{"Cardiologia",
                        "Pediatria",
                        "Urgencias, ",
                        "Neurologia",
                        "Gastroenterologia",
                        "Endocrinologia",
                        "Oncologia Medica y Hematologia",
                        "Infectologia",
                        "Traumatologia y Ortopedia",
                        "Ginecologia y Obstetricia",
                        "Oftalmologia",
                        "Otorrinolaringologia",
                        "Radiologia e Imagen"
                }
        ));
    }

    private void configurarEventos() {
        btnRegistrar.addActionListener(e -> registrarPaciente());
        btnLimpiar.addActionListener(e -> limpiarCamposPaciente());
        cmbFiltroPrioridad.addActionListener(e -> filtrarPorPrioridad());
        btnBuscar.addActionListener(e -> buscarExpedienteOCurp());
        btnAsignarEspecialista.addActionListener(e -> asignarEspecialista());
        btnAutocompletar.addActionListener(e -> autocompletarPaciente());
        btnOrdenar.addActionListener(e -> ordenarPacientes());
        btnDeshacer.addActionListener(e -> deshacerUltimaAccion());
        btnSalir.addActionListener(e -> salirAplicacion());

        btnAgregarMed.addActionListener(e -> agregarMedicamento());
        btnActualizarMed.addActionListener(e -> actualizarExistenciasMedicamento());
    }


    private void registrarPaciente() {
        try {
            String expediente = txtExpediente.getText().trim().toUpperCase();
            String curp = txtCurp.getText().trim().toUpperCase();
            String nombre = txtNombre.getText().trim();
            Prioridad prioridad = (Prioridad) cmbPrioridad.getSelectedItem();

            if (expediente.isEmpty() || curp.isEmpty() || nombre.isEmpty() || prioridad == null) {
                throw new IllegalArgumentException("Todos los campos del paciente son obligatorios.");
            }
            if (!expediente.matches("^[A-Z0-9-]+$")) {
                throw new IllegalArgumentException("El expediente solo permite letras, números y guion.");
            }
            if (!curp.matches("^[A-Z0-9]{18}$")) {
                throw new IllegalArgumentException("La CURP debe tener exactamente 18 caracteres alfanuméricos.");
            }
            if (!nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ\\s]+$")) {
                throw new IllegalArgumentException("El nombre solo permite letras y espacios.");
            }

            Paciente paciente = new Paciente(expediente, curp, nombre, prioridad);
            servicio.registrarPaciente(paciente);

            refrescarTodo();
            limpiarCamposPaciente();
            JOptionPane.showMessageDialog(panelPrincipal, "Paciente registrado correctamente.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    panelPrincipal,
                    ex.getMessage(),
                    "Validación de datos",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    panelPrincipal,
                    "Error al registrar paciente: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void filtrarPorPrioridad() {
        String seleccion = (String) cmbFiltroPrioridad.getSelectedItem();
        List<Paciente> todos = servicio.todosPacientes();
        if (seleccion == null || "TODAS".equals(seleccion)) {
            cargarTablaPacientes(todos);
            return;
        }
        Prioridad prioridad = Prioridad.valueOf(seleccion);
        List<Paciente> filtrados = new ArrayList<>();
        for (Paciente p : todos) {
            if (p.getPrioridad() == prioridad) {
                filtrados.add(p);
            }
        }
        cargarTablaPacientes(filtrados);
    }

    private void buscarExpedienteOCurp() {
        try {
            String consulta = txtBuscar.getText().trim();
            if (consulta.isEmpty()) {
                filtrarPorPrioridad();
                return;
            }

            Paciente porExpediente = servicio.buscarExpediente(consulta);
            if (porExpediente != null) {
                cargarTablaPacientes(List.of(porExpediente));
                return;
            }

            Paciente porCurp = servicio.buscarCurp(consulta);
            if (porCurp != null) {
                cargarTablaPacientes(List.of(porCurp));
                return;
            }

            List<Paciente> porNombre = servicio.buscarNombre(consulta);
            if (!porNombre.isEmpty()) {
                cargarTablaPacientes(porNombre);
                return;
            }

            cargarTablaPacientes(List.of());
            JOptionPane.showMessageDialog(
                    panelPrincipal,
                    "No se encontraron registros para: " + consulta,
                    "Sin resultados",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(panelPrincipal, "Error en búsqueda: " + ex.getMessage());
        }
    }

    private void agregarMedicamento() {
        try {
            String clave = txtClaveMed.getText().trim().toUpperCase();
            String nombre = txtNombreMed.getText().trim();
            String cantidadTexto = txtCantidadMed.getText().trim();
            String ubicacion = txtUbicacionMed.getText().trim();

            if (clave.isEmpty() || nombre.isEmpty() || cantidadTexto.isEmpty() || ubicacion.isEmpty()) {
                throw new IllegalArgumentException("Completa clave, nombre, existencias y ubicación.");
            }
            if (!clave.matches("^[A-Z0-9-]+$")) {
                throw new IllegalArgumentException("La clave del medicamento solo permite letras, números y guion.");
            }
            if (!nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ0-9\\s.-]+$")) {
                throw new IllegalArgumentException("El nombre del medicamento contiene caracteres inválidos.");
            }

            int existencias = Integer.parseInt(cantidadTexto);
            if (existencias < 0) {
                throw new IllegalArgumentException("Las existencias no pueden ser negativas.");
            }

            Medicamento med = new Medicamento(clave, nombre, existencias, ubicacion, LocalDate.now().plusMonths(12));
            servicio.agregarMedicamento(med);
            if (!inventarioLocal.contains(med)) {
                inventarioLocal.add(med);
            }

            cargarTablaMedicamentos(inventarioLocal);
            txtClaveMed.setText("");
            txtNombreMed.setText("");
            txtCantidadMed.setText("");
            txtUbicacionMed.setText("");
            JOptionPane.showMessageDialog(panelPrincipal, "Medicamento agregado al inventario.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    panelPrincipal,
                    "Las existencias deben ser un número entero válido.",
                    "Caracteres inválidos",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    panelPrincipal,
                    ex.getMessage(),
                    "Validación de inventario",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void actualizarExistenciasMedicamento() {
        try {
            String clave = txtClaveMed.getText().trim();
            String cantidadTexto = txtCantidadMed.getText().trim();

            if (clave.isEmpty() || cantidadTexto.isEmpty()) {
                throw new IllegalArgumentException("Escribe la clave del medicamento y las nuevas existencias.");
            }

            Medicamento med = servicio.buscarMedicamento(clave);
            if (med == null) {
                throw new IllegalArgumentException("No existe un medicamento con la clave: " + clave);
            }

            int nuevasExistencias = Integer.parseInt(cantidadTexto);
            servicio.cambiarExistencias(med, nuevasExistencias);
            if (!inventarioLocal.contains(med)) {
                inventarioLocal.add(med);
            }

            cargarTablaMedicamentos(inventarioLocal);
            JOptionPane.showMessageDialog(panelPrincipal, "Existencias actualizadas.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    panelPrincipal,
                    "Ingresa un número entero válido en existencias.",
                    "Caracteres inválidos",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    panelPrincipal,
                    ex.getMessage(),
                    "Error de inventario",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void asignarEspecialista() {
        try {
            int fila = tablaPacientes.getSelectedRow();
            if (fila < 0) {
                throw new IllegalArgumentException("Selecciona un paciente de la tabla primero.");
            }

            String expediente = String.valueOf(modeloPacientes.getValueAt(fila, 0));
            Paciente paciente = servicio.buscarExpediente(expediente);
            if (paciente == null) {
                throw new IllegalArgumentException("No se encontró el paciente seleccionado.");
            }

            String areaSeleccionada = (String) cmbAreaEspecialista.getSelectedItem();
            if (areaSeleccionada == null || areaSeleccionada.isBlank()) {
                throw new IllegalArgumentException("Selecciona un área médica.");
            }

            Medico medico = servicio.asignarMedico(paciente, areaSeleccionada);
            refrescarTodo();
            JOptionPane.showMessageDialog(
                    panelPrincipal,
                    "Asignado " + medico.getNombre() + " (" + areaSeleccionada + ") a " + paciente.getNombre()
            );
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    panelPrincipal,
                    ex.getMessage(),
                    "Asignación no realizada",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void autocompletarPaciente() {
        int num;
        String expediente;
        String curp;

        do {
            num = contadorDemo.getAndIncrement();
            expediente = "EXP-" + num;
            curp = "CURP" + String.format("%014d", num);
        } while (servicio.buscarExpediente(expediente) != null || servicio.buscarCurp(curp) != null);

        txtExpediente.setText(expediente);
        txtCurp.setText(curp);
        txtNombre.setText("Paciente Prueba ");
        cmbPrioridad.setSelectedItem(Prioridad.MODERADO);
    }

    private void ordenarPacientes() {
        List<Paciente> copia = new ArrayList<>(servicio.todosPacientes());
        new Burbuja().ordenar(copia);
        cargarTablaPacientes(copia);
    }

    private void deshacerUltimaAccion() {
        servicio.deshacer();
        refrescarTodo();
    }

    private void salirAplicacion() {
        int opcion = JOptionPane.showConfirmDialog(
                panelPrincipal,
                "¿Deseas salir del sistema hospitalario?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION
        );
        if (opcion == JOptionPane.YES_OPTION) {
            Window ventana = SwingUtilities.getWindowAncestor(panelPrincipal);
            if (ventana != null) {
                ventana.dispose();
            } else {
                System.exit(0);
            }
        }
    }

    private void refrescarTodo() {
        filtrarPorPrioridad();
        cargarTablaMedicamentos(inventarioLocal);
    }

    private void cargarTablaPacientes(List<Paciente> pacientes) {
        modeloPacientes.setRowCount(0);
        for (Paciente p : pacientes) {
            modeloPacientes.addRow(new Object[]{
                    p.getExpediente(),
                    p.getCurp(),
                    p.getNombre(),
                    p.getPrioridad(),
                    p.getEspecialista() != null ? p.getEspecialista() : "Sin asignar"
            });
        }
    }

    private void cargarTablaMedicamentos(List<Medicamento> medicamentos) {
        modeloMedicamentos.setRowCount(0);
        for (Medicamento m : medicamentos) {
            modeloMedicamentos.addRow(new Object[]{
                    m.getClave(),
                    m.getNombre(),
                    m.getExistencias(),
                    m.getUbicacion(),
                    m.getCaducidad()
            });
        }
    }

    private void limpiarCamposPaciente() {
        txtExpediente.setText("");
        txtCurp.setText("");
        txtNombre.setText("");
        if (cmbPrioridad.getItemCount() > 0) {
            cmbPrioridad.setSelectedIndex(0);
        }
        txtExpediente.requestFocus();
    }
}