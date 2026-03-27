package in.sb.main.service;
import in.sb.main.dto.*;
import org.springframework.data.domain.Page;

public interface StudentService {

    StudentResponseDTO create(StudentRequestDTO dto);

    Page<StudentResponseDTO> getAll(int page, int size, String sortBy, String direction);

    StudentResponseDTO getById(Long id);
}