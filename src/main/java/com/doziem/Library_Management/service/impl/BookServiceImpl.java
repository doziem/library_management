package com.doziem.Library_Management.service.impl;

import com.doziem.Library_Management.exception.CustomException;
import com.doziem.Library_Management.exception.ResourceNotFoundException;
import com.doziem.Library_Management.mappers.BookMapper;
import com.doziem.Library_Management.model.Book;
import com.doziem.Library_Management.model.Genre;
import com.doziem.Library_Management.payload.request.BookRequest;
import com.doziem.Library_Management.payload.request.BookSearchRequest;
import com.doziem.Library_Management.payload.response.BookResponse;
import com.doziem.Library_Management.payload.response.PageResponse;
import com.doziem.Library_Management.repository.BookRepository;
import com.doziem.Library_Management.repository.GenreRepository;
import com.doziem.Library_Management.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
   private final GenreRepository genreRepository;

    private static final Logger log = LoggerFactory.getLogger(BookServiceImpl.class);

    @Override
    public BookResponse createBook(BookRequest request) {


        Genre genre = genreRepository.findById(request.getGenreId())
                .orElseThrow(()->new ResourceNotFoundException("Genre not found"));
        Book book = BookMapper.toEntity(request,genre);

        if(bookRepository.existsByIsbn(request.getIsbn())){
            throw new CustomException("Book already existing with the provided ISBN");
        }

        book.isAvailableCopiesValid();

      return BookMapper.toResponse(bookRepository.save(book));
    }

    @Override
    public List<BookResponse> createBulkBooks(List<BookRequest> request) {
        List<BookResponse> books = new ArrayList<>();
        for (BookRequest bookRequest: request){
            BookResponse createdBooks = createBook(bookRequest);
           books.add(createdBooks);
        }
       return books;
    }

//    public List<BookResponse> createBulksBooks(List<BookRequest> requests) {
//
//        List<Book> books = requests.stream()
//                .map(request -> {
//                    Genre genre = genreRepository.findById(request.getGenreId())
//                            .orElseThrow(() -> new CustomException(
//                                    "Genre not found: " + request.getGenreId()));
//                    return BookMapper.toEntity(request, genre);
//                })
//                .toList();
//
//        return bookRepository.saveAll(books)
//                .stream()
//                .map(BookMapper::toResponse)
//                .toList();
//    }

    @Override
    @Cacheable(value = "books", key = "#bookId")
    public BookResponse getBookById(String bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(()->new ResourceNotFoundException("Book not found"));
        return BookMapper.toResponse(book);
    }

    @Override
    public BookResponse getBookByIsbn(String isbn) {
        Book book = bookRepository.findBookByIsbn(isbn)
                .orElseThrow(()->new ResourceNotFoundException("Book with given ISBN not found"));
        return BookMapper.toResponse(book);
    }

    @Override
    @CachePut(value = "books", key = "#bookId")
    public BookResponse updateBook(String bookId, BookRequest request) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(()->new ResourceNotFoundException("Book not found"));

        if(bookRepository.existsByIsbn(book.getIsbn())){
            throw new CustomException("Book already exists with the given ISBN");
        }

        book.isAvailableCopiesValid();

        Book updatedBook = BookMapper.toUpdateBook(book,request);

        return BookMapper.toResponse(bookRepository.save(updatedBook));
    }

    @Override
    @CacheEvict(value = "books", key = "#bookId")
    public void deleteBook(String bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(()->new ResourceNotFoundException("Book not found"));
        bookRepository.delete(book);
    }

    @Override
    @CacheEvict(value = "books", key = "#bookId")
    public void hardDelete(String bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(()->new ResourceNotFoundException("Book not found"));

        book.setActive(false);

        bookRepository.save(book);
    }

    @Override
    public PageResponse<BookResponse> getAllBooks(BookSearchRequest request) {
        Pageable pageable = createPageable(request.getPage(), request.getSize(), request.getSortBy(), request.getSortDirection());

        Page<Book> bookPage = bookRepository.searchBookWithFilter(request.getSearchTerms(), request.getGenreId(), request.getAvailableOnly(), pageable);
        return convertToPage(bookPage);
    }

    @Override
    @Cacheable(value = "book-search", keyGenerator = "bookSearchKeyGenerator")
    public PageResponse<BookResponse> searchBookWithFilter(BookSearchRequest req) {
        Pageable pageable = createPageable(req.getPage(), req.getSize(), req.getSortBy(), req.getSortDirection());

        Page<Book> bookPage = bookRepository.searchBookWithFilter(req.getSearchTerms(), req.getGenreId(), req.getAvailableOnly(), pageable);
        return convertToPage(bookPage);
    }

    @Override
    public Long getTotalActiveBooks() {
        return bookRepository.countByActiveTrue();
    }

    @Override
    public Long getTotalAvailableBook() {
        return bookRepository.countAvailableBooks();
    }

    private Pageable createPageable(int page, int size, String sortBy, String sortDirection){
        size = Math.min(size,10);
        size = Math.max(size, 1);

       Sort sort = sortDirection.equalsIgnoreCase("ASC")?
               Sort.by(sortBy).ascending():Sort.by(sortBy).descending();

       return PageRequest.of(page, size, sort);
    }

    private PageResponse<BookResponse> convertToPage(Page<Book> books){

        List<BookResponse> responses = books
                .getContent()
                .stream()
                .map(BookMapper::toResponse)
                .toList();

        return new PageResponse<>(
                responses,
                books.getNumber(),
                books.getSize(),
                books.getTotalElements(),
                books.getTotalPages(),
                books.isLast(),
                books.isFirst(),
                books.isEmpty()
                );
    }
 }
