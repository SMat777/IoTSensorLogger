package dk.smat.sensor.repository;

import dk.smat.sensor.model.SensorReading;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SensorReadingRepository extends JpaRepository<SensorReading, Long> {

    /** Alle aflæsninger for én enhed, nyeste først. */
    List<SensorReading> findByDeviceIdOrderByTimestampDesc(String deviceId);

    /** Seneste aflæsning for én enhed. */
    Optional<SensorReading> findTopByDeviceIdOrderByTimestampDesc(String deviceId);
}
