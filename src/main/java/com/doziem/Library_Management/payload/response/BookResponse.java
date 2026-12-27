package com.doziem.Library_Management.payload.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookResponse {

    private String bookId;

    private String isbn;

    private String title;

    private String author;

    private String genreId;

    private String genreName;

    private String genreCode;

    private String publisher;

    private ZonedDateTime publishDate;

    private String language;

    private Integer pages;

    private String description;

    private Integer totalCopies;

    private Integer availableCopies;

    private BigDecimal price;

    private String coverImageUrl;

    private Boolean active;

    private ZonedDateTime createAt;

    private ZonedDateTime updatedAt;
}
