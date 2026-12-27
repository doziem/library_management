package com.doziem.Library_Management.payload.request;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class BookSearchRequest {

    private String searchTerms;
    private String genreId;
    private Boolean availableOnly;
    private Boolean activeOnly;
    private Integer page=0;
    private Integer size=20;
    private String sortBy="createdAt";
    private String sortDirection="DESC";
}
