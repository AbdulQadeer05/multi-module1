package in.com.book.issue.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
public class FineDto {
    private Long id;
    private Long issue_book_id;
    private Double amount;

    private Boolean paid;

    private LocalDate paidDate;
}
