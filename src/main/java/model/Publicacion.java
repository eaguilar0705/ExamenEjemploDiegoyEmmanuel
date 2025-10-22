package model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "Publicacion")
public class Publicacion {

    @Id
    private String id;

    @Column(nullable = false)
    private String nombrePublicacion;

    @Column(nullable = false)
    private String descripcionPublicacion;

    @Column(nullable = false)
    private LocalDate fechaPublicacion;

    public Publicacion() {
        // Genera UUID automáticamente
        this.id = UUID.randomUUID().toString();
    }

    // Constructor con parámetros
    public Publicacion(String nombrePublicacion, String descripcionPublicacion, LocalDate fechaPublicacion) {
        this();
        this.nombrePublicacion = nombrePublicacion;
        this.descripcionPublicacion = descripcionPublicacion;
        this.fechaPublicacion = fechaPublicacion;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombrePublicacion() {
        return nombrePublicacion;
    }

    public void setNombrePublicacion(String nombrePublicacion) {
        this.nombrePublicacion = nombrePublicacion;
    }

    public String getDescripcionPublicacion() {
        return descripcionPublicacion;
    }

    public void setDescripcionPublicacion(String descripcionPublicacion) {
        this.descripcionPublicacion = descripcionPublicacion;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    @Override
    public String toString() {
        return "Publicacion{" +
                "id='" + id + '\'' +
                ", nombrePublicacion='" + nombrePublicacion + '\'' +
                ", descripcionPublicacion='" + descripcionPublicacion + '\'' +
                ", fechaPublicacion=" + fechaPublicacion +
                '}';
    }
}
