package com.doziem.Library_Management.repository;

import com.doziem.Library_Management.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, String> {
    Optional<Book> findBookByIsbn(String isbn);

    Boolean existsByIsbn(String isbn);

    @Query("""
        SELECT b FROM Book b
        WHERE (:searchTerms IS NULL
                OR lower(b.title) LIKE lower(concat('%', :searchTerms, '%'))
                OR lower(b.isbn) LIKE lower(concat('%', :searchTerms, '%'))
                OR lower(b.author) LIKE lower(concat('%', :searchTerms, '%'))
                OR lower(b.publisher) LIKE lower(concat('%', :searchTerms, '%')))
          AND (:genreId IS NULL OR b.genre.genreId = :genreId)
          AND (:availableOnly = false OR b.availableCopies > 0)
          AND b.active = true
        """)
    Page<Book> searchBookWithFilter(
            @Param("searchTerms") String searchTerms,
            @Param("genreId") String genreId,
            @Param("availableOnly") boolean availableOnly,
            Pageable pageable
    );

    Long countByActiveTrue();

    @Query("SELECT count(b) FROM Book b WHERE b.availableCopies>0 AND b.active=true")
    Long countAvailableBooks();
}
