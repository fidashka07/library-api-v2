package com.fidan.library_api.service;

import com.fidan.library_api.dto.BookRequestDTO;
import com.fidan.library_api.dto.BookResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {

    BookResponseDTO createBook(BookRequestDTO dto);

    Page<BookResponseDTO> getAllBooks(Pageable pageable);

    BookResponseDTO getBookById(Long id);

    BookResponseDTO updateBook(Long id, BookRequestDTO dto);

    void deleteBook(Long id);
}