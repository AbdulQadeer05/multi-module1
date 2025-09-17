    package in.com.book.service;


    import in.com.book.issue.dto.BookDto;

    import java.util.List;

    public interface BookService {
        BookDto addBook(BookDto dto);
        List<BookDto> getAll();
        BookDto getById(Long id);
        BookDto updateBook(Long id,BookDto dto);
        void delete(Long id);

    }
