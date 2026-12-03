package Proyecto_E_D;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

public class MenuHospital {
    private final HospitalServicio sistema = new HospitalServicio();

    public void iniciar() {
        while (true) {
            String[] opciones = {
                    "Registrar paciente", "Ver pacientes por prioridad",
                    "Buscar expediente", "Inventario de farmacia",
                    "Asignar especialista", "Autocompletar",
                    "Ordenar pacientes", "Deshacer ultima accion", "Salir"
            };
            int op = JOptionPane.showOptionDialog(null,
                    "HEALTH MANAGEMENT MX\nSeleccione una opcion:",
                    "Menu principal", JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[0]);

            switch (op) {
                case 0: registrarPaciente(); break;
                case 1: verPacientes(); break;
                case 2: buscarPaciente(); break;
                case 3: menuFarmacia(); break;
                case 4: asignarEspecialista(); break;
                case 5: autocompletar(); break;
                case 6: ordenarPacientes(); break;
                case 7: JOptionPane.showMessageDialog(null, sistema.deshacer()); break;
                default: return;
            }
        }
    }

    private void registrarPaciente() {
        String expediente = texto("Numero de expediente:");
        if (expediente == null) return;
        String nombre = texto("Nombre completo:");
        if (nombre == null) return;
        String curp = texto("CURP:");
        if (curp == null) return;
        String[] niveles = {"URGENTE", "MODERADO", "PROGRAMADO"};
        int n = JOptionPane.showOptionDialog(null, "Prioridad del paciente:",
                "Clasificacion", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, niveles, niveles[0]);
        if (n < 0) return;
        try {
            sistema.registrarPaciente(new Paciente(expediente, nombre, curp, Prioridad.values()[n]));
            JOptionPane.showMessageDialog(null, "Paciente registrado correctamente.");
        } catch (Exception e) { aviso(e.getMessage()); }
    }

    private void verPacientes() {
        StringBuilder s = new StringBuilder();
        s.append("=== URGENTES ===\n").append(formatear(sistema.urgentes()));
        s.append("\n=== MODERADOS ===\n").append(formatear(sistema.moderados()));
        s.append("\n=== PROGRAMADOS ===\n").append(formatear(sistema.programados()));
        JOptionPane.showMessageDialog(null, s.toString(), "Pacientes", JOptionPane.INFORMATION_MESSAGE);
    }

    private void buscarPaciente() {
        String[] tipo = {"Expediente", "CURP", "Nombre"};
        int t = JOptionPane.showOptionDialog(null, "Tipo de busqueda:",
                "Buscar paciente", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, tipo, tipo[0]);
        if (t < 0) return;
        String dato = texto("Escribe el dato que deseas buscar:");
        if (dato == null) return;
        if (t == 0 || t == 1) {
            Paciente p = t == 0 ? sistema.buscarExpediente(dato) : sistema.buscarCurp(dato);
            JOptionPane.showMessageDialog(null, p == null ? "No se encontro." : p.toString());
        } else {
            JOptionPane.showMessageDialog(null, formatear(sistema.buscarNombre(dato)));
        }
    }

    private void menuFarmacia() {
        String[] opciones = {"Registrar medicamento", "Ver inventario",
                "Actualizar existencias", "Regresar"};
        int op = JOptionPane.showOptionDialog(null, "Modulo de farmacia:",
                "Farmacia", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, opciones, opciones[0]);
        if (op == 0) registrarMedicamento();
        else if (op == 1) JOptionPane.showMessageDialog(null, formatear(sistema.medicamentos()));
        else if (op == 2) actualizarExistencias();
    }

    private void registrarMedicamento() {
        try {
            String clave = texto("Clave:");
            if (clave == null) return;
            String nombre = texto("Nombre:");
            if (nombre == null) return;
            int cantidad = entero("Existencias:");
            if (cantidad < 0) return;
            String ubicacion = texto("Ubicacion:");
            if (ubicacion == null) return;
            String fecha = texto("Caducidad (AAAA-MM-DD):");
            if (fecha == null) return;
            sistema.agregarMedicamento(new Medicamento(clave, nombre, cantidad,
                    ubicacion, LocalDate.parse(fecha)));
            JOptionPane.showMessageDialog(null, "Medicamento agregado.");
        } catch (Exception e) { aviso("Verifica los datos y la fecha. " + e.getMessage()); }
    }

