package modelo;

public class usuario {
    private int id;
    private String nombre;
    private String usuario;
    private String correo;
    private String contrasenia;
    private String puesto;
    private int reservasRealizadas;

    public usuario() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasenia() { return contrasenia; }
    public void setContrasenia(String contrasenia) { this.contrasenia = contrasenia; }

    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }

    public int getReservasRealizadas() { return reservasRealizadas; }
    public void setReservasRealizadas(int reservasRealizadas) { this.reservasRealizadas = reservasRealizadas; }
}