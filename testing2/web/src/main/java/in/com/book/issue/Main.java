package in.com.book.issue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication(scanBasePackages = {"in.com.book"})
@EntityScan(basePackages = {"in.com.book.issue.entity"})
@EnableJpaRepositories(basePackages = {"in.com.book.issue.st.repository","in.com.book.issue.repository","in.com.book.issue.fine.repository","in.com.book.repository"})
public class Main {//in.com.book.issue.repository

        public static void main(String[] args) {
            SpringApplication.run(Main.class, args);
        }

    }
