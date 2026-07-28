package com.likelion.hackatonbe.domain.environment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(
        name = "environment_observation",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_environment_grid_observed",
                columnNames = {"grid_x", "grid_y", "observed_at"}
        ),
        indexes = @Index(name = "idx_environment_grid_time", columnList = "grid_x,grid_y,observed_at")
)
public class EnvironmentObservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "grid_x", nullable = false)
    private Integer gridX;

    @Column(name = "grid_y", nullable = false)
    private Integer gridY;

    @Column(name = "district_label", nullable = false, length = 80)
    private String districtLabel;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal temperature;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal humidity;

    @Column(name = "pm25", precision = 7, scale = 2)
    private BigDecimal pm25;

    @Column(name = "observed_at", nullable = false)
    private Instant observedAt;

    @Column(name = "fetched_at", nullable = false)
    private Instant fetchedAt;

    protected EnvironmentObservation() {
    }

    public EnvironmentObservation(
            Integer gridX,
            Integer gridY,
            String districtLabel,
            BigDecimal temperature,
            BigDecimal humidity,
            BigDecimal pm25,
            Instant observedAt,
            Instant fetchedAt
    ) {
        this.gridX = gridX;
        this.gridY = gridY;
        this.districtLabel = districtLabel;
        this.temperature = temperature;
        this.humidity = humidity;
        this.pm25 = pm25;
        this.observedAt = observedAt;
        this.fetchedAt = fetchedAt;
    }

    public Long getId() { return id; }
    public Integer getGridX() { return gridX; }
    public Integer getGridY() { return gridY; }
    public String getDistrictLabel() { return districtLabel; }
    public BigDecimal getTemperature() { return temperature; }
    public BigDecimal getHumidity() { return humidity; }
    public BigDecimal getPm25() { return pm25; }
    public Instant getObservedAt() { return observedAt; }
    public Instant getFetchedAt() { return fetchedAt; }
}
