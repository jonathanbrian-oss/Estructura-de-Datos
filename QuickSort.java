package Proyecto_E_D;
import java.util.Collections;
import java.util.List;


    public class QuickSort implements Ordenamiento {
        public String getNombre() { return "QuickSort"; }

        public void ordenar(List<Paciente> datos) {
            quick(datos, 0, datos.size() - 1);
        }

        private void quick(List<Paciente> datos, int inicio, int fin) {
            if (inicio >= fin) return;
            String pivote = datos.get(fin).getNombre();
            int i = inicio - 1;
            for (int j = inicio; j < fin; j++) {
                if (datos.get(j).getNombre().compareToIgnoreCase(pivote) <= 0) {
                    i++;
                    Collections.swap(datos, i, j);
                }
            }
            Collections.swap(datos, i + 1, fin);
            int p = i + 1;
            quick(datos, inicio, p - 1);
            quick(datos, p + 1, fin);
        }
    }


