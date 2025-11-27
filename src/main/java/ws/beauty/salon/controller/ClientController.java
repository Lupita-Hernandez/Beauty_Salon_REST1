package ws.beauty.salon.controller;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ws.beauty.salon.dto.ClientRequest;
import ws.beauty.salon.dto.ClientResponse;
import ws.beauty.salon.service.ClientService;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
@Tag(
    name = "Clients",
    description = "Controller for managing salon clients"
)

public class ClientController {

    private final ClientService clientService;

    // GET /api/clients?page=0&size=10
    @GetMapping
    public ResponseEntity<List<ClientResponse>> findAll(
            @RequestParam(name = "page", required = false) Integer page,
            @RequestParam(name = "size", required = false) Integer size) {

        if (page != null && size != null) {
            return ResponseEntity.ok(clientService.findAll(page, size));
        }
        return ResponseEntity.ok(clientService.findAll());
    }

    // GET /api/clients/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ClientResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(clientService.findById(id));
    }

    // POST /api/clients
    @PostMapping
    public ResponseEntity<ClientResponse> create(@Valid @RequestBody ClientRequest request) {
        ClientResponse created = clientService.create(request);
        return ResponseEntity.ok(created);
    }

    // PUT /api/clients/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ClientResponse> update(
            @PathVariable Integer id,
            @Valid @RequestBody ClientRequest request) {

        ClientResponse updated = clientService.update(id, request);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/clients/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        clientService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // GET /api/clients/by-email?email=...
    @GetMapping("/by-email")
    public ResponseEntity<ClientResponse> findByEmail(@RequestParam("email") String email) {
        return ResponseEntity.ok(clientService.findByEmail(email));
    }

    // GET /api/clients/search?keyword=...
    @GetMapping("/search")
    public ResponseEntity<List<ClientResponse>> searchByName(@RequestParam("keyword") String keyword) {
        return ResponseEntity.ok(clientService.searchByName(keyword));
    }

    // GET /api/clients/by-registration-range?start=...&end=...
    @GetMapping("/by-registration-range")
    public ResponseEntity<List<ClientResponse>> findByRegistrationDateRange(
            @RequestParam("start")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam("end")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {

        return ResponseEntity.ok(clientService.findByRegistrationDateRange(start, end));
    }
}

