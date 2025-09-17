package in.com.book.issue.repository;


import in.com.book.issue.entity.IssueBook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IssueBookRepository extends JpaRepository<IssueBook,Long> {
}
