package ws.beauty.salon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ws.beauty.salon.model.Appointment;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

    // Buscar citas por ID de cliente
    @Query(
        value = "SELECT * FROM appointments " +
                "WHERE id_client = :idClient " +
                "ORDER BY appointment_datetime DESC;",
        nativeQuery = true
    )
    List<Appointment> findByClientId(@Param("idClient") Integer idClient);

    // Buscar citas por ID de estilista
    @Query(
        value = "SELECT * FROM appointments " +
                "WHERE id_stylist = :idStylist " +
                "ORDER BY appointment_datetime DESC;",
        nativeQuery = true
    )
    List<Appointment> findByStylistId(@Param("idStylist") Integer idStylist);

    // Buscar citas por estado (pending, completed, canceled)
    @Query(
        value = "SELECT * FROM appointments " +
                "WHERE LOWER(status) = LOWER(:status) " +
                "ORDER BY appointment_datetime DESC;",
        nativeQuery = true
    )
    List<Appointment> findByStatus(@Param("status") String status);

    // Buscar citas dentro de un rango de fechas
    @Query(
        value = "SELECT * FROM appointments " +
                "WHERE appointment_datetime BETWEEN :startDate AND :endDate " +
                "ORDER BY appointment_datetime ASC;",
        nativeQuery = true
    )
    List<Appointment> findByDateRange(
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
}