    private void actualizarExistencias() {
        String clave = texto("Clave del medicamento:");
        if (clave == null) return;
        Medicamento m = sistema.buscarMedicamento(clave);
        if (m == null) { aviso("Medicamento no encontrado."); return; }
        int n = entero("Existencias actuales: " + m.getExistencias() + "\nNueva cantidad:");
        if (n < 0) return;
        sistema.cambiarExistencias(m, n);
        JOptionPane.showMessageDialog(null, "Existencias actualizadas.");
    }

    private void asignarEspecialista() {
        String exp = texto("Expediente del paciente:");
        if (exp == null) return;
        Paciente p = sistema.buscarExpediente(exp);
        if (p == null) { aviso("Paciente no encontrado."); return; }
        Object area = JOptionPane.showInputDialog(null, "Selecciona el area:",
                "Especialista", JOptionPane.QUESTION_MESSAGE, null,
                sistema.areas().toArray(), sistema.areas().get(0));
        if (area == null) return;
        Medico m = sistema.asignarMedico(p, area.toString());
        JOptionPane.showMessageDialog(null, m == null
                ? "No hay medicos disponibles en esa area."
                : "Especialista asignado: " + m.getNombre()
                + "\nDistancia: " + m.getDistancia() + " metros.");
    }

    private void autocompletar() {
        String parte = texto("Escribe parte del nombre del paciente:");
        if (parte == null) return;
        List<String> sugerencias = new ArrayList<String>();
        for (Paciente p : sistema.todosPacientes())
            if (p.getNombre().toLowerCase().contains(parte.toLowerCase()))
                sugerencias.add(p.getNombre() + " - " + p.getExpediente());
        if (sugerencias.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay sugerencias.");
        } else {
            JComboBox<String> combo = new JComboBox<String>(sugerencias.toArray(new String[0]));
            JOptionPane.showMessageDialog(null, combo, "Sugerencias", JOptionPane.PLAIN_MESSAGE);
        }
    }

    private void ordenarPacientes() {
        List<Paciente> datos = sistema.todosPacientes();
        if (datos.isEmpty()) { aviso("No hay pacientes registrados."); return; }
        String[] metodos = {"Burbuja", "ShellSort", "QuickSort"};
        int op = JOptionPane.showOptionDialog(null, "Selecciona el algoritmo:",
                "Ordenamiento", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, metodos, metodos[0]);
        if (op < 0) return;

        Ordenamiento algoritmo;
        if (op == 0) algoritmo = new Burbuja();
        else if (op == 1) algoritmo = new ShellSort();
        else algoritmo = new QuickSort();

        JOptionPane.showMessageDialog(null, "Arreglo desordenado:\n" + formatear(datos));
        long inicio = System.nanoTime();
        algoritmo.ordenar(datos);
        long fin = System.nanoTime();
        JOptionPane.showMessageDialog(null, "Metodo: " + algoritmo.getNombre()
                + "\nArreglo ordenado:\n" + formatear(datos)
                + "\nTiempo: " + (fin - inicio) + " ns");
    }

    private String texto(String mensaje) {
        String s = JOptionPane.showInputDialog(null, mensaje);
        if (s == null) return null;
        if (s.trim().isEmpty()) { aviso("El campo no puede estar vacio."); return texto(mensaje); }
        return s.trim();
    }

    private int entero(String mensaje) {
        while (true) {
            String s = JOptionPane.showInputDialog(null, mensaje);
            if (s == null) return -1;
            try {
                int n = Integer.parseInt(s.trim());
                if (n >= 0) return n;
            } catch (NumberFormatException ex) { }
            aviso("Escribe un numero entero mayor o igual a cero.");
        }
    }

    private String formatear(List<?> lista) {
        if (lista.isEmpty()) return "Sin registros.\n";
        StringBuilder b = new StringBuilder();
        for (Object o : lista) b.append(o).append("\n\n");
        return b.toString();
    }
    private void aviso(String m) {
        JOptionPane.showMessageDialog(null, m, "Aviso", JOptionPane.WARNING_MESSAGE);
    }
}