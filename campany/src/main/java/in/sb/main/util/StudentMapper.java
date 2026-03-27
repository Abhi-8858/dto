package in.sb.main.util;
import in.sb.main.dto.*;
import in.sb.main.entity.Student;

public class StudentMapper {

    public static Student toEntity(StudentRequestDTO dto) {
        Student s = new Student();
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setPhone(dto.getPhone());
        s.setAddress(dto.getAddress());
        s.setPassword(dto.getPassword());
        s.setDob(dto.getDob());
        return s;
    }

    public static StudentResponseDTO toDTO(Student s) {
        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setId(s.getId());
        dto.setName(s.getName());
        dto.setEmail(s.getEmail());
        return dto;
    }
}