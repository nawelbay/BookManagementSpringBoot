package com.library.model;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;

@Data
public class Book {

    public String category;
    @NotNull(message = "Id cannot be null")
    int id;
    @NotBlank(message = "Title cannot be blank")
    private String title;
    @NotBlank(message = "author cannot be blank")
    private String author;

    @Pattern(regexp = "^\\d{2}-\\d{3}-\\d{3}$",
            message = "ISBN must be in the format xx-xxx-xxx")
    String isbn;
    @DecimalMin(value = "0.0", message = "price cannot be negative")
    double price;

    @Min(value = 0, message = "Quantity cannot be negative")
    int quantity;



}
