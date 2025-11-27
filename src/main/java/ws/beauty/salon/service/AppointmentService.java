package ws.beauty.salon.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import ws.beauty.salon.dto.AppointmentRequest;
import ws.beauty.salon.dto.AppointmentResponse;

@Service
@Transactional
public interface AppointmentService {

    List<AppointmentResponse> findAll();
    List<AppointmentResponse> findAll(int page, int pageSize);

    AppointmentResponse findById(Integer id);

    AppointmentResponse create(AppointmentRequest request);
    AppointmentResponse update(Integer id, AppointmentRequest request);
    void delete(Integer id);

    List<AppointmentResponse> findByClientId(Integer idClient);
    List<AppointmentResponse> findByStylistId(Integer idStylist);
    List<AppointmentResponse> findByStatus(String status);
    List<AppointmentResponse> findByDateRange(LocalDateTime start, LocalDateTime end);
}
