package in.com.book.issue.st.service;

import in.com.book.issue.dto.StudentDto;

import java.util.List;

public interface StudentService {
     StudentDto createStudent(StudentDto dto);
     List<StudentDto> getAllStudent();
     StudentDto getById(Long id);
     StudentDto update(Long id, StudentDto dto);
     void deleteById(Long delete);
}
