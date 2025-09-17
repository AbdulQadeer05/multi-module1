package in.com.book.issue.fine.service;


import in.com.book.issue.dto.FineDto;

import java.util.List;

public interface FineService {
    FineDto calculateFine(Long issueBookId);
   // Fine payFine(Long fineId);
    List<FineDto> getAllFines();
    FineDto getFineById(Long fineId);
    void deleteFine(Long fineId);

    FineDto updateFine(FineDto dto);
}
