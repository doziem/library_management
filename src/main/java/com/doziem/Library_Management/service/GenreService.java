package com.doziem.Library_Management.service;

import com.doziem.Library_Management.payload.request.GenreRequest;
import com.doziem.Library_Management.payload.response.GenreResponse;

import java.util.List;

public interface GenreService {

    GenreResponse createGenre(GenreRequest genre);
    List<GenreResponse> listGenre();
    GenreResponse getGenreById(String id);
    void updateGenre(String id,GenreRequest genre);
    void deleteGenre(String id);
    }
