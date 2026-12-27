package com.doziem.Library_Management.mappers;

import com.doziem.Library_Management.model.Genre;
import com.doziem.Library_Management.payload.request.GenreRequest;
import com.doziem.Library_Management.payload.response.GenreResponse;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class GenreMapper {

       public static Genre toEntity(GenreRequest request, Genre parentGenre) {
        if (request == null) {
            return null;
        }

        Genre genre = Genre.builder()
                .code(request.getCode())
                .name(request.getName())
                .description(request.getDescription())
                .displayOrder(request.getDisplayOrder())
                .active(request.getActive())
                .parentGenre(parentGenre)
                .build();

        if (request.getSubGenre() != null) {
            for (GenreRequest subGenreRequest : request.getSubGenre()) {
                Genre subGenre = toEntity(subGenreRequest, genre);
                genre.getSubGenre().add(subGenre);
            }
        }

        return genre;
    }

    public static GenreResponse toResponse(Genre genre) {
        if (genre == null) {
            return null;
        }
        return GenreResponse.builder()
                .genreId(genre.getGenreId())
                .code(genre.getCode())
                .name(genre.getName())
                .description(genre.getDescription())
                .displayOrder(genre.getDisplayOrder())
                .active(genre.getActive())
                .parentGenreId(genre.getParentGenre() != null ? genre.getParentGenre().getGenreId() : null)
                .parentGenreName(genre.getParentGenre() != null ? genre.getParentGenre().getName() : null)
                .subGenre(genre.getSubGenre() == null
                        ? Collections.emptyList()
                        : genre.getSubGenre().stream()
                                .map(GenreMapper::toResponse)
                                .collect(Collectors.toList()))
                .createdAt(genre.getCreatedAt())
                .updatedAt(genre.getUpdatedAt())
                .build();
    }
    public static List<GenreResponse> mapToListGenre(List<Genre> genre){
           return genre.stream()
                   .map(GenreMapper::toResponse)
                   .toList();
    }

    public static Genre updateGenre(Genre existingGenre, GenreRequest request){

           if(request ==null || existingGenre == null){
               return null;
           }

        return Genre.builder()
                .genreId(existingGenre.getGenreId())
                .code(request.getCode() != null ? request.getCode() : existingGenre.getCode() )
                .name(request.getName() != null ? request.getName() : existingGenre.getName() )
                .description(request.getDescription() != null ? request.getDescription() : existingGenre.getDescription())
                .displayOrder(request.getDisplayOrder() !=null ? request.getDisplayOrder() : existingGenre.getDisplayOrder())
                .active(request.getActive() != null ? request.getActive(): existingGenre.getActive())
                .parentGenre(request.getParentGenreId() != null ? GenreMapper.toEntity(request,existingGenre): existingGenre.getParentGenre())
                .subGenre(request.getSubGenre() != null ?
                        request.getSubGenre()
                                .stream()
                                .map(subRequest -> toEntity(subRequest, existingGenre))
                                .toList():
                        existingGenre.getSubGenre())
//                .bookCount(request.getBookCount() != null ? request.getBookCount() : existingGenre.getB)
                .createdAt(existingGenre.getCreatedAt())
                .updatedAt(request.getUpdatedAt())
                .build();

    }
}
