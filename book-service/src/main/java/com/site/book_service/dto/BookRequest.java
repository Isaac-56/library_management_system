package com.site.book_service.dto;

import jakarta.validation.constraints.*;

public record BookRequest(

        @NotBlank
        @Size(max = 200)
        String title,

        @NotBlank
        @Size(max = 150)
        String author,

        @NotBlank
        @Size(max = 20)
        String isbn,

        @NotBlank
        @Size(max = 100)
        String category,

        @NotNull
        @PositiveOrZero
        Integer totalCopies

) {
}