package com.parkin.Library.Management.Mini_System.dto;

import com.parkin.Library.Management.Mini_System.entity.Book;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddBook {
    @NotBlank
    private String title;
    @NotBlank
    private String author;
}