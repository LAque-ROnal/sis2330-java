package com.example.empleados.application;

import com.example.empleados.domain.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public EmployeeService(EmployeeRepository repository, EmployeeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public EmployeeResponse create(EmployeeRequest request) {
        return mapper.toResponse(repository.save(mapper.toDomain(null, request)));
    }

    public EmployeeResponse findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    public List<EmployeeResponse> findAll() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    public EmployeeResponse update(Long id, EmployeeRequest request) {
        if (!repository.existsById(id)) {
            throw new EmployeeNotFoundException(id);
        }
        return mapper.toResponse(repository.save(mapper.toDomain(id, request)));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EmployeeNotFoundException(id);
        }
        repository.deleteById(id);
    }
}