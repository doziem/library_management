package com.doziem.Library_Management.payload.response;

import lombok.*;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GenreResponse {

    private String genreId;

    private String code;

    private String name;

    private String description;

    private Integer displayOrder;

    private Boolean active;

    private String parentGenreId;

    private String parentGenreName;

    private List<GenreResponse> subGenre;

    private Long bookCount;

    private ZonedDateTime createdAt;

    private ZonedDateTime updatedAt;
}
