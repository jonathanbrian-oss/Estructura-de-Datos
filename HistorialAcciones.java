package Proyecto_E_D;
import java.util.ArrayDeque;
import java.util.Deque;


    public class HistorialAcciones {
        private final Deque<AccionDeshacer> pila = new ArrayDeque<AccionDeshacer>();

        public void registrar(AccionDeshacer accion) { pila.push(accion); }

        public String deshacer() {
            if (pila.isEmpty()) return "No hay acciones para deshacer.";
            AccionDeshacer accion = pila.pop();
            accion.deshacer();
            return "Accion deshecha: " + accion.descripcion();
        }
    }

