package ws.beauty.salon.service;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ws.beauty.salon.dto.ClientRequest;
import ws.beauty.salon.dto.ClientResponse;
import ws.beauty.salon.model.Client;
import ws.beauty.salon.repository.ClientRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repository;

    @Override
    public List<ClientResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<ClientResponse> findAll(int page, int pageSize) {
        PageRequest pageReq = PageRequest.of(page, pageSize);
        Page<Client> pageData = repository.findAll(pageReq);
        return pageData.getContent()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public ClientResponse findById(Integer id) {
        Client entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client not found with ID: " + id));
        return toResponse(entity);
    }

    @Override
    public ClientResponse create(ClientRequest request) {
        Client entity = new Client();
        entity.setFirstName(request.getFirstName());
        entity.setLastName(request.getLastName());
        entity.setEmail(request.getEmail());
        entity.setPhone(request.getPhone());
        entity.setPreferences(request.getPreferences());
        entity.setSatisfactionHistory(request.getSatisfactionHistory());
        // registrationDate lo maneja la DB

        Client saved = repository.save(entity);
        return toResponse(saved);
    }

    @Override
    public ClientResponse update(Integer id, ClientRequest request) {
        Client existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client not found with ID: " + id));

        if (request.getFirstName() != null) {
            existing.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            existing.setLastName(request.getLastName());
        }
        if (request.getEmail() != null) {
            existing.setEmail(request.getEmail());
        }
        if (request.getPhone() != null) {
            existing.setPhone(request.getPhone());
        }
        if (request.getPreferences() != null) {
            existing.setPreferences(request.getPreferences());
        }
        if (request.getSatisfactionHistory() != null) {
            existing.setSatisfactionHistory(request.getSatisfactionHistory());
        }

        Client updated = repository.save(existing);
        return toResponse(updated);
    }

    @Override
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Client not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public ClientResponse findByEmail(String email) {
        Client entity = repository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Client not found with email: " + email));
        return toResponse(entity);
    }

    @Override
    public List<ClientResponse> searchByName(String keyword) {
        return repository.searchByName(keyword)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<ClientResponse> findByRegistrationDateRange(LocalDateTime start, LocalDateTime end) {
        return repository.findByRegistrationDateRange(start, end)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // ----- Mapper simple -----
    private ClientResponse toResponse(Client c) {
        return ClientResponse.builder()
                .id(c.getId())
                .firstName(c.getFirstName())
                .lastName(c.getLastName())
                .email(c.getEmail())
                .phone(c.getPhone())
                .registrationDate(c.getRegistrationDate())
                .preferences(c.getPreferences())
                .satisfactionHistory(c.getSatisfactionHistory())
                .build();
    }
}
