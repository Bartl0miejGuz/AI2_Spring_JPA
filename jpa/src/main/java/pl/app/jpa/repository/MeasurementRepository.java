package pl.app.jpa.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;
import pl.app.jpa.domain.Location;
import pl.app.jpa.domain.Measurement;

import java.time.LocalDate;

@RepositoryRestResource(path = "measurements")
public interface MeasurementRepository extends JpaRepository<Measurement, Long> {

	Page<Measurement> findByDateGreaterThanEqualAndLocation(
			@Param("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
			@Param("location") Location location,
			Pageable pageable);
}
