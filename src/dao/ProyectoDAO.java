package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import modelo.Desarrollador;
import modelo.Proyecto;
import java.util.List;

public class ProyectoDAO {
    private EntityManagerFactory emf;

    public ProyectoDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }


    public void insertarProyecto(Proyecto p) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
        em.close();
    }


    public void actualizarProyecto(int id, Proyecto nuevo) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Proyecto p = em.find(Proyecto.class, id);
        if (p != null) {
            p.setNombre(nuevo.getNombre());
            p.setPresupuesto(nuevo.getPresupuesto());
            p.setLenguajePrincipal(nuevo.getLenguajePrincipal());
        }
        em.getTransaction().commit();
        em.close();
    }


    public void borrarProyecto(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Proyecto p = em.find(Proyecto.class, id);
        if (p != null) {
            em.remove(p);
        }
        em.getTransaction().commit();
        em.close();
    }


    public List<Object[]> numeroDesarrolladoresPorProyecto() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Object[]> q = em.createQuery(
                "SELECT p.nombre, SIZE(p.desarrolladores) FROM Proyecto p",
                Object[].class
        );
        List<Object[]> lista = q.getResultList();
        em.close();
        return lista;
    }


    public List<Desarrollador> desarrolladoresProyecto(int id) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Desarrollador> q = em.createQuery(
                "SELECT d FROM Proyecto p JOIN p.desarrolladores d WHERE p.id = :id",
                Desarrollador.class
        );
        q.setParameter("id", id);
        List<Desarrollador> lista = q.getResultList();
        em.close();
        return lista;
    }


    public List<Proyecto> proyectosMas5Desarrolladores() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Proyecto> q = em.createQuery(
                "SELECT p FROM Proyecto p WHERE SIZE(p.desarrolladores) > 5",
                Proyecto.class
        );
        List<Proyecto> lista = q.getResultList();
        em.close();
        return lista;
    }


    public List<Proyecto> top3Presupuesto() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Proyecto> q = em.createQuery(
                "SELECT p FROM Proyecto p ORDER BY p.presupuesto DESC",
                Proyecto.class
        );
        q.setMaxResults(3);
        List<Proyecto> lista = q.getResultList();
        em.close();
        return lista;
    }


    public Proyecto proyectoMasBaratoLenguaje(String lenguaje) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Proyecto> q = em.createQuery(
                "SELECT p FROM Proyecto p WHERE p.lenguajePrincipal = :lenguaje ORDER BY p.presupuesto ASC",
                Proyecto.class
        );
        q.setParameter("lenguaje", lenguaje);
        q.setMaxResults(1);
        List<Proyecto> lista = q.getResultList();
        em.close();
        return lista.isEmpty() ? null : lista.get(0);
    }
}