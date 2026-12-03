package Proyecto_E_D;
import java.util.Collections;
import java.util.List;


    public class Burbuja implements Ordenamiento {
        public String getNombre() { return "Burbuja"; }

        public void ordenar(List<Paciente> datos) {
            for (int i = 0; i < datos.size() - 1; i++) {
                for (int j = 0; j < datos.size() - 1 - i; j++) {
                    if (datos.get(j).getNombre().compareToIgnoreCase(datos.get(j + 1).getNombre()) > 0) {
                        Collections.swap(datos, j, j + 1);
                    }
                }
            }
        }
    }



