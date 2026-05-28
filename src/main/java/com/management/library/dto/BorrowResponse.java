package com.management.library.dto;

import com.management.library.entity.BorrowStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BorrowResponse {
    @NotNull
    private Long id;
    @NotBlank
    private String bookTitle;
    @NotBlank
    private String memberName;
    private LocalDate borrowedAt;
    private LocalDate dueDate;
    private LocalDate returnedAt;
    @NotBlank
    private BorrowStatus status;
}
