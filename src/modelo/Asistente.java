package modelo;

public class Asistente {

    private int id;
    private String nombre;
    private String email;
    private int edad;
    private double gastoTotal;

    public Asistente() {}

    public Asistente(String nombre, String email, int edad) {
        this.nombre = nombre;
        this.email  = email;
        this.edad   = edad;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getGastoTotal() {
        return gastoTotal;
    }

    public void setGastoTotal(double gastoTotal) {
        this.gastoTotal = gastoTotal;
    }

    @Override
    public String toString() {
        return "Asistente{id=" + id
                + ", nombre='"  + nombre + '\''
                + ", email='"   + email  + '\''
                + ", edad="     + edad
                + ", gastoTotal=" + gastoTotal + "}";
    }
}
