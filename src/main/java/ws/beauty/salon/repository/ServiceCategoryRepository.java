package ws.beauty.salon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ws.beauty.salon.model.ServiceCategory;

import java.util.List;
import java.util.Optional;

public interface ServiceCategoryRepository extends JpaRepository<ServiceCategory, Integer> {

    // Buscar categoría por nombre exacto (case-insensitive)
    @Query(value = "SELECT * FROM service_categories WHERE LOWER(category_name) = LOWER(:name);", nativeQuery = true)
    Optional<ServiceCategory> findByCategoryName(@Param("name") String name);

    // Buscar categorías por nombre que contenga un texto
    @Query(value = """
            SELECT * FROM service_categories 
            WHERE LOWER(category_name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            ORDER BY category_name;
            """,
            nativeQuery = true)
    List<ServiceCategory> searchByCategoryName(@Param("keyword") String keyword);
}
