package com.fidan.library_api.service;

import com.fidan.library_api.dto.AuthorRequestDTO;
import com.fidan.library_api.dto.AuthorResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AuthorService {

    AuthorResponseDTO createAuthor(AuthorRequestDTO dto);

    Page<AuthorResponseDTO> getAllAuthors(Pageable pageable);

    AuthorResponseDTO getAuthorById(Long id);

    AuthorResponseDTO updateAuthor(Long id, AuthorRequestDTO dto);

    void deleteAuthor(Long id);
}