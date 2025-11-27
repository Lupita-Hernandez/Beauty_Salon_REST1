package com.example.demo.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ws.beauty.salon.dto.AppointmentRequest;
import ws.beauty.salon.dto.AppointmentResponse;
import ws.beauty.salon.mapper.AppointmentMapper;
import ws.beauty.salon.model.Appointment;
import ws.beauty.salon.model.Client;
import ws.beauty.salon.model.ServiceEntity;
import ws.beauty.salon.demo.model.Stylist;
import ws.beauty.salon.demo.repository.AppointmentRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository repository;

    @PersistenceContext
    private EntityManager em;

    // ---------- Read ----------
    @Override
    public List<AppointmentResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<AppointmentResponse> findAll(int page, int pageSize) {
        PageRequest pageReq = PageRequest.of(page, pageSize);
        Page<Appointment> pageData = repository.findAll(pageReq);
        return pageData.getContent()
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    public AppointmentResponse findById(Integer id) {
        Appointment appt = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found with ID: " + id));
        return AppointmentMapper.toResponse(appt);
    }

    // ---------- Create ----------
    @Override
    public AppointmentResponse create(AppointmentRequest request) {
        validateRequest(request);

        Appointment entity = new Appointment();
        entity.setAppointmentDatetime(request.getAppointmentDatetime());
        entity.setStatus(normalizeOrDefaultStatus(request.getStatus()));

        Client clientRef = em.getReference(Client.class, request.getIdClient());
        entity.setClient(clientRef);

        if (request.getIdStylist() != null) {
            Stylist stylistRef = em.getReference(Stylist.class, request.getIdStylist());
            entity.setStylist(stylistRef);
        }

        if (request.getIdService() != null) {
            ServiceEntity serviceRef = em.getReference(ServiceEntity.class, request.getIdService());
            entity.setService(serviceRef);
        }

        Appointment saved = repository.save(entity);
        return AppointmentMapper.toResponse(saved);
    }

    // ---------- Update ----------
    @Override
    public AppointmentResponse update(Integer id, AppointmentRequest request) {
        Appointment existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found with ID: " + id));

        if (request.getAppointmentDatetime() != null) {
            existing.setAppointmentDatetime(request.getAppointmentDatetime());
        }

        if (request.getStatus() != null && !request.getStatus().isBlank()) {
            existing.setStatus(normalizeOrDefaultStatus(request.getStatus()));
        }

        if (request.getIdClient() != null &&
                !Objects.equals(existing.getClient().getId(), request.getIdClient())) {
            Client clientRef = em.getReference(Client.class, request.getIdClient());
            existing.setClient(clientRef);
        }

        if (request.getIdStylist() != null) {
            Stylist stylistRef = em.getReference(Stylist.class, request.getIdStylist());
            existing.setStylist(stylistRef);
        }

        if (request.getIdService() != null) {
            ServiceEntity serviceRef = em.getReference(ServiceEntity.class, request.getIdService());
            existing.setService(serviceRef);
        }

        Appointment updated = repository.save(existing);
        return AppointmentMapper.toResponse(updated);
    }

    // ---------- Delete ----------
    @Override
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Appointment not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    // ---------- Filters ----------
    @Override
    public List<AppointmentResponse> findByClientId(Integer idClient) {
        return repository.findByClientId(idClient)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<AppointmentResponse> findByStylistId(Integer idStylist) {
        return repository.findByStylistId(idStylist)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<AppointmentResponse> findByStatus(String status) {
        return repository.findByStatus(status)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<AppointmentResponse> findByDateRange(LocalDateTime start, LocalDateTime end) {
        return repository.findByDateRange(start, end)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    // ---------- Helpers ----------
    private void validateRequest(AppointmentRequest request) {
        if (request.getAppointmentDatetime() == null) {
            throw new IllegalArgumentException("Appointment date/time is required");
        }
        if (request.getAppointmentDatetime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Appointment date/time must be in the present or future");
        }
        if (request.getIdClient() == null) {
            throw new IllegalArgumentException("Client ID is required");
        }
    }

    private String normalizeOrDefaultStatus(String status) {
        String s = (status == null || status.isBlank()) ? "pending" : status.trim().toLowerCase();
        if (!s.equals("pending") && !s.equals("completed") && !s.equals("canceled")) {
            throw new IllegalArgumentException("Invalid status. Allowed: pending, completed, canceled");
        }
        return s;
    }
}
