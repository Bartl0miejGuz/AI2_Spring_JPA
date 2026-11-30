package pl.app.jpa.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

@Entity
public class Measurement {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "location_id", nullable = false)
	private Location location;

	@Column(name = "measurement_date", nullable = false)
	private LocalDate date;

	@Column(nullable = false, precision = 3, scale = 0)
	private BigDecimal celsius;

	public Long getId() {
		return id;
	}

	public Location getLocation() {
		return location;
	}

	public void setLocation(Location location) {
		Objects.requireNonNull(location, "location");
		if (this.location == location) {
			return;
		}
		if (this.location != null) {
			this.location.removeMeasurement(this);
		}
		this.location = location;
		location.addMeasurement(this);
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public BigDecimal getCelsius() {
		return celsius;
	}

	public void setCelsius(BigDecimal celsius) {
		this.celsius = celsius;
	}
}
