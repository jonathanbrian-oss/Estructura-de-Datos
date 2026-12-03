package Proyecto_E_D;

public class Medico {
    private final String nombre;
    private final String especialidad;
    private final int distancia;
    private boolean disponible;

    public Medico(String nombre, String especialidad, int distancia, boolean disponible) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.distancia = distancia;
        this.disponible = disponible;
    }

    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public int getDistancia() { return distancia; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return nombre + " - " + especialidad + " - " + distancia + " m - "
                + (disponible ? "Disponible" : "Ocupado");
    }
}



