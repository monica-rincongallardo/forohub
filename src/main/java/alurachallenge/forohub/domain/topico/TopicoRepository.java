package alurachallenge.forohub.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    boolean existsByTituloAndMensaje(String titulo, String mensaje);


    @Query("select t from Topico t " +
            "where t.curso.nombre = :nombreCurso " +
            "and year(t.fechaCreacion) = :anio " +
            "and t.activo = true")
    Page<Topico> findByCursoYAnio(String nombreCurso, int anio, Pageable paginacion);

    Page<Topico> findAllByActivoTrue(Pageable paginacion);
}
