package com.fidan.library_api.service.impl;

import com.fidan.library_api.dto.AuthorRequestDTO;
import com.fidan.library_api.dto.AuthorResponseDTO;
import com.fidan.library_api.entity.Author;
import com.fidan.library_api.exception.ResourceNotFoundException;
import com.fidan.library_api.repository.AuthorRepository;
import com.fidan.library_api.service.AuthorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public AuthorResponseDTO createAuthor(AuthorRequestDTO dto) {

        Author author = new Author();
        author.setName(dto.getName());
        author.setCountry(dto.getCountry());

        Author saved = authorRepository.save(author);

        return new AuthorResponseDTO(
                saved.getId(),
                saved.getName(),
                saved.getCountry()
        );
    }

    @Override
    public Page<AuthorResponseDTO> getAllAuthors(Pageable pageable) {

        return authorRepository.findAll(pageable)
                .map(author -> new AuthorResponseDTO(
                        author.getId(),
                        author.getName(),
                        author.getCountry()
                ));
    }

    @Override
    public AuthorResponseDTO getAuthorById(Long id) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author not found with id " + id));

        return new AuthorResponseDTO(
                author.getId(),
                author.getName(),
                author.getCountry()
        );
    }

    @Override
    public AuthorResponseDTO updateAuthor(Long id, AuthorRequestDTO dto) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author not found with id " + id));

        author.setName(dto.getName());
        author.setCountry(dto.getCountry());

        Author updated = authorRepository.save(author);

        return new AuthorResponseDTO(
                updated.getId(),
                updated.getName(),
                updated.getCountry()
        );
    }

    @Override
    public void deleteAuthor(Long id) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author not found with id " + id));

        authorRepository.delete(author);
    }
}