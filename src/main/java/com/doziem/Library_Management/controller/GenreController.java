package com.doziem.Library_Management.controller;

import com.doziem.Library_Management.exception.CustomException;
import com.doziem.Library_Management.exception.ResourceNotFoundException;
import com.doziem.Library_Management.payload.request.GenreRequest;
import com.doziem.Library_Management.payload.response.ApiResponse;
import com.doziem.Library_Management.payload.response.GenreResponse;
import com.doziem.Library_Management.service.GenreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/genres")
public class GenreController {

    private final GenreService genreService;

    @PostMapping
    public ResponseEntity<ApiResponse> addGenre(@RequestBody @Valid GenreRequest genre){
        try {
            GenreResponse response = genreService.createGenre(genre);
            return ResponseEntity.ok(new ApiResponse(true,"Genre successfully created",response));
        }catch (ResourceNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(false,e.getMessage()));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }
    }

    @GetMapping("/list")
    public ResponseEntity<ApiResponse> listGenre(){
        try {
            List<GenreResponse> list = genreService.listGenre();

            return ResponseEntity.status(200)
                    .body(new ApiResponse(true,"Genre successfully retrieved", list));
        }catch (CustomException ex){
            return ResponseEntity.status(400)
                    .body( new ApiResponse(false,ex.getMessage()));
        }catch (Exception e) {
         return ResponseEntity.status(500)
                 .body( new ApiResponse(false,"Error retrieving genre"));
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateGenre(@PathVariable String id, @RequestBody @Valid GenreRequest request){
        try {
          genreService.updateGenre(id,request);
          return ResponseEntity.status(HttpStatus.ACCEPTED)
                  .body(new ApiResponse(true,"Genre Successfully updated"));
        } catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse(false, e.getMessage()));

        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> findGenreById(@PathVariable String id){

        try {
            GenreResponse response = genreService.getGenreById(id);
            return ResponseEntity.status(HttpStatus.ACCEPTED)
                    .body(new ApiResponse(true,"Genre successfully retrieved", response));
        }catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse(false, e.getMessage()));

        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteGenreById(@PathVariable String id){
        try {
            genreService.deleteGenre(id);
            return ResponseEntity.status(HttpStatus.ACCEPTED)
                    .body(new ApiResponse(true,"Genre Successfully deleted"));
        }catch (CustomException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse(false, e.getMessage()));

        }
    }
}
