package ws.beauty.salon.controller;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ws.beauty.salon.dto.AppointmentRequest;
import ws.beauty.salon.dto.AppointmentResponse;
import ws.beauty.salon.service.AppointmentService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@Tag(
    name = "Appointments",
    description = "Controller for managing salon appointments"
)

public class AppointmentController {

    private final AppointmentService appointmentService;

    // GET /api/appointments?page=0&size=10
    @GetMapping
    public ResponseEntity<List<AppointmentResponse>> findAll(
            @RequestParam(name = "page", required = false) Integer page,
            @RequestParam(name = "size", required = false) Integer size) {

        if (page != null && size != null) {
            return ResponseEntity.ok(appointmentService.findAll(page, size));
        }
        return ResponseEntity.ok(appointmentService.findAll());
    }

    // GET /api/appointments/{id}
    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(appointmentService.findById(id));
    }

    // POST /api/appointments
    @PostMapping
    public ResponseEntity<AppointmentResponse> create(@Valid @RequestBody AppointmentRequest request) {
        AppointmentResponse created = appointmentService.create(request);
        return ResponseEntity.ok(created);
    }

    // PUT /api/appointments/{id}
    @PutMapping("/{id}")
    public ResponseEntity<AppointmentResponse> update(
            @PathVariable Integer id,
            @Valid @RequestBody AppointmentRequest request) {

        AppointmentResponse updated = appointmentService.update(id, request);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/appointments/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        appointmentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // GET /api/appointments/by-client/{idClient}
    @GetMapping("/by-client/{idClient}")
    public ResponseEntity<List<AppointmentResponse>> findByClientId(@PathVariable Integer idClient) {
        return ResponseEntity.ok(appointmentService.findByClientId(idClient));
    }

    // GET /api/appointments/by-stylist/{idStylist}
    @GetMapping("/by-stylist/{idStylist}")
    public ResponseEntity<List<AppointmentResponse>> findByStylistId(@PathVariable Integer idStylist) {
        return ResponseEntity.ok(appointmentService.findByStylistId(idStylist));
    }

    // GET /api/appointments/by-status?status=pending
    @GetMapping("/by-status")
    public ResponseEntity<List<AppointmentResponse>> findByStatus(
            @RequestParam("status") String status) {
        return ResponseEntity.ok(appointmentService.findByStatus(status));
    }

    // GET /api/appointments/by-date-range?start=2025-01-01T10:00:00&end=2025-01-10T18:00:00
    @GetMapping("/by-date-range")
    public ResponseEntity<List<AppointmentResponse>> findByDateRange(
            @RequestParam("start")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam("end")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {

        return ResponseEntity.ok(appointmentService.findByDateRange(start, end));
    }
}
