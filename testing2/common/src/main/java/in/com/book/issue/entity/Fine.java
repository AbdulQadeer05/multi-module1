package in.com.book.issue.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Fine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="issue_book_id" ,nullable=false)
    private IssueBook issueBook;

    private Double amount;

    private Boolean paid;

    private LocalDate paidDate;

}
