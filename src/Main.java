import dao.AsistenteDAO;
import dao.DesarrolladorDAO;
import dao.EventoDAO;
import dao.ProyectoDAO;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import modelo.Asistente;
import modelo.Desarrollador;
import modelo.Evento;
import modelo.Proyecto;
import java.sql.Date;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        EventoDAO eventoDAO = new EventoDAO();
        AsistenteDAO asistenteDAO = new AsistenteDAO();


        System.out.println("INSERCIÓN DE UN EVENTO:");
        Evento evento = new Evento("Conferencia Tech Anual", "Sevilla", Date.valueOf("2026-08-20"), 99.99);
        eventoDAO.insertarEvento(evento);

        System.out.println("\nACTUALIZACIÓN DE UN EVENTO:");
        eventoDAO.actualizarEvento(11, new Evento("Simposio Internacional IA", "Sevilla", Date.valueOf("2026-09-10"), 120.0));

        System.out.println("\nEVENTOS CON TOTAL ASISTENTES:");
        System.out.println(eventoDAO.eventosConTotalAsistentes());

        System.out.println("\nASISTENTES DE UN EVENTO:");
        System.out.println(eventoDAO.asistentesDeEvento(1));

        System.out.println("\nEVENTOS CON MÁS DE 2 ASISTENTES:");
        System.out.println(eventoDAO.eventosMas2Asistentes());

        System.out.println("\nTOP 3 EVENTOS CON MÁS INGRESOS:");
        System.out.println(eventoDAO.top3EventosMasIngresos());

        System.out.println("\nEVENTO MÁS CARO POR UBICACIÓN:");
        System.out.println(eventoDAO.eventoMasCaroUbicacion("Madrid"));

        System.out.println("\nBORRADO DE UN EVENTO:");
        eventoDAO.borrarEvento(11);





        System.out.println("\nINSERCIÓN DE UN ASISTENTE:");
        Asistente asistente = new Asistente("Alejandro Gómez", "alejandro.gomez@email.com", 28);
        asistenteDAO.insertarAsistente(asistente);

        System.out.println("\nACTUALIZACIÓN DE CUALQUIER CAMPO DE UN ASISTENTE SALVO SU ID:");
        asistenteDAO.actualizarAsistente(11, new Asistente("Alejandro Gómez", "a.gomez.contacto@email.com", 28));

        System.out.println("\nOBTENER LOS ASISTENTES CON GASTO TOTAL:");
        System.out.println(asistenteDAO.asistentesConGastoTotal());

        System.out.println("\nOBTENER LA MEDIA DE EDAD DE LOS ASISTENTES:");
        System.out.println(asistenteDAO.mediaEdadAsistentes());

        System.out.println("\nOBTENER LOS ASISTENTES QUE NO SE HAN INSCRITO EN NINGÚN EVENTO:");
        System.out.println(asistenteDAO.asistentesSinEventos());

        System.out.println("\nINSCRIBIR A UN ASISTENTE A UN EVENTO SEGÚN SUS IDS EN UNA FECHA DADA POR PARÁMETRO:");
        asistenteDAO.inscribirAsistente(11, 11, "2026-05-01");

        System.out.println("\nELIMINAR LA INSCRIPCIÓN DE UN ASISTENTE DE UN EVENTO SEGÚN SUS IDS:");
        asistenteDAO.eliminarInscripcion(11, 11);

        System.out.println("\nBORRADO DE UN ASISTENTE SEGÚN ID:");
        asistenteDAO.borrarAsistente(11);



        EntityManagerFactory emf = Persistence.createEntityManagerFactory("mibd.odb");
        ProyectoDAO proyectoDAO = new ProyectoDAO(emf);
        DesarrolladorDAO desarrolladorDAO = new DesarrolladorDAO(emf);



        System.out.println("\nINSERCIÓN DE UN PROYECTO:");
        Proyecto p = new Proyecto("Desarrollo Plataforma Web", 50000, "Java", new ArrayList<>());
        proyectoDAO.insertarProyecto(p);

        System.out.println("\nACTUALIZACIÓN DE CUALQUIER CAMPO DE UN PROYECTO SALVO ID:");
        proyectoDAO.actualizarProyecto(1, new Proyecto("Migración Sistema Core", 8000, "Python", new ArrayList<>()));

        System.out.println("\nOBTENER EL NÚMERO DE DESARROLLADORES DE CADA PROYECTO:");
        System.out.println(proyectoDAO.numeroDesarrolladoresPorProyecto());

        System.out.println("\nOBTENER TODOS LOS DESARROLLADORES DE UN PROYECTO EN CONCRETO:");
        System.out.println(proyectoDAO.desarrolladoresProyecto(1));

        System.out.println("\nOBTENER LOS PROYECTOS CON MÁS DE 5 DESARROLLADORES:");
        System.out.println(proyectoDAO.proyectosMas5Desarrolladores());

        System.out.println("\nOBTENER LOS 3 PROYECTOS CON MÁS PRESUPUESTO:");
        System.out.println(proyectoDAO.top3Presupuesto());

        System.out.println("\nOBTENER EL PROYECTO MÁS BARATO POR LENGUAJE:");
        System.out.println(proyectoDAO.proyectoMasBaratoLenguaje("Java"));

        System.out.println("\nBORRADO DE UN PROYECTO SEGÚN SU ID:");
        proyectoDAO.borrarProyecto(1);




        System.out.println("\nINSERCIÓN DE UN DESARROLLADOR:");
        Desarrollador d = new Desarrollador("Laura Martínez", 5, 3000.0, new ArrayList<>());

        System.out.println("\nACTUALIZACIÓN DE CUALQUIER CAMPO DE UN DESARROLLADOR SALVO SU ID, SEGÚN ID:");
        desarrolladorDAO.actualizarDesarrollador(2, new Desarrollador("Carlosh", 2, 800, new ArrayList<>()));

        System.out.println("\nASIGNAR UN DESARROLLADOR A UN PROYECTO SEGÚN SUS IDS:");
        desarrolladorDAO.asignarDesarrollador(2, 2);

        System.out.println("\nELIMINAR LA ASIGNACIÓN DE UN DESARROLLADOR EN UN PROYECTO, SEGÚN SUS IDS:");
        desarrolladorDAO.eliminarAsignacion(2, 2);

        System.out.println("\nOBTENER LOS PROYECTOS DE UN DESARROLLADOR, SEGÚN SU ID:");
        System.out.println(desarrolladorDAO.proyectosDesarrollador(3));

        System.out.println("\nOBTENER LA MEDIA DE AÑOS DE EXPERIENCIA DE TODOS LOS DESARROLLADORES:");
        System.out.println(desarrolladorDAO.mediaExperiencia());

        System.out.println("\nOBTENER LOS DESARROLLADORES SIN PROYECTOS:");
        System.out.println(desarrolladorDAO.desarrolladoresSinProyecto());

        System.out.println("\nBORRADO DE UN DESARROLLADOR SEGÚN SU ID:");
        desarrolladorDAO.borrarDesarrollador(1);

        emf.close();
    }
}