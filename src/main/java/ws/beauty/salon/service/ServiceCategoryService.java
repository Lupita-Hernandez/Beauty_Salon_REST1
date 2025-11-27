package ws.beauty.salon.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import ws.beauty.salon.dto.ServiceCategoryRequest;
import ws.beauty.salon.dto.ServiceCategoryResponse;

@Service
@Transactional
public interface ServiceCategoryService {

    List<ServiceCategoryResponse> findAll();
    List<ServiceCategoryResponse> findAll(int page, int pageSize);

    ServiceCategoryResponse findById(Integer id);

    ServiceCategoryResponse create(ServiceCategoryRequest request);
    ServiceCategoryResponse update(Integer id, ServiceCategoryRequest request);
    void delete(Integer id);

    ServiceCategoryResponse findByName(String name);
    List<ServiceCategoryResponse> searchByName(String keyword);
}
