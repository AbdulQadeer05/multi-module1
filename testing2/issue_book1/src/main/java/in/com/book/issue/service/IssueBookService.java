package in.com.book.issue.service;


import in.com.book.issue.dto.IssueBookDto;

import java.util.List;

public interface IssueBookService {
    IssueBookDto issueBook(IssueBookDto dto);
    List<IssueBookDto> getAllIssuesBook();
    IssueBookDto getIssueBookById(Long id);
    IssueBookDto updateIssueBook(Long id, IssueBookDto dto);
    void deleteIssueBook(Long id);
}
