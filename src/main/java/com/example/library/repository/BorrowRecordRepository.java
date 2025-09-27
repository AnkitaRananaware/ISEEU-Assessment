package com.example.library.repository;

import com.example.library.entity.BorrowRecord;
import com.example.library.util.BorrowStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    List<BorrowRecord> findByUserIdOrderByBorrowDateDesc(Long userId);
    Optional<BorrowRecord> findByUserIdAndBookIdAndStatus(Long userId, Long bookId, BorrowStatus status);
}
