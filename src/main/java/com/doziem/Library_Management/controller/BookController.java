package com.doziem.Library_Management.controller;

import com.doziem.Library_Management.exception.CustomException;
import com.doziem.Library_Management.payload.request.BookRequest;
import com.doziem.Library_Management.payload.request.BookSearchRequest;
import com.doziem.Library_Management.payload.response.ApiResponse;
import com.doziem.Library_Management.payload.response.BookResponse;
import com.doziem.Library_Management.payload.response.PageResponse;
import com.doziem.Library_Management.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<ApiResponse> createBook(@RequestBody @Valid BookRequest request){

        try {
            BookResponse response = bookService.createBook(request);
            return ResponseEntity.ok().body(new ApiResponse(true, "Book successfully created", response));
        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false,e.getMessage()));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }

    }

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse> createBookInBilk(@RequestBody @Valid List<BookRequest> request){

        try {
            List<BookResponse> response = bookService.createBulkBooks(request);
            return ResponseEntity.ok().body(new ApiResponse(true, "Book successfully created", response));
        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false,e.getMessage()));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }

    }

    @GetMapping("/{bookId}")
    public ResponseEntity<ApiResponse> getBookById(@PathVariable String bookId){

        try {
            BookResponse response = bookService.getBookById(bookId);
            return ResponseEntity.ok().body(new ApiResponse(true, "Book successfully Retrieved", response));
        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false,e.getMessage()));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }

    }


    @PutMapping("/{bookId}")
    public ResponseEntity<ApiResponse> updateBook(@PathVariable String bookId, @RequestBody @Valid BookRequest request){

        try {
            BookResponse response = bookService.updateBook(bookId,request);
            return ResponseEntity.ok().body(new ApiResponse(true, "Book successfully updated", response));
        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false,e.getMessage()));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }

    }

    @GetMapping("/{isbn}/book")
    public ResponseEntity<ApiResponse> getBookByIsbn(@PathVariable String isbn){

        try {
            BookResponse response = bookService.getBookByIsbn(isbn);
            return ResponseEntity.ok().body(new ApiResponse(true, "Book successfully Retrieved", response));
        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false,e.getMessage()));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }

    }

    @DeleteMapping("/{bookId}/soft")
    public ResponseEntity<ApiResponse> deleteBookById(@PathVariable String bookId){

        try {
             bookService.deleteBook(bookId);
            return ResponseEntity.ok().body(new ApiResponse(true, "Book successfully Retrieved"));
        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false,e.getMessage()));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }

    }

    @DeleteMapping("/{bookId}/permanent")
    public ResponseEntity<ApiResponse> hardDeleteBookById(@PathVariable String bookId) {

        try {
            bookService.hardDelete(bookId);
            return ResponseEntity.ok().body(new ApiResponse(true, "Book successfully Retrieved"));
        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }

    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse> getAllBooks(
            @RequestParam(required = false) String genreId,
            @RequestParam(required = false, defaultValue = "false") Boolean availableOnly,
            @RequestParam(defaultValue = "true") boolean activeOnly,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String  sortDirection){

        try {

            PageResponse<BookResponse> pageResponse = bookService.getAllBooks(BookSearchRequest.builder()
                    .genreId(genreId)
                    .availableOnly(availableOnly)
                    .page(page)
                    .size(size)
                    .sortBy(sortBy)
                    .sortDirection(sortDirection)
                    .build());

            return ResponseEntity.ok().body(new ApiResponse(true, "Book search successful", pageResponse));

        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }
    }


    @GetMapping
    public ResponseEntity<ApiResponse> advancedSearch(
            @RequestParam(required = false) String searchTerms,
            @RequestParam(required = false) String genreId,
            @RequestParam(required = false, defaultValue = "false") Boolean availableOnly,
            @RequestParam(defaultValue = "true") boolean activeOnly,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String  sortDirection) {

        try {

            PageResponse<BookResponse> pageResponse = bookService.searchBookWithFilter(BookSearchRequest.builder()
                            .searchTerms(searchTerms)
                            .genreId(genreId)
                            .availableOnly(availableOnly)
                            .page(page)
                            .size(size)
                            .sortBy(sortBy)
                            .sortDirection(sortDirection)
                            .build());

            return ResponseEntity.ok().body(new ApiResponse(true, "Book search successful", pageResponse));

        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }

    }



    @GetMapping("/stats")
    public ResponseEntity<ApiResponse> getActiveBooks() {

        try {
            Long activeBooks = bookService.getTotalActiveBooks();
            Long availableBooks = bookService.getTotalAvailableBook();

            BookStatsResponse response = new BookStatsResponse(availableBooks, activeBooks);

            return ResponseEntity.ok().body(new ApiResponse(true, "Book successfully Retrieved", response));
        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }

    }



    public static class BookStatsResponse{
       public Long totalAvailableBooks;
        public Long totalActiveBooks;

        public BookStatsResponse(Long totalAvailableBooks, Long totalActiveBooks){
            this.totalAvailableBooks = totalAvailableBooks;
            this.totalActiveBooks = totalActiveBooks;
        }

    }

    }
