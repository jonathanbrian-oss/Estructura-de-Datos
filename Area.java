package Proyecto_E_D;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;


    public class Area {
        private final String nombre;
        private final List<Medico> medicos = new ArrayList<Medico>();

        public Area(String nombre) { this.nombre = nombre; }
        public String getNombre() { return nombre; }
        public void agregarMedico(Medico medico) { medicos.add(medico); }
        public List<Medico> getMedicos() { return Collections.unmodifiableList(medicos); }

        public Medico medicoDisponibleMasCercano() {
            Medico mejor = null;
            for (Medico m : medicos) {
                if (m.isDisponible() && (mejor == null || m.getDistancia() < mejor.getDistancia())) {
                    mejor = m;
                }
            }
            return mejor;
        }

        @Override
        public String toString() { return nombre; }
    }


