package com.examplet.sevicelayerday24exercise.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
public class Article {
    @NotEmpty
    private String id;

    @NotEmpty
    @Size(max = 101, message = "title cant be more than 100 characters")
    private String title;

    @NotEmpty
    @Size(min = 5, max = 21, message = "between 5 and 20 characters")
    private String author;

    @NotEmpty
    @Size(min = 201, message = "must be more than 200")
    private String content;

    @NotEmpty
    @Pattern(regexp = "^(politics|sports|technology)$" )
    private String category;

    @NotEmpty
    private String imageUrl;

    private boolean isPuplished;

    private LocalDateTime date;
}
