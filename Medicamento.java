package Proyecto_E_D;
import java.time.LocalDate;


    public class Medicamento {
        private final String clave;
        private final String nombre;
        private int existencias;
        private final String ubicacion;
        private final LocalDate caducidad;

        public Medicamento(String clave, String nombre, int existencias,
                           String ubicacion, LocalDate caducidad) {
            if (clave == null || clave.trim().isEmpty()
                    || nombre == null || nombre.trim().isEmpty()
                    || existencias < 0 || ubicacion == null || ubicacion.trim().isEmpty()
                    || caducidad == null) {
                throw new IllegalArgumentException("Datos del medicamento no validos.");
            }
            this.clave = clave.trim();
            this.nombre = nombre.trim();
            this.existencias = existencias;
            this.ubicacion = ubicacion.trim();
            this.caducidad = caducidad;
        }

        public String getClave() { return clave; }
        public String getNombre() { return nombre; }
        public int getExistencias() { return existencias; }
        public String getUbicacion() { return ubicacion; }
        public LocalDate getCaducidad() { return caducidad; }
        public void setExistencias(int n) {
            if (n < 0) throw new IllegalArgumentException("Las existencias no pueden ser negativas.");
            existencias = n;
        }

        @Override
        public String toString() {
            return clave + " | " + nombre + " | Existencias: " + existencias
                    + " | Ubicacion: " + ubicacion + " | Caducidad: " + caducidad;
        }
    }



