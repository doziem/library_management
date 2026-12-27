package com.doziem.Library_Management.mappers;

import com.doziem.Library_Management.model.Book;
import com.doziem.Library_Management.model.Genre;
import com.doziem.Library_Management.payload.request.BookRequest;
import com.doziem.Library_Management.payload.response.BookResponse;
import com.doziem.Library_Management.payload.response.GenreResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookMapper {

    public static Book toEntity(BookRequest request, Genre genre){
        if (request ==null){
            return null;
        }

        return Book.builder()
                .isbn(request.getIsbn())
                .title(request.getTitle())
                .author(request.getAuthor())
                .genre(genre)
                .publisher(request.getPublisher())
                .publishDate(request.getPublishDate())
                .language(request.getLanguage())
                .pages(request.getPages())
                .description(request.getDescription())
                .totalCopies(request.getTotalCopies())
                .availableCopies(request.getAvailableCopies())
                .price(request.getPrice())
                .coverImageUrl(request.getCoverImageUrl())
                .active(true)
                .build();
    }

    public static BookResponse toResponse(Book book){
        if(book == null){
            return null;
        }
        return BookResponse.builder()
                .bookId(book.getBookId())
                .isbn(book.getIsbn())
                .title(book.getTitle())
                .author(book.getAuthor())
                .genreId(book.getGenre().getGenreId())
                .genreCode(book.getGenre().getCode())
                .genreName(book.getGenre().getName())
                .publisher(book.getPublisher())
                .publishDate(book.getPublishDate())
                .language(book.getLanguage())
                .pages(book.getPages())
                .description(book.getDescription())
                .totalCopies(book.getTotalCopies())
                .availableCopies(book.getAvailableCopies())
                .price(book.getPrice())
                .coverImageUrl(book.getCoverImageUrl())
                .active(book.getActive())
                .createAt(book.getCreatedAt())
                .updatedAt(book.getUpdatedAt())
                .build();
    }


    public static List<BookResponse> mapToListBook(List<Book> books){
        return books.stream()
                .map(BookMapper::toResponse)
                .toList();
    }

    public static Book toUpdateBook(Book book, BookRequest request) {
        if (request== null){
            return null;
        }
        return Book.builder()
                .title(request.getTitle() != null ? request.getTitle() : book.getTitle())
                .author(request.getAuthor() != null ? request.getAuthor() : book.getAuthor())
                .isbn(book.getIsbn())
                .publisher(request.getPublisher() != null ? request.getPublisher() : book.getPublisher())
                .publishDate(request.getPublishDate() != null ? request.getPublishDate() : book.getPublishDate())
                .language(request.getLanguage() != null ? request.getLanguage() : book.getLanguage())
                .pages(request.getPages() != null ? request.getPages() : book.getPages())
                .description(request.getDescription() != null ? request.getDescription() : book.getDescription())
                .availableCopies(request.getAvailableCopies() != null ? request.getAvailableCopies() : book.getAvailableCopies())
                .price(request.getPrice() != null ? request.getPrice(): book.getPrice())
                .coverImageUrl(request.getCoverImageUrl() != null ? request.getCoverImageUrl() : book.getCoverImageUrl())
                .active(request.getActive() != null ? request.getActive(): book.getActive())
//                .genre(request.getGenreId() != null ? : book.getGenre().getGenreId())
                .build();
    }
}
