package pl.app.jpa.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import pl.app.jpa.domain.Location;

import java.util.Optional;

@RepositoryRestResource(path = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {

	Page<Location> findByCountryIgnoreCase(@Param("country") String country, Pageable pageable);

	Optional<Location> findFirstByCityIgnoreCaseOrderByIdAsc(@Param("city") String city);
}
