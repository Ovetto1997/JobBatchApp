package com.luca.jobbatchapp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.infrastructure.item.ItemProcessor;

public class BookItemProcessor implements ItemProcessor<Book, Book> {
    private static final Logger log = LoggerFactory.getLogger(BookItemProcessor.class);


    @Override
    public Book process(final Book book) {
        final String isbn = book.isbn().replace("-", "");


        final Book transformedBook = new Book(isbn, book.title(), book.author(), book.price(), book.publicationYear());

        log.info("Converting ({}) into ({})", book, transformedBook);
        return transformedBook;
    }
}
