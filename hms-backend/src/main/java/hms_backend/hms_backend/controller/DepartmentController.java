package hms_backend.hms_backend.controller;
import hms_backend.hms_backend.model.Department;
import hms_backend.hms_backend.repository.DepartmentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
@CrossOrigin("*")
public class DepartmentController {
    private final DepartmentRepository repo;

    public DepartmentController(DepartmentRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Department> getAll() { return repo.findAll(); }

    @PostMapping
    public Department create(@RequestBody Department dept) { return repo.save(dept); }
}