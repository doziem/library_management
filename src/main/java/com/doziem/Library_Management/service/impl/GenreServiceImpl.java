package com.doziem.Library_Management.service.impl;

import com.doziem.Library_Management.exception.ResourceNotFoundException;
import com.doziem.Library_Management.mappers.GenreMapper;
import com.doziem.Library_Management.model.Genre;
import com.doziem.Library_Management.payload.request.GenreRequest;
import com.doziem.Library_Management.payload.response.GenreResponse;
import com.doziem.Library_Management.repository.GenreRepository;
import com.doziem.Library_Management.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService{

    private final GenreRepository genreRepository;

    @Override
    public GenreResponse createGenre(GenreRequest request) {
        Genre parentGenre = null;
        if (request.getParentGenreId() != null) {
            parentGenre = genreRepository.findById(request.getParentGenreId())
                    .orElseThrow(() -> new ResourceNotFoundException("Parent genre not found: ")
                            );
        }

        Genre genre = GenreMapper.toEntity(request, parentGenre);
        Genre savedGenre = genreRepository.save(genre);

        return GenreMapper.toResponse(savedGenre);
    }

    @Override
    public List<GenreResponse> listGenre() {
        return GenreMapper.mapToListGenre(genreRepository.findAll());
    }

    @Override
    public GenreResponse getGenreById(String id) {

        Genre genre = genreRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Genre not found"));

        return GenreMapper.toResponse(genre);
    }

    @Override
    public void updateGenre(String id, GenreRequest request) {
        Genre genre = genreRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Genre not found"));

        Genre response = GenreMapper.updateGenre(genre,request);

        genreRepository.save(response);
    }
    @Override
    public void deleteGenre(String id) {
        var response = getGenreById(id);
        if (response == null){
            throw new ResourceNotFoundException("Genre not found");
        }
        genreRepository.deleteById(id);
    }
}
