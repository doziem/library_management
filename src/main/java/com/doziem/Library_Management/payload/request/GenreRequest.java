package com.doziem.Library_Management.payload.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GenreRequest {

    @NotBlank(message = "Genre code is mandatory")
    private String code;

    @NotBlank(message = "Genre name is mandatory")
    private String name;

    @Size(max = 500, message = "description must not exceed 500 characters")
    private String description;

    @Min(value=0,message= "display order cannot be negative")
    private Integer displayOrder=0;

    private Boolean active;

    private String parentGenreId;

    private String parentGenreName;

    private List<GenreRequest> subGenre;

    private String bookCount;

    private ZonedDateTime createdAt;

    private ZonedDateTime updatedAt;

}
