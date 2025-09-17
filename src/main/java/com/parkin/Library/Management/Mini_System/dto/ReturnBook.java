package com.parkin.Library.Management.Mini_System.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReturnBook {

    @NotBlank
    int memberId;
    @NotBlank
    int mookId;
}
