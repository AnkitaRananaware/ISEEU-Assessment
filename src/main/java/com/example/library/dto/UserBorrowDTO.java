package com.example.library.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserBorrowDTO {
    @NotNull
    private Long bookId;
}
