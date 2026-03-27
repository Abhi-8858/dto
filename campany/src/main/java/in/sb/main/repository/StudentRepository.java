package in.sb.main.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import in.sb.main.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}