package com.fidan.library_api;

import com.fidan.library_api.dto.AuthorRequestDTO;
import com.fidan.library_api.dto.AuthorResponseDTO;
import com.fidan.library_api.entity.Author;
import com.fidan.library_api.repository.AuthorRepository;
import com.fidan.library_api.service.AuthorService;
import com.fidan.library_api.service.impl.AuthorServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class AuthorServiceTest {

    @Test
    void createAuthorTest() {

        AuthorRepository repository = Mockito.mock(AuthorRepository.class);

        AuthorService service = new AuthorServiceImpl(repository);

        AuthorRequestDTO request =
                new AuthorRequestDTO("J.K. Rowling", "United Kingdom");

        Author author = new Author();
        author.setId(1L);
        author.setName("J.K. Rowling");
        author.setCountry("United Kingdom");

        when(repository.save(Mockito.any(Author.class))).thenReturn(author);

        AuthorResponseDTO response = service.createAuthor(request);

        assertEquals("J.K. Rowling", response.getName());
        assertEquals("United Kingdom", response.getCountry());
    }
}