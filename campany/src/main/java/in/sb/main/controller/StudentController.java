package in.sb.main.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import in.sb.main.dto.ApiResponse;
import in.sb.main.dto.StudentRequestDTO;
import in.sb.main.dto.StudentResponseDTO;
import in.sb.main.service.StudentService;
import in.sb.main.util.PageResponse;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService service;
    @PostMapping
    public ApiResponse<StudentResponseDTO> create(@Valid @RequestBody StudentRequestDTO dto) {
        return new ApiResponse<>(true, "Created", service.create(dto));
    }

    @GetMapping
    public ApiResponse<PageResponse<StudentResponseDTO>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        Page<StudentResponseDTO> result = service.getAll(page, size, sortBy, direction);
        PageResponse<StudentResponseDTO> response =
                new PageResponse<>(
                        result.getContent(),
                        result.getNumber(),
                        result.getSize(),
                        result.getTotalElements(),
                        result.getTotalPages()
                );
        return new ApiResponse<>(true, "Fetched", response);
    }
    @GetMapping("/{id}")
    public ApiResponse<StudentResponseDTO> getById(@PathVariable Long id) {
        return new ApiResponse<>(true, "Fetched", service.getById(id));
    }
}
