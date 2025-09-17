package in.com.book.issue.st.service.impl;

import in.com.book.issue.dto.StudentDto;
import in.com.book.issue.entity.Student;
import in.com.book.issue.exception.ResourceNotFoundException;
import in.com.book.issue.mapper.StudentMapper;

import in.com.book.issue.st.repository.StudentRepository;
import in.com.book.issue.st.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImp implements StudentService {
    @Autowired
    private StudentRepository repository;

    @Override
    public StudentDto createStudent(StudentDto dto) {
        Student st=StudentMapper.toEntity(dto);
        return StudentMapper.toDto(repository.save(st));
    }

    @Override
    public List<StudentDto> getAllStudent() {
        return repository.findAll().stream().map(StudentMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public StudentDto getById( Long id) {
        return StudentMapper.toDto(repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found")));
    }

    @Override
    public StudentDto update(Long id, StudentDto dto) {
        Student st=repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("not found id"));
        StudentMapper.update(st,dto);
        return StudentMapper.toDto(repository.save(st));
    }

    @Override
    public void deleteById(Long deleteId) {

        repository.deleteById(deleteId);
    }
}
