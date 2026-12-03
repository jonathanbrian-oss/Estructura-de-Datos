package Proyecto_E_D;
import java.util.List;


    public class ShellSort implements Ordenamiento {
        public String getNombre() { return "ShellSort"; }

        public void ordenar(List<Paciente> datos) {
            for (int salto = datos.size() / 2; salto > 0; salto /= 2) {
                for (int i = salto; i < datos.size(); i++) {
                    Paciente temporal = datos.get(i);
                    int j = i;
                    while (j >= salto && datos.get(j - salto).getNombre()
                            .compareToIgnoreCase(temporal.getNombre()) > 0) {
                        datos.set(j, datos.get(j - salto));
                        j -= salto;
                    }
                    datos.set(j, temporal);
                }
            }
        }
    }


