package br.com.springbooknets.controller;


import br.com.springbooknets.dto.BookDto;
import br.com.springbooknets.mapper.BookMapper;
import br.com.springbooknets.model.Book;
import br.com.springbooknets.service.BookService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequiredArgsConstructor
@Tag(name = "Book", description = "Book API")
@RequestMapping("/api/v1/books")
@SecurityRequirement(name = "basicAuth")
public class BookController {

    private final BookService bookService;

    @GetMapping
    public ResponseEntity<Page<Book>> getAll(@RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "5") int size){

        Sort sort = Sort.by(Sort.Direction.ASC, "title");

        return ResponseEntity
                .status(OK)
                .body(bookService.findAll(PageRequest.of(page, size, sort)));
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<Book> findBookById(@PathVariable UUID uuid){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(bookService.findById(uuid));
    }

    @PostMapping
    public ResponseEntity<Book> saveBook(@Valid @RequestBody BookDto bookDto){
        return ResponseEntity
                .status(CREATED)
                .body(bookService.saveBook(bookDto));
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<Book> updateBook(@PathVariable(name = "uuid") UUID uuid,
                                           @Valid @RequestBody BookDto bookDto){

        return ResponseEntity.ok().body(bookService.updateBook(uuid, bookDto));
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> deleteBook(@PathVariable(name = "uuid") UUID uuid){

        bookService.deleteById(uuid);

        return ResponseEntity.noContent().build();
    }

}
