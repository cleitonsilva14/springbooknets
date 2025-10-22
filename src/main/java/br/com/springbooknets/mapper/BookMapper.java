package br.com.springbooknets.mapper;


import br.com.springbooknets.dto.BookDto;
import br.com.springbooknets.model.Book;

public class BookMapper {

    public static Book mapToBook(BookDto bookDto){
        return Book.builder()
                .uuid(bookDto.getUuid())
                .title(bookDto.getTitle())
                .description(bookDto.getDescription())
                .price(bookDto.getPrice())
                .dateOfRelease(bookDto.getDateOfRelease())
                .imageURL(bookDto.getImageURL())
                .build();
    }

    public static BookDto mapToDto(Book book){
        return BookDto.builder()
                .uuid(book.getUuid())
                .title(book.getTitle())
                .description(book.getDescription())
                .price(book.getPrice())
                .dateOfRelease(book.getDateOfRelease())
                .build();
    }



}
