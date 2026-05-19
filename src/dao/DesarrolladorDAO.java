package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import modelo.Desarrollador;
import modelo.Proyecto;

import java.util.List;

public class DesarrolladorDAO {
    private EntityManagerFactory emf;
    public DesarrolladorDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertarDesarrollador(Desarrollador d) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(d);
        em.getTransaction().commit();
        em.close();
    }

    public void actualizarDesarrollador(int id, Desarrollador nuevo) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Desarrollador d = em.find(Desarrollador.class, id);
        if (d != null) {
            d.setNombre(nuevo.getNombre());
            d.setAnyosExperiencia(nuevo.getAnyosExperiencia());
            d.setSalario(nuevo.getSalario());
        }
        em.getTransaction().commit();
        em.close();
    }


    public void borrarDesarrollador(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Desarrollador d = em.find(Desarrollador.class, id);
        if (d != null) {
            em.remove(d);
        }
        em.getTransaction().commit();
        em.close();
    }


    public void asignarDesarrollador(int idDesarrollador, int idProyecto) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Desarrollador d = em.find(Desarrollador.class, idDesarrollador);
        Proyecto p = em.find(Proyecto.class, idProyecto);
        if (d != null && p != null) {
            if (d.getProyectos() != null) {
                d.getProyectos().add(p);
            }
            if (p.getDesarrolladores() != null) {
                p.getDesarrolladores().add(d);
            }
        }
        em.getTransaction().commit();
        em.close();
    }


    public void eliminarAsignacion(int idDesarrollador, int idProyecto) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Desarrollador d = em.find(Desarrollador.class, idDesarrollador);
        Proyecto p = em.find(Proyecto.class, idProyecto);
        if (d != null && p != null) {
            if (d.getProyectos() != null) {
                d.getProyectos().remove(p);
            }
            if (p.getDesarrolladores() != null) {
                p.getDesarrolladores().remove(d);
            }
        }
        em.getTransaction().commit();
        em.close();
    }


    public List<Proyecto> proyectosDesarrollador(int id) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Proyecto> q = em.createQuery(
                "SELECT p FROM Desarrollador d " +
                        "JOIN d.proyectos p " +
                        "WHERE d.id = :id",
                Proyecto.class
        );
        q.setParameter("id", id);
        List<Proyecto> lista = q.getResultList();
        em.close();
        return lista;
    }


    public double mediaExperiencia() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Double> q = em.createQuery(
                "SELECT AVG(d.anyosExperiencia) " +
                        "FROM Desarrollador d",
                Double.class
        );
        double media = q.getSingleResult();
        em.close();
        return media;
    }


    public List<Desarrollador> desarrolladoresSinProyecto() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Desarrollador> q = em.createQuery(
                "SELECT d FROM Desarrollador d " +
                        "WHERE d.proyectos IS EMPTY",
                Desarrollador.class
        );
        List<Desarrollador> lista = q.getResultList();
        em.close();
        return lista;
    }
}