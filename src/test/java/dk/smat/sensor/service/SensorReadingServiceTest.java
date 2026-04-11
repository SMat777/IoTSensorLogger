package dk.smat.sensor.service;

import dk.smat.sensor.model.SensorReading;
import dk.smat.sensor.repository.SensorReadingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SensorReadingServiceTest {

    @Mock
    private SensorReadingRepository repository;

    @InjectMocks
    private SensorReadingService service;

    private SensorReading reading;

    @BeforeEach
    void setUp() {
        reading = new SensorReading("meter-042", 21.4, "°C", LocalDateTime.of(2026, 4, 10, 12, 0));
    }

    @Test
    void save_setsTimestampIfMissing() {
        reading.setTimestamp(null);
        when(repository.save(any())).thenReturn(reading);

        service.save(reading);

        assertThat(reading.getTimestamp()).isNotNull();
    }

    @Test
    void save_keepsExistingTimestamp() {
        LocalDateTime existing = LocalDateTime.of(2026, 1, 1, 8, 0);
        reading.setTimestamp(existing);
        when(repository.save(any())).thenReturn(reading);

        service.save(reading);

        assertThat(reading.getTimestamp()).isEqualTo(existing);
    }

    @Test
    void getByDevice_returnsReadingsForDevice() {
        when(repository.findByDeviceIdOrderByTimestampDesc("meter-042")).thenReturn(List.of(reading));

        List<SensorReading> result = service.getByDevice("meter-042");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getDeviceId()).isEqualTo("meter-042");
    }

    @Test
    void getByDevice_unknownDevice_returnsEmptyList() {
        when(repository.findByDeviceIdOrderByTimestampDesc("ukendt")).thenReturn(List.of());

        List<SensorReading> result = service.getByDevice("ukendt");

        assertThat(result).isEmpty();
    }

    @Test
    void getLatest_returnsNewestReading() {
        when(repository.findTopByDeviceIdOrderByTimestampDesc("meter-042")).thenReturn(Optional.of(reading));

        SensorReading result = service.getLatest("meter-042");

        assertThat(result.getValue()).isEqualTo(21.4);
    }

    @Test
    void getLatest_unknownDevice_throwsException() {
        when(repository.findTopByDeviceIdOrderByTimestampDesc("ukendt")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getLatest("ukendt"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("ukendt");
    }

    @Test
    void getAll_returnsAllReadings() {
        when(repository.findAll()).thenReturn(List.of(reading));

        List<SensorReading> result = service.getAll();

        assertThat(result).hasSize(1);
    }
}
