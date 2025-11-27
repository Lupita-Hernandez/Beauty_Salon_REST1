package ws.beauty.salon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ws.beauty.salon.model.Client;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Integer> {

    // Buscar cliente por email (único)
    @Query(value = "SELECT * FROM clients WHERE LOWER(email) = LOWER(:email);", nativeQuery = true)
    Optional<Client> findByEmail(@Param("email") String email);

    // Buscar clientes por nombre o apellido (contiene, case-insensitive)
    @Query(value = """
            SELECT * FROM clients 
            WHERE LOWER(first_name) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(last_name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            ORDER BY last_name, first_name;
            """,
            nativeQuery = true)
    List<Client> searchByName(@Param("keyword") String keyword);

    // Buscar clientes registrados en un rango de fechas
    @Query(value = """
            SELECT * FROM clients 
            WHERE registration_date BETWEEN :startDate AND :endDate
            ORDER BY registration_date DESC;
            """,
            nativeQuery = true)
    List<Client> findByRegistrationDateRange(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );
}
