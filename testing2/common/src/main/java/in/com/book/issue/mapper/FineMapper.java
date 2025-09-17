package in.com.book.issue.mapper;


import in.com.book.issue.dto.FineDto;
import in.com.book.issue.entity.Fine;
import in.com.book.issue.entity.IssueBook;

public class FineMapper {
    public static FineDto toDto(Fine fine){
        return FineDto.builder()
                .id(fine.getId())
                .issue_book_id(fine.getIssueBook().getIssueId())
                .amount(fine.getAmount())
                .paid(fine.getPaid())
                .paidDate(fine.getPaidDate())
                .build();
    }
    public static Fine toMap(FineDto dto, IssueBook issueBook1){
        return Fine.builder()
                .id(dto.getId())
                .issueBook(issueBook1)
                .amount(dto.getAmount())
                .paid(dto.getPaid())
                .paidDate(dto.getPaidDate())
                .build();
    }
}
