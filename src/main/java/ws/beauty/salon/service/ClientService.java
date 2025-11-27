package ws.beauty.salon.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import ws.beauty.salon.dto.ClientRequest;
import ws.beauty.salon.dto.ClientResponse;

@Service
@Transactional
public interface ClientService {

    List<ClientResponse> findAll();
    List<ClientResponse> findAll(int page, int pageSize);

    ClientResponse findById(Integer id);

    ClientResponse create(ClientRequest request);
    ClientResponse update(Integer id, ClientRequest request);
    void delete(Integer id);

    ClientResponse findByEmail(String email);
    List<ClientResponse> searchByName(String keyword);
    List<ClientResponse> findByRegistrationDateRange(LocalDateTime start, LocalDateTime end);
}

