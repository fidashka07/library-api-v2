package com.fidan.library_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BookRequestDTO {

    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Price is required")
    @Positive
    private Double price;

    @NotNull(message = "Publication year is required")
    private Integer publicationYear;

    @NotNull(message = "Author ID is required")
    private Long authorId;

    public BookRequestDTO() {
    }

    public BookRequestDTO(String title, Double price, Integer publicationYear, Long authorId) {
        this.title = title;
        this.price = price;
        this.publicationYear = publicationYear;
        this.authorId = authorId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }
}