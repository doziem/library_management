package com.doziem.Library_Management.payload.request;

import com.doziem.Library_Management.model.Genre;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookRequest {

    @NotBlank(message = "Book ISBN is mandatory")
    private String isbn;

    @NotBlank(message = "Book title is mandatory")
    @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
    private String title;

    @NotBlank(message = "Book Author is mandatory")
    @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
    private String author;

    @NotBlank(message = "Genre Id is mandatory")
    private String genreId;

    private String publisher;

    private ZonedDateTime publishDate;

    @Size(max = 20, message = "Language must not exceed 20 characters")
    private String language;
    @Min(value = 1, message = "Pages must at least be 1")
    @Max(value = 50000,message = "Pages must not exceed 50000")
    private Integer pages;

    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;

    @Min(value = 0, message = "Total copies must not be zero")
    @NotNull(message = "Total copies is required")
    private Integer totalCopies;

    @Min(value = 0, message = "Available copies must not be zero")
    @NotNull(message = "Available copies is required")
    private Integer availableCopies;

    @DecimalMin(value = "0.0", inclusive = true, message = "Price cannot be negative")
    @Digits(integer = 8, fraction = 2,message = "Price must have at least 8 integer and 2 fractions")
    private BigDecimal price;

    @Size(max = 500, message = "Cover image URL must not exceed 500 characters")
    private String coverImageUrl;

    @Column(nullable = false)
    private Boolean active= true;

   }
