package service;

import model.Publicacion;
import java.util.List;

public interface IDAOPublicacion {
    void guardar(Publicacion publicacion);
    void actualizar(Publicacion publicacion);
    void eliminar(String id);
    Publicacion buscarPorId(String id);
    List<Publicacion> listarTodas();
}
