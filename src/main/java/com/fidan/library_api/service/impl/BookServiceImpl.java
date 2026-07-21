package com.fidan.library_api.service.impl;

import com.fidan.library_api.dto.BookRequestDTO;
import com.fidan.library_api.dto.BookResponseDTO;
import com.fidan.library_api.entity.Author;
import com.fidan.library_api.entity.Book;
import com.fidan.library_api.exception.ResourceNotFoundException;
import com.fidan.library_api.repository.AuthorRepository;
import com.fidan.library_api.repository.BookRepository;
import com.fidan.library_api.service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookServiceImpl(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    public BookResponseDTO createBook(BookRequestDTO dto) {

        Author author = authorRepository.findById(dto.getAuthorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author not found with id " + dto.getAuthorId()));

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setPrice(dto.getPrice());
        book.setPublicationYear(dto.getPublicationYear());
        book.setAuthor(author);

        Book saved = bookRepository.save(book);

        return new BookResponseDTO(
                saved.getId(),
                saved.getTitle(),
                saved.getPrice(),
                saved.getPublicationYear(),
                saved.getAuthor().getName()
        );
    }

    @Override
    public Page<BookResponseDTO> getAllBooks(Pageable pageable) {

        return bookRepository.findAll(pageable)
                .map(book -> new BookResponseDTO(
                        book.getId(),
                        book.getTitle(),
                        book.getPrice(),
                        book.getPublicationYear(),
                        book.getAuthor().getName()
                ));
    }

    @Override
    public BookResponseDTO getBookById(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found with id " + id));

        return new BookResponseDTO(
                book.getId(),
                book.getTitle(),
                book.getPrice(),
                book.getPublicationYear(),
                book.getAuthor().getName()
        );
    }

    @Override
    public BookResponseDTO updateBook(Long id, BookRequestDTO dto) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found with id " + id));

        Author author = authorRepository.findById(dto.getAuthorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author not found with id " + dto.getAuthorId()));

        book.setTitle(dto.getTitle());
        book.setPrice(dto.getPrice());
        book.setPublicationYear(dto.getPublicationYear());
        book.setAuthor(author);

        Book updated = bookRepository.save(book);

        return new BookResponseDTO(
                updated.getId(),
                updated.getTitle(),
                updated.getPrice(),
                updated.getPublicationYear(),
                updated.getAuthor().getName()
        );
    }

    @Override
    public void deleteBook(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found with id " + id));

        bookRepository.delete(book);
    }
}