package Proyecto_E_D;

    public class Paciente {
        private final String expediente;
        private final String nombre;
        private final String curp;
        private final Prioridad prioridad;
        private String especialista;

        public Paciente(String expediente, String curp, String nombre, Prioridad prioridad) {
            if (vacio(expediente) || vacio(curp) || vacio(nombre) || prioridad == null) {
                throw new IllegalArgumentException("Todos los datos del paciente son obligatorios.");
            }
            this.expediente = expediente.trim();
            this.curp = curp.trim().toUpperCase();
            this.nombre = nombre.trim();
            this.prioridad = prioridad;
            this.especialista = "Sin asignar";
        }

        private boolean vacio(String s) { return s == null || s.trim().isEmpty(); }
        public String getExpediente() { return expediente; }
        public String getNombre() { return nombre; }
        public String getCurp() { return curp; }
        public Prioridad getPrioridad() { return prioridad; }
        public String getEspecialista() { return especialista; }
        public void setEspecialista(String especialista) {
            this.especialista = especialista == null ? "Sin asignar" : especialista;
        }

        @Override
        public String toString() {
            return "Expediente: " + expediente + "\nNombre: " + nombre
                    + "\nCURP: " + curp + "\nPrioridad: " + prioridad
                    + "\nEspecialista: " + especialista;
        }
    }


