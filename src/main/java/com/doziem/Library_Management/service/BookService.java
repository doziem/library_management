package com.doziem.Library_Management.service;

import com.doziem.Library_Management.payload.request.BookRequest;
import com.doziem.Library_Management.payload.request.BookSearchRequest;
import com.doziem.Library_Management.payload.response.BookResponse;
import com.doziem.Library_Management.payload.response.PageResponse;

import java.util.List;

public interface BookService {
    BookResponse createBook(BookRequest request);
    List<BookResponse> createBulkBooks(List<BookRequest> request);
    BookResponse getBookById(String bookId);
    BookResponse getBookByIsbn(String isbn);
    BookResponse  updateBook(String bookId, BookRequest request);
    void deleteBook(String bookId);
    void hardDelete(String bookId);
    PageResponse<BookResponse> getAllBooks(BookSearchRequest bookSearchRequest);
    PageResponse<BookResponse> searchBookWithFilter(BookSearchRequest bookSearchRequest);

    Long getTotalActiveBooks();
    Long getTotalAvailableBook();

}
