package hms_backend.hms_backend.repository;
import hms_backend.hms_backend.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}