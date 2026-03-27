package in.sb.main.repository.impl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import in.sb.main.dto.StudentRequestDTO;
import in.sb.main.dto.StudentResponseDTO;
import in.sb.main.entity.Student;
import in.sb.main.exception.ResourceNotFoundException;
import in.sb.main.repository.StudentRepository;
import in.sb.main.service.StudentService;
import in.sb.main.util.StudentMapper;
@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository repo;

    @Override
    public StudentResponseDTO create(StudentRequestDTO dto) {
        return StudentMapper.toDTO(repo.save(StudentMapper.toEntity(dto)));
    }

    @Override
    public Page<StudentResponseDTO> getAll(int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("asc") ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return repo.findAll(pageable).map(StudentMapper::toDTO);
    }

    @Override
    public StudentResponseDTO getById(Long id) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return StudentMapper.toDTO(s);
    }
}
