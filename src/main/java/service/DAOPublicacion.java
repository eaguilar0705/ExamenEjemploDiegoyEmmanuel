package service;

    import jakarta.persistence.EntityManager;
    import jakarta.persistence.Query;
    import model.Publicacion;
    import java.util.List;

    public class DAOPublicacion implements IDAOPublicacion {

        private EntityManager em;

        public DAOPublicacion() {
            em = EntityManagerAdmin.getInstance();
        }

        @Override
        public void guardar(Publicacion publicacion) {
            em.getTransaction().begin();
            em.persist(publicacion);
            em.getTransaction().commit();
            System.out.println("Publicación guardada correctamente");
        }

        @Override
        public void actualizar(Publicacion publicacion) {
            em.getTransaction().begin();
            em.merge(publicacion);
            em.getTransaction().commit();
            System.out.println("Publicación actualizada correctamente");
        }

        @Override
        public void eliminar(String id) {
            em.getTransaction().begin();
            Publicacion p = em.find(Publicacion.class, id);
            if (p != null) {
                em.remove(p);
                System.out.println("Publicación eliminada correctamente");
            } else {
                System.out.println("No se encontró la publicación con ese ID");
            }
            em.getTransaction().commit();
        }

        @Override
        public Publicacion buscarPorId(String id) {
            return em.find(Publicacion.class, id);
        }

        @Override
        public List<Publicacion> listarTodas() {
            Query q = em.createQuery("SELECT p FROM Publicacion p");
            return q.getResultList();
        }
    }