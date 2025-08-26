package com.mongodb.springrest.dto;

import com.mongodb.springrest.model.Book;

public record BookResponse(
        String id,
        String title,
        String author
) {
    public static BookResponse from(Book book) {
        return new BookResponse(
                book.getId().toHexString(),
                book.getTitle(),
                book.getAuthor()
        );
    }
}
