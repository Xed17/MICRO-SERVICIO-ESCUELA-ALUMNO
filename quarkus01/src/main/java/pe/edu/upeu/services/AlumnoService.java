package pe.edu.upeu.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import pe.edu.upeu.dtos.AlumnoRequest;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.entities.AlumnoEntity;
import pe.edu.upeu.entities.EscuelaEntity;
import pe.edu.upeu.errors.AlumnoNotFoundException;
import pe.edu.upeu.errors.EscuelaNotFoundException;
import pe.edu.upeu.mappers.AlumnoMapper;
import pe.edu.upeu.repositories.AlumnoRepository;
import pe.edu.upeu.repositories.EscuelaRepository;

import java.util.List;

@ApplicationScoped
public class AlumnoService {

    private final AlumnoRepository alumnoRepository;
    private final EscuelaRepository escuelaRepository;
    private final AlumnoMapper alumnoMapper;

    public AlumnoService(AlumnoRepository alumnoRepository,
                         EscuelaRepository escuelaRepository,
                         AlumnoMapper alumnoMapper) {
        this.alumnoRepository = alumnoRepository;
        this.escuelaRepository = escuelaRepository;
        this.alumnoMapper = alumnoMapper;
    }

    public List<AlumnoResponse> listar() {
        return alumnoRepository.listarTodos()
                .stream()
                .map(alumnoMapper::toResponse)
                .toList();
    }

    public AlumnoResponse obtenerPorId(Long id) {
        AlumnoEntity entity = alumnoRepository.buscarPorId(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));

        return alumnoMapper.toResponse(entity);
    }

    public List<AlumnoResponse> buscarPorEscuela(Long escuelaId) {
        return alumnoRepository.buscarPorEscuela(escuelaId)
                .stream()
                .map(alumnoMapper::toResponse)
                .toList();
    }

    public List<AlumnoResponse> buscarPorNombre(String apellidos) {
        return alumnoRepository.buscarPorNombre(apellidos)
                .stream()
                .map(alumnoMapper::toResponse)
                .toList();
    }

    @Transactional
    public AlumnoResponse registrar(AlumnoRequest request) {
        EscuelaEntity escuela = escuelaRepository.buscarPorId(request.getEscuelaId())
                .orElseThrow(() -> new EscuelaNotFoundException(request.getEscuelaId()));

        AlumnoEntity entity = alumnoMapper.toEntity(request, escuela);
        alumnoRepository.persist(entity);
        return alumnoMapper.toResponse(entity);
    }

    @Transactional
    public AlumnoResponse actualizar(Long id, AlumnoRequest request) {
        AlumnoEntity entity = alumnoRepository.buscarPorId(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));

        EscuelaEntity escuela = escuelaRepository.buscarPorId(request.getEscuelaId())
                .orElseThrow(() -> new EscuelaNotFoundException(request.getEscuelaId()));

        alumnoMapper.updateEntity(entity, request, escuela);
        return alumnoMapper.toResponse(entity);
    }

    @Transactional
    public void eliminar(Long id) {
        AlumnoEntity entity = alumnoRepository.buscarPorId(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));

        alumnoRepository.delete(entity);
    }
}
