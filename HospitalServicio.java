package Proyecto_E_D;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

    public class HospitalServicio {
        private final List<Paciente> urgentes = new ArrayList<Paciente>();
        private final List<Paciente> moderados = new ArrayList<Paciente>();
        private final List<Paciente> programados = new ArrayList<Paciente>();
        private final List<Medicamento> medicamentos = new ArrayList<Medicamento>();
        private final List<Area> areas = new ArrayList<Area>();
        private final HistorialAcciones historial = new HistorialAcciones();

        public HospitalServicio() {
            Area cardio = new Area("Cardiologia");
            cardio.agregarMedico(new Medico("Dra. Ana Ruiz", "Cardiologia", 120, true));
            cardio.agregarMedico(new Medico("Dr. Luis Perez", "Cardiologia", 250, true));
            areas.add(cardio);

            Area pediatria = new Area("Pediatria");
            pediatria.agregarMedico(new Medico("Dra. Elena Cruz", "Pediatria", 90, true));
            areas.add(pediatria);

            Area urgencias = new Area("Urgencias");
            urgencias.agregarMedico(new Medico("Dr. Carlos Vega", "Urgencias", 40, true));
            areas.add(urgencias);

            Area neurologia = new Area("Neurologia");
            neurologia.agregarMedico(new Medico("Dr. Javier Mendoza", "Neurologia", 180, true));
            neurologia.agregarMedico(new Medico("Dra. Valeria Soto", "Neurologia", 220, true));
            areas.add(neurologia);

            Area gastroenterologia = new Area("Gastroenterologia");
            gastroenterologia.agregarMedico(new Medico("Dr. Ricardo Navarro", "Gastroenterologia", 150, true));
            gastroenterologia.agregarMedico(new Medico("Dra. Patricia Morales", "Gastroenterologia", 170, false));
            areas.add(gastroenterologia);

            Area endocrinologia = new Area("Endocrinologia");
            endocrinologia.agregarMedico(new Medico("Dra. Sofia Herrera", "Endocrinologia", 160, true));
            endocrinologia.agregarMedico(new Medico("Dr. Fernando Castillo", "Endocrinologia", 190, true));
            areas.add(endocrinologia);

            Area oncologiaHematologia = new Area("Oncologia Medica y Hematologia");
            oncologiaHematologia.agregarMedico(new Medico("Dr. Miguel Angel Rios", "Oncologia Medica y Hematologia", 300, true));
            oncologiaHematologia.agregarMedico(new Medico("Dra. Carmen Delgado", "Oncologia Medica y Hematologia", 280, true));
            areas.add(oncologiaHematologia);

            Area infectologia = new Area("Infectologia");
            infectologia.agregarMedico(new Medico("Dra. Mariana Guzman", "Infectologia", 140, true));
            infectologia.agregarMedico(new Medico("Dr. Alejandro Ortiz", "Infectologia", 130, false));
            areas.add(infectologia);

            Area traumatologiaOrtopedia = new Area("Traumatologia y Ortopedia");
            traumatologiaOrtopedia.agregarMedico(new Medico("Dr. Eduardo Ramirez", "Traumatologia y Ortopedia", 210, true));
            traumatologiaOrtopedia.agregarMedico(new Medico("Dra. Lucia Vargas", "Traumatologia y Ortopedia", 195, true));
            areas.add(traumatologiaOrtopedia);

            Area ginecologiaObstetricia = new Area("Ginecologia y Obstetricia");
            ginecologiaObstetricia.agregarMedico(new Medico("Dra. Andrea Flores", "Ginecologia y Obstetricia", 175, true));
            ginecologiaObstetricia.agregarMedico(new Medico("Dr. Roberto Silva", "Ginecologia y Obstetricia", 165, true));
            areas.add(ginecologiaObstetricia);

            Area oftalmologia = new Area("Oftalmologia");
            oftalmologia.agregarMedico(new Medico("Dr. Daniel Romero", "Oftalmologia", 145, true));
            oftalmologia.agregarMedico(new Medico("Dra. Fernanda Medina", "Oftalmologia", 155, false));
            areas.add(oftalmologia);

            Area otorrinolaringologia = new Area("Otorrinolaringologia");
            otorrinolaringologia.agregarMedico(new Medico("Dr. Hector Salazar", "Otorrinolaringologia", 150, true));
            otorrinolaringologia.agregarMedico(new Medico("Dra. Paola Dominguez", "Otorrinolaringologia", 160, true));
            areas.add(otorrinolaringologia);

            Area radiologiaImagen = new Area("Radiologia e Imagen");
            radiologiaImagen.agregarMedico(new Medico("Dr. Oscar Mendez", "Radiologia e Imagen", 110, true));
            radiologiaImagen.agregarMedico(new Medico("Dra. Natalia Chavez", "Radiologia e Imagen", 125, true));
            areas.add(radiologiaImagen);

            medicamentos.add(new Medicamento("MED-001", "Paracetamol", 120,
                    "Farmacia A-1", LocalDate.now().plusMonths(12)));
            medicamentos.add(new Medicamento("MED-002", "Ibuprofeno", 75,
                    "Farmacia A-2", LocalDate.now().plusMonths(10)));
        }

        private List<Paciente> lista(Prioridad p) {
            if (p == Prioridad.URGENTE) return urgentes;
            if (p == Prioridad.MODERADO) return moderados;
            return programados;
        }

        public void registrarPaciente(final Paciente p) {
            if (buscarExpediente(p.getExpediente()) != null || buscarCurp(p.getCurp()) != null)
                throw new IllegalArgumentException("El expediente o CURP ya esta registrado.");
            lista(p.getPrioridad()).add(p);
            historial.registrar(new AccionDeshacer() {
                public void deshacer() { lista(p.getPrioridad()).remove(p); }
                public String descripcion() { return "registro de " + p.getNombre(); }
            });
        }

        public List<Paciente> todosPacientes() {
            List<Paciente> todos = new ArrayList<Paciente>();
            todos.addAll(urgentes); todos.addAll(moderados); todos.addAll(programados);
            return todos;
        }
        public List<Paciente> urgentes() { return Collections.unmodifiableList(urgentes); }
        public List<Paciente> moderados() { return Collections.unmodifiableList(moderados); }
        public List<Paciente> programados() { return Collections.unmodifiableList(programados); }

        public Paciente buscarExpediente(String expediente) {
            for (Paciente p : todosPacientes())
                if (p.getExpediente().equalsIgnoreCase(expediente.trim())) return p;
            return null;
        }
        public Paciente buscarCurp(String curp) {
            for (Paciente p : todosPacientes())
                if (p.getCurp().equalsIgnoreCase(curp.trim())) return p;
            return null;
        }
        public List<Paciente> buscarNombre(String nombre) {
            List<Paciente> r = new ArrayList<Paciente>();
            for (Paciente p : todosPacientes())
                if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) r.add(p);
            return r;
        }

        public void agregarMedicamento(final Medicamento m) {
            if (buscarMedicamento(m.getClave()) != null)
                throw new IllegalArgumentException("La clave ya existe.");
            medicamentos.add(m);
            historial.registrar(new AccionDeshacer() {
                public void deshacer() { medicamentos.remove(m); }
                public String descripcion() { return "alta de " + m.getNombre(); }
            });
        }
        public List<Medicamento> medicamentos() { return Collections.unmodifiableList(medicamentos); }
        public Medicamento buscarMedicamento(String clave) {
            for (Medicamento m : medicamentos)
                if (m.getClave().equalsIgnoreCase(clave.trim())) return m;
            return null;
        }
        public void cambiarExistencias(final Medicamento m, final int nuevas) {
            if (nuevas < 0) throw new IllegalArgumentException("Cantidad invalida.");
            final int anterior = m.getExistencias();
            m.setExistencias(nuevas);
            historial.registrar(new AccionDeshacer() {
                public void deshacer() { m.setExistencias(anterior); }
                public String descripcion() { return "cambio de existencias de " + m.getNombre(); }
            });
        }

        public List<Area> areas() { return Collections.unmodifiableList(areas); }
        public Medico asignarMedico(final Paciente p, String nombreArea) {
            Area area = null;
            for (Area a : areas) if (a.getNombre().equals(nombreArea)) area = a;
            if (area == null) return null;
            final Medico m = area.medicoDisponibleMasCercano();
            if (m == null) return null;
            final String anterior = p.getEspecialista();
            m.setDisponible(false);
            p.setEspecialista(m.getNombre());
            historial.registrar(new AccionDeshacer() {
                public void deshacer() { m.setDisponible(true); p.setEspecialista(anterior); }
                public String descripcion() { return "asignacion de " + m.getNombre(); }
            });
            return m;
        }
        public String deshacer() { return historial.deshacer(); }
    }


