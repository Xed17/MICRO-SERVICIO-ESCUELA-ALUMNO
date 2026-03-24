package pe.edu.upeu.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.entities.AlumnoEntity;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class AlumnoRepository implements PanacheRepository<AlumnoEntity> {

    public List<AlumnoEntity> listarTodos() {
        return listAll();
    }

    public Optional<AlumnoEntity> buscarPorId(Long id) {
        return findByIdOptional(id);
    }

    public List<AlumnoEntity> buscarPorNombre(String apellidos) {
        return find("lower(apellidos) like lower(?1)", "%" + apellidos + "%").list();
    }

    public List<AlumnoEntity> buscarPorEscuela(Long escuelaId) {
        return find("escuela.id", escuelaId).list();
    }

    public boolean existePorDni(String dni) {
        return count("dni", dni) > 0;
    }
}
