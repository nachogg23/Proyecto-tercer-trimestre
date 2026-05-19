package modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "desarrolladores")
public class Desarrollador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private int anyosExperiencia;
    private double salario;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "desarrollador_proyecto",
            joinColumns = @JoinColumn(name = "desarrollador_id"),
            inverseJoinColumns = @JoinColumn(name = "proyecto_id")
    )
    private List<Proyecto> proyectos = new ArrayList<>();

    public Desarrollador() {}

    public Desarrollador(String nombre, int anyosExperiencia, double salario,  List<Proyecto> proyectos) {
        this.nombre = nombre;
        this.anyosExperiencia = anyosExperiencia;
        this.salario = salario;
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

    public int getAnyosExperiencia() {
        return anyosExperiencia;
    }

    public void setAnyosExperiencia(int anyosExperiencia) {
        this.anyosExperiencia = anyosExperiencia;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public List<Proyecto> getProyectos() {
        return proyectos;
    }

    public void setProyectos(List<Proyecto> proyectos) {
        this.proyectos = proyectos;
    }

    @Override
    public String toString() {
        return "Desarrollador [id=" + id + ", nombre=" + nombre + ", experiencia=" + anyosExperiencia + ", salario=" + salario + "]";
    }
}