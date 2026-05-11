package modelo;

public class TipoHabitacion {
    
    private int idTipo;
    private String nombre;
    private int capacidad;
    private boolean movilidadReducida;

    public TipoHabitacion() {}

    public int getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(int idTipo) {
        this.idTipo = idTipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public boolean isMovilidadReducida() {
        return movilidadReducida;
    }

    public void setMovilidadReducida(boolean movilidadReducida) {
        this.movilidadReducida = movilidadReducida;
    }
}

