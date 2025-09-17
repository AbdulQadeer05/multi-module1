package in.com.book.service.impl;

import in.com.book.issue.dto.BookDto;
import in.com.book.issue.entity.Book;
import in.com.book.issue.exception.ResourceNotFoundException;
import in.com.book.issue.mapper.BookMapper;
import in.com.book.repository.BookRepository;
import in.com.book.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookServiceImp implements BookService {

    @Autowired
    private BookRepository repository;

    @Override
    public BookDto addBook(BookDto dto) {
        Book b= BookMapper.toMap(dto);
        return BookMapper.toDto(repository.save(b));
    }

    @Override
    public List<BookDto> getAll() {
        return repository.findAll().stream().map(BookMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public BookDto getById(Long id) {
        Book b= repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("book not found "));
        return BookMapper.toDto(b);
    }

    @Override
    public BookDto updateBook(Long id, BookDto dto) {
        Book b= repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("book not found "));
        BookMapper.update(b,dto);
        return  BookMapper.toDto(repository.save(b));
    }

    @Override
    public void delete(Long id) {
        Book b= repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("book not found "));
        repository.deleteById(id);
    }
}
