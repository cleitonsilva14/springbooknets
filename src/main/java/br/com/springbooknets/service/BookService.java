package br.com.springbooknets.service;

import br.com.springbooknets.dto.BookDto;
import br.com.springbooknets.mapper.BookMapper;
import br.com.springbooknets.model.Book;
import br.com.springbooknets.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookService {

    public final BookRepository bookRepository;

    public Page<Book> findAll(Pageable pageable){

        return bookRepository
                .findAll(pageable);
    }

    public Book findById(UUID uuid){
        return bookRepository
                .findById(uuid).orElseThrow(() -> new RuntimeException("Book Not Found!"));
    }

    public Book saveBook(BookDto bookDto){
        return bookRepository
                .save(BookMapper.mapToBook(bookDto));
    }


    public Book updateBook(UUID uuid, BookDto bookDto){
        Book book =  findById(uuid);

        book.setTitle(bookDto.getTitle());
        book.setDescription(bookDto.getDescription());
        book.setDateOfRelease(bookDto.getDateOfRelease());
        book.setImageURL(bookDto.getImageURL());
        book.setPrice(bookDto.getPrice());

        return bookRepository.save(book);

    }

    public void deleteById(UUID uuid) {
        bookRepository.deleteById(findById(uuid).getUuid());
    }
}
