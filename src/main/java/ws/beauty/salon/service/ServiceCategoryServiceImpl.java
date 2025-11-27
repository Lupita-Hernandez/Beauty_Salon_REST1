package ws.beauty.salon.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ws.beauty.salon.dto.ServiceCategoryRequest;
import ws.beauty.salon.dto.ServiceCategoryResponse;
import ws.beauty.salon.model.ServiceCategory;
import ws.beauty.salon.repository.ServiceCategoryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ServiceCategoryServiceImpl implements ServiceCategoryService {

    private final ServiceCategoryRepository repository;

    @Override
    public List<ServiceCategoryResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<ServiceCategoryResponse> findAll(int page, int pageSize) {
        PageRequest pageReq = PageRequest.of(page, pageSize);
        Page<ServiceCategory> pageData = repository.findAll(pageReq);
        return pageData.getContent()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public ServiceCategoryResponse findById(Integer id) {
        ServiceCategory entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Service category not found with ID: " + id));
        return toResponse(entity);
    }

    @Override
    public ServiceCategoryResponse create(ServiceCategoryRequest request) {
        ServiceCategory entity = new ServiceCategory();
        entity.setCategoryName(request.getCategoryName());
        entity.setDescription(request.getDescription());

        ServiceCategory saved = repository.save(entity);
        return toResponse(saved);
    }

    @Override
    public ServiceCategoryResponse update(Integer id, ServiceCategoryRequest request) {
        ServiceCategory existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Service category not found with ID: " + id));

        if (request.getCategoryName() != null) {
            existing.setCategoryName(request.getCategoryName());
        }
        if (request.getDescription() != null) {
            existing.setDescription(request.getDescription());
        }

        ServiceCategory updated = repository.save(existing);
        return toResponse(updated);
    }

    @Override
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Service category not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public ServiceCategoryResponse findByName(String name) {
        ServiceCategory entity = repository.findByCategoryName(name)
                .orElseThrow(() -> new EntityNotFoundException("Service category not found with name: " + name));
        return toResponse(entity);
    }

    @Override
    public List<ServiceCategoryResponse> searchByName(String keyword) {
        return repository.searchByCategoryName(keyword)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ServiceCategoryResponse toResponse(ServiceCategory c) {
        return ServiceCategoryResponse.builder()
                .id(c.getId())
                .categoryName(c.getCategoryName())
                .description(c.getDescription())
                .build();
    }
}
