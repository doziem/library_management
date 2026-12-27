package com.doziem.Library_Management.repository;

import com.doziem.Library_Management.model.Genre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface GenreRepository extends JpaRepository<Genre, String> {

//   Optional<Genre> findGenreById(String id);


    @Query("""
        SELECT g FROM Genre g
        where(:searchTerms IS NULL
        OR lower(g.code) like lower(concat('%', :searchTerms, '%'))
        OR lower(g.name) like lower(concat('%', :searchTerms, '%')))
        AND g.active=true
""")
    Page<Genre> searchGenreWithFilters(
            @Param("searchTerms") String searchTerms,
            Pageable pageable
    );
}
