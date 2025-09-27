package com.example.library.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookDTO {
    @NotBlank
    private String title;
    @NotBlank
    private String author;
    @Min(1)
    private Integer totalCopies;
}
